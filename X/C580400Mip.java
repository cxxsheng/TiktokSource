package X;

import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeMsgSendSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0Mip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580400Mip extends MonitorPipeLine<C579520MhP<ShareMergeContent>, C580410Miq> {
    public static final C580400Mip LIZ = new C580400Mip();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable<C580410Miq> LIZLLL(C579520MhP<ShareMergeContent> c579520MhP, C1847130y3g shareContext) {
        C579520MhP<ShareMergeContent> input = c579520MhP;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        NewMergeMsgSendSlice.LIZLLL = true;
        List<IImShareCallback> list = shareContext.LJFF;
        List<IMContact> list2 = shareContext.LJ;
        SharePackage sharePackage = shareContext.LIZJ;
        BaseContent baseContent = input.LIZ;
        if (C1743640vMl.LJ(baseContent, list, sharePackage, list2, shareContext, input) != null) {
            Observable<C580410Miq> observableError = Observable.error(new RuntimeException("baseContent not valid"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        List<? extends C1733220v5x> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(baseContent);
        listMutableListOf.addAll(input.LIZLLL);
        Map<String, String> map = input.LIZJ;
        map.put("a:is_share_merge_fake_add_time_s", String.valueOf(C539460Kyz.LIZ() / 1000));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((IMContact) obj).getUserSource() == IMContact.UserSource.Flow) {
                IMLog2.LIZJ(IMModuleTag.SHARE_MERGE, "flow is not support merge fake msg");
            } else {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            String strLIZLLL = C1748520vUd.LIZLLL(iMContact);
            C1724620us5 params = C1743640vMl.LJI(shareContext, iMContact, sharePackage);
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
            messageTask.LIZIZ = strLIZLLL;
            messageTask.LJII = map;
            messageTask.LJIIIZ = 0;
            Intrinsics.checkNotNullParameter(params, "params");
            c1743650vMmLIZIZ.LIZ.LJIIIIZZ = params;
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
            c1743650vMmLIZIZ.LIZ.LIZJ = listMutableListOf;
            c1743650vMmLIZIZ.LJIIIZ(C1748690vUu.LIZJ(null, new ALambdaS939S0100000_2(MutableStateFlow, (MutableStateFlow<List<Message>>) 50), 61));
            arrayList2.add(new C580420Mir(MutableStateFlow, listMutableListOf, c1743650vMmLIZIZ, iMContact));
        }
        Observable<C580410Miq> observableJust = Observable.just(new C580410Miq(input, arrayList2));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
