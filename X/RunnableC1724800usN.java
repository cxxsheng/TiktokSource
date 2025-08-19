package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UserAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1724800usN implements Runnable {
    public CallbackRunnable _d_p;
    public long a;
    public boolean b;
    public final IMUser c;
    public final TransmitHandler d;

    @Override // java.lang.Runnable
    public final void run() {
        this.a = SystemClock.elapsedRealtime();
        LIZIZ();
    }

    public final void LIZIZ() {
        Long lValueOf;
        int i;
        IMUser iMUser;
        IMUser iMUser2 = this.c;
        if (iMUser2 != null) {
            if (iMUser2.getCommerceUserLevel() == 0 && !iMUser2.isWithCommerceEntry() && (iMUser = this.c) != null && !iMUser.isEnterpriseEIMCommandPermission()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try send user action, hasContent=");
            sb.append(this.b);
            StringBuilderCache.release(sb);
            String uid = iMUser2.getUid();
            if (TextUtils.isEmpty(uid)) {
                return;
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (uid != null) {
                lValueOf = Long.valueOf(Long.parseLong(uid));
            } else {
                lValueOf = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(C1754620veT.LIZIZ(C0G0D.LJII(lValueOf)));
            if (conversationLJII == null || conversationLJII.isTemp()) {
                return;
            }
            UserAction.Builder builder = new UserAction.Builder();
            if (this.b) {
                i = 3;
            } else {
                i = 4;
            }
            UserAction userAction = builder.LIZ;
            userAction.LJ = i;
            userAction.LIZJ = conversationLJII.getConversationId();
            builder.LIZ.LIZLLL = conversationLJII.getConversationType();
            builder.LIZ.LIZIZ = conversationLJII.getInboxType();
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            UserAction userAction2 = builder.LIZ;
            Intrinsics.checkNotNullExpressionValue(userAction2, "build(...)");
            messageOperatorImplLIZ.getClass();
            C20433614qh.LJIIZILJ().sendUserAction(userAction2, null);
        }
    }

    public RunnableC1724800usN(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.c = sessionInfo.getSingleChatFromUser();
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "SendUserActionRunnable_<init>_mHandler");
        this.d = transmitHandler;
    }

    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStatusChanged hasContent=");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.b = z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.a + 2000;
        if (j > jElapsedRealtime && z) {
            QmiHandler.removeCallbacks2(this.d, this);
            this.d.postDelayed(this, j - jElapsedRealtime);
        } else {
            this.a = jElapsedRealtime;
            LIZIZ();
        }
    }
}
