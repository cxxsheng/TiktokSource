package X;

import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowImpressionAPI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.ImpressionFeedItem;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.ImpressionRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.ImpressionResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0N6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592670N6g {
    public static final /* synthetic */ C592670N6g LIZ = new C592670N6g();

    public static void LIZ(ArrayDeque filters, String enterFrom, Map map, C592660N6f callback) {
        Observable<ImpressionResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = filters.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.length() > 0) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
                    String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
                    if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                        arrayList.add(new ImpressionFeedItem(str2, str3));
                    }
                }
            }
            Observable<ImpressionResponse> observableSubscribeOn = ((FollowImpressionAPI) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", FollowImpressionAPI.class)).impression(new ImpressionRequestData(arrayList, enterFrom, 1, map)).subscribeOn(Schedulers.io());
            if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS893S0100000_9(callback, (InterfaceC592740N6n<C348001Gp, C409740FvF>) 135), 113), new AConsumerS101S0100000_14((Function1) new ALambdaS893S0100000_9(callback, (InterfaceC592740N6n<C348001Gp, C409740FvF>) 136), 113));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.dat.FollowImpressionAPI$Companion", "postCommonImpression", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
            callback.LIZ(new C409740FvF(e, null, null, null, null, null, 62));
        }
    }
}
