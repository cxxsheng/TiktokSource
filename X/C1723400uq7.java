package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTypingOffsitePushSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723400uq7 implements WeakHandler.IHandler {
    public static final int g;
    public static final int h;
    public final InterfaceC1723420uq9 a;
    public long b;
    public boolean c;
    public boolean d;
    public final WeakHandler e;
    public SingleSessionInfo f;

    static {
        Lazy lazy = ImTypingOffsitePushSettings.LIZIZ;
        g = ((C958850awy) lazy.getValue()).LIZJ() * 1000;
        h = ((C958850awy) lazy.getValue()).LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8 A[EDGE_INSN: B:41:0x00b8->B:31:0x00b8 BREAK  A[LOOP:0: B:12:0x0049->B:45:0x0049]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r15 = this;
            X.0uq9 r0 = r15.a
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L9
            return
        L9:
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0uq9 r0 = r15.a
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.getSessionInfo()
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            r6 = 0
            r13 = 0
            r5 = 1
            if (r0 == 0) goto Lb8
            com.bytedance.im.core.model.Message r0 = r0.getLastMessage()
            if (r0 == 0) goto Lb8
            long r11 = java.lang.System.currentTimeMillis()
            long r0 = r0.getCreatedAt()
            long r7 = r11 - r0
            r0 = 180000(0x2bf20, float:2.52234E-40)
            long r2 = (long) r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 > 0) goto Lb8
            X.0uq9 r0 = r15.a
            java.util.List r1 = r0.getMessageList()
            r0 = 20
            java.util.List r0 = kotlin.collections.CollectionsKt.take(r1, r0)
            java.util.Iterator r10 = r0.iterator()
        L49:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r7 = r10.next()
            com.bytedance.im.core.model.Message r7 = (com.bytedance.im.core.model.Message) r7
            if (r7 == 0) goto L49
            long r0 = r7.getCreatedAt()
            long r8 = r11 - r0
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 > 0) goto Lb8
            java.lang.Integer[] r1 = com.ss.android.ugc.aweme.im.business.readedpage.ReadStateSyncDelegate.w
            int r0 = r7.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 != 0) goto L49
            X.0uq9 r0 = r15.a
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.getSessionInfo()
            java.lang.String r4 = r0.getSingleChatFromUserId()
            if (r4 == 0) goto L49
            long r0 = r7.getSender()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r4.equals(r0)
            if (r0 != r5) goto L49
            long r0 = r7.getCreatedAt()
            long r0 = r0 + r2
            long r0 = r0 - r11
        L91:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "checkAndRefreshTypingStatus time = "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r2)
            int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            r3 = 2
            if (r2 <= 0) goto Ld2
            boolean r2 = r15.d
            if (r2 == 0) goto Lbb
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r2, r3)
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            r2.sendEmptyMessageDelayed(r3, r0)
            return
        Lb8:
            r0 = 0
            goto L91
        Lbb:
            r15.d = r5
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r2, r5)
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            r2.sendEmptyMessage(r5)
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r2, r3)
            com.bytedance.common.utility.collection.WeakHandler r2 = r15.e
            r2.sendEmptyMessageDelayed(r3, r0)
            return
        Ld2:
            boolean r0 = r15.d
            if (r0 == 0) goto Le0
            com.bytedance.common.utility.collection.WeakHandler r0 = r15.e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r5)
            com.bytedance.common.utility.collection.WeakHandler r0 = r15.e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
        Le0:
            r15.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723400uq7.LIZ():void");
    }

    public C1723400uq7(C1723340uq1 typingCallBack) {
        Intrinsics.checkNotNullParameter(typingCallBack, "typingCallBack");
        this.a = typingCallBack;
        WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
        QmiHandler.setName2(weakHandler, "TypingPresenter_<init>_mWeakHandler");
        this.e = weakHandler;
    }

    public final void LIZIZ(boolean z) {
        if (!this.a.LIZ()) {
            return;
        }
        Message messageObtainMessage = this.e.obtainMessage(1);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = Boolean.valueOf(z);
        QmiHandler.removeMessages2(this.e, 1);
        this.e.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01dd  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723400uq7.handleMsg(android.os.Message):void");
    }
}
