package X;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.EmptyException;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeMsgSendSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeSendMsgPipeline$procedureInMonitor$1$1;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0Mis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580430Mis extends MonitorPipeLine<C580440Mit, C579520MhP<ShareMergeContent>> {
    public static final C580430Mis LIZ = new C580430Mis();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final void LIZJ(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        NewMergeMsgSendSlice.LIZLLL = false;
    }

    public static void LJI(Message message) {
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_MERGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data is null, find message, set failed to it, msgType is ");
        sb.append(message.getMsgType());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        message.setMsgStatus(3);
        UpdateMessageParam.LJIIIIZZ.getClass();
        CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIIZ);
    }

    public static boolean LJ(C580440Mit c580440Mit, Message message) {
        ShareMergeContent shareMergeContent;
        List<ShareMergeItem> msgids = ((ShareMergeContent) c580440Mit.LIZ.LIZ).getMsgids();
        Object contentObj = message.getContentObj();
        List<ShareMergeItem> msgids2 = null;
        if ((contentObj instanceof ShareMergeContent) && (shareMergeContent = (ShareMergeContent) contentObj) != null) {
            msgids2 = shareMergeContent.getMsgids();
        }
        return msgids.equals(msgids2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable<C579520MhP<ShareMergeContent>> LIZLLL(C580440Mit c580440Mit, C1847130y3g shareContext) {
        ShareMergeContent shareMergeContent;
        C580440Mit newMergeContentData = c580440Mit;
        Intrinsics.checkNotNullParameter(newMergeContentData, "newMergeContentData");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        List<IImShareCallback> list = shareContext.LJFF;
        List<IMContact> list2 = shareContext.LJ;
        SharePackage sharePackage = shareContext.LIZJ;
        Throwable th = newMergeContentData.LIZLLL;
        List<C580420Mir> list3 = newMergeContentData.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(BuildersKt__Builders_commonKt.async$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewMergeSendMsgPipeline$procedureInMonitor$1$1((C580420Mir) it.next(), newMergeContentData, th, list, sharePackage, list2, null), 2, null));
        }
        C580470Miw c580470Miw = newMergeContentData.LIZJ;
        if (c580470Miw != null && (shareMergeContent = c580470Miw.LIZIZ) != null) {
            C579520MhP<ShareMergeContent> c579520MhP = newMergeContentData.LIZ;
            C579520MhP c579520MhP2 = new C579520MhP(shareMergeContent, c579520MhP.LIZIZ, c579520MhP.LIZJ, c579520MhP.LIZLLL);
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((IMContact) next).getUserSource() == IMContact.UserSource.Flow) {
                    if (next != null) {
                        Observable<C579520MhP<ShareMergeContent>> observableError = Observable.error(new Exception("can not send msg to doubao"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                        return observableError;
                    }
                }
            }
            Observable<C579520MhP<ShareMergeContent>> observableJust = Observable.just(c579520MhP2);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<C579520MhP<ShareMergeContent>> observableError2 = Observable.error(new Exception("net request error"));
        Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
        return observableError2;
    }

    public static void LJFF(List list, C580440Mit c580440Mit, C580470Miw c580470Miw, Throwable th, InterfaceC580460Miv interfaceC580460Miv) {
        boolean z;
        Object next;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.SHARE_MERGE, "add fake message failed, send content", null);
            List<BaseContent> list2 = c580440Mit.LIZ.LIZLLL;
            if (c580470Miw != null && th == null) {
                list2.add(0, c580470Miw.LIZIZ);
            }
            interfaceC580460Miv.LIZIZ(list2);
            return;
        }
        if (c580470Miw != null && th == null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    LIZ.getClass();
                    if (LJ(c580440Mit, (Message) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message = (Message) next;
            if (message != null) {
                IMLog2.LJIIJ(IMModuleTag.SHARE_MERGE, "find message, set content to it", null);
                message.setContent(c580470Miw.LIZ);
                message.setContentObj(c580470Miw.LIZIZ);
                Map<String, String> ext = message.getExt();
                Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                ext.put("a:mr_share_send_id", c580470Miw.LIZJ);
                message.getLocalExt().remove("a:is_share_merge_fake_add_time_s");
                interfaceC580460Miv.LIZ(list);
                return;
            }
            throw new EmptyException("big error, can not find message from normal send");
        }
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_MERGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message is not null, bug exception , send attach content ");
        sb.append(th);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                LIZ.getClass();
                if (LJ(c580440Mit, (Message) next2)) {
                    obj = next2;
                    break;
                }
            }
            Message message2 = (Message) obj;
            if (message2 != null) {
                LIZ.getClass();
                LJI(message2);
                List<Message> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                mutableList.remove(message2);
                interfaceC580460Miv.LIZ(mutableList);
                return;
            }
        }
        throw new EmptyException("big error, can not find message from attach send");
    }
}
