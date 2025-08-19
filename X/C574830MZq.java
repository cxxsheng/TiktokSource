package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574830MZq {
    public static final C574830MZq LIZ = new C574830MZq();

    public static void LIZIZ(InterfaceC576170Mc0 interfaceC576170Mc0, RefMsgHint refMsgHint, final Context context) {
        String conversationId;
        long refMsgId;
        Message currentMsg;
        Message currentMsg2;
        Activity activityLIZIZ;
        FragmentActivity fragmentActivity;
        Context context2;
        AdapterController adapterController;
        Context context3;
        Intrinsics.checkNotNullParameter(context, "context");
        C576790Md0.LJIIJ(context, refMsgHint);
        final SessionInfo sessionInfo = null;
        listLJIILLIIL = null;
        listLJIILLIIL = null;
        List listLJIILLIIL = null;
        if (interfaceC576170Mc0 != null && (currentMsg2 = interfaceC576170Mc0.getCurrentMsg()) != null && MsgExtKt.LIZIZ(currentMsg2)) {
            View contentView = interfaceC576170Mc0.getContentView();
            if (contentView != null && (context3 = contentView.getContext()) != null) {
                activityLIZIZ = IMExtensionsKt.LIZIZ(context3);
            } else {
                activityLIZIZ = null;
            }
            if (activityLIZIZ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLIZIZ;
            } else {
                fragmentActivity = null;
            }
            SessionInfo sessionInfo2 = interfaceC576170Mc0.getSessionInfo();
            Message currentMsg3 = interfaceC576170Mc0.getCurrentMsg();
            View contentView2 = interfaceC576170Mc0.getContentView();
            if (contentView2 != null && (context2 = contentView2.getContext()) != null && (adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context2, "DelegateAdapter")) != null) {
                listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
            }
            LIZ(fragmentActivity, sessionInfo2, currentMsg3, refMsgHint, listLJIILLIIL);
            return;
        }
        if (refMsgHint != null && (currentMsg = refMsgHint.getCurrentMsg()) != null) {
            conversationId = currentMsg.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (interfaceC576170Mc0 != null) {
            sessionInfo = interfaceC576170Mc0.getSessionInfo();
        }
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        if (refMsgHint != null) {
            refMsgId = refMsgHint.getRefMsgId();
        } else {
            refMsgId = 0;
        }
        messageOperatorImplLIZ.LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0MZi
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                Message message2 = message;
                if (message2 != null) {
                    Context context4 = context;
                    SessionInfo sessionInfo3 = sessionInfo;
                    RenamedLruCache<Long, Message> renamedLruCache = ShareMergeShowActivity.h;
                    ShareMergeOpenPath.Companion.getClass();
                    C575010Ma8.LIZ(context4, message2, C574770MZk.LIZ(message2, sessionInfo3));
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004e A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:6:0x0008, B:33:0x005a, B:34:0x005f, B:36:0x0063, B:37:0x0067, B:25:0x0030, B:26:0x0036, B:28:0x003c, B:29:0x0042, B:30:0x0048, B:31:0x004e, B:32:0x0054), top: B:44:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r2, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3, com.bytedance.im.core.model.Message r4, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r5, java.util.List r6) {
        /*
            if (r2 == 0) goto L91
            if (r3 == 0) goto L91
            if (r4 == 0) goto L91
            if (r5 == 0) goto L91
            int r1 = r5.getRefMsgType()     // Catch: java.lang.Throwable -> L73
            r0 = 7
            if (r1 == r0) goto L54
            r0 = 8
            if (r1 == r0) goto L4e
            r0 = 25
            if (r1 == r0) goto L48
            r0 = 27
            if (r1 == r0) goto L4e
            r0 = 30
            if (r1 == r0) goto L4e
            r0 = 77
            if (r1 == r0) goto L4e
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 == r0) goto L36
            r0 = 136(0x88, float:1.9E-43)
            if (r1 == r0) goto L30
            r0 = 168(0xa8, float:2.35E-43)
            if (r1 == r0) goto L4e
            goto L5a
        L30:
            X.0MZm r0 = new X.0MZm     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L36:
            boolean r0 = r5.isBulletWithAwemeMedia()     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L42
            X.0MZv r0 = new X.0MZv     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L42:
            X.0MZs r0 = new X.0MZs     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L48:
            X.0MZo r0 = new X.0MZo     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L4e:
            X.0MZv r0 = new X.0MZv     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L54:
            X.0MZr r0 = new X.0MZr     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            goto L5f
        L5a:
            X.0MZs r0 = new X.0MZs     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
        L5f:
            X.0MZn r1 = new X.0MZn     // Catch: java.lang.Throwable -> L73
            if (r6 != 0) goto L67
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L73
        L67:
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L73
            r0.LIZ(r1)     // Catch: java.lang.Throwable -> L73
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L73
            goto L86
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.sharemergepage.sha154"
            java.lang.String r2 = "hcl"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L86:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r1 == 0) goto L91
            java.lang.String r0 = "failed to handle ref click"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0, r1)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C574830MZq.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint, java.util.List):void");
    }
}
