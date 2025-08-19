package X;

import Y.AActionS72S1200000_23;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576400r11 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final IMessageManager LIZIZ(DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null) {
            return interfaceC1702406epLJIIL.getValue();
        }
        return null;
    }

    @CheckReturnValue
    public static Disposable LIZJ(IMessageManager iMessageManager, String messageMethod, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(iMessageManager, "<this>");
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        iMessageManager.addMessageListener(messageMethod, listener);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS72S1200000_23(iMessageManager, messageMethod, listener, 0));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.message.IRoomMessage LIZ(long r6, boolean r8, boolean r9, com.bytedance.android.livesdkapi.depend.model.live.IRoom r10) {
        /*
            X.0APa r0 = X.C2498109js.LIZ()
            boolean r0 = r0.LJ
            r2 = 1
            r5 = 2131862714(0x7f11a4ba, float:1.9359337E38)
            r4 = 2131862712(0x7f11a4b8, float:1.9359333E38)
            if (r0 == 0) goto L67
            if (r10 == 0) goto L57
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r10.getRoomAuthStatus()
            if (r0 == 0) goto L57
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus$IRoomAuthSpecialStyle r0 = r0.getRoomAuthSpecialStyle()
            if (r0 == 0) goto L57
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle r0 = r0.getChatStyle()
            if (r0 == 0) goto L57
            java.lang.String r3 = r0.getSwitchStatusTipMsg()
            if (r3 == 0) goto L57
            int r0 = r3.length()
            if (r0 <= 0) goto L57
        L2f:
            java.lang.Class<com.bytedance.android.live.base.model.message.IRoomMessage> r0 = com.bytedance.android.live.base.model.message.IRoomMessage.class
            X.17yo r4 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.android.live.base.model.message.IRoomMessage r4 = (com.bytedance.android.live.base.model.message.IRoomMessage) r4
            java.lang.String r1 = "WebcastRoomMessage"
            r4.setMessageMethod(r1)
            java.lang.Class<com.bytedance.android.live.base.model.message.ICommonMessageData> r0 = com.bytedance.android.live.base.model.message.ICommonMessageData.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.android.live.base.model.message.ICommonMessageData r0 = (com.bytedance.android.live.base.model.message.ICommonMessageData) r0
            r0.setRoomId(r6)
            r0.setShowMsg(r2)
            r0.setMethod(r1)
            r4.setBaseMessage(r0)
            r4.setContent(r3)
            r4.setSystemTopMsg(r2)
            return r4
        L57:
            if (r8 == 0) goto L60
            java.lang.String r3 = X.C1621630sBy.LJJIII(r5)
            if (r3 != 0) goto L2f
            goto Lc8
        L60:
            java.lang.String r3 = X.C1621630sBy.LJJIII(r4)
            if (r3 != 0) goto L2f
            goto Lc8
        L67:
            X.0qzx r0 = X.C1575740qzx.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0r06 r1 = (X.C1575830r06) r1
            if (r8 == 0) goto Lfb
            if (r9 == 0) goto Lf6
            java.lang.String r3 = r1.LIZIZ()
        L7c:
            if (r3 == 0) goto L84
            int r0 = r3.length()
            if (r0 != 0) goto L8f
        L84:
            if (r8 == 0) goto Le7
            if (r9 == 0) goto Ldf
            java.lang.String r3 = X.C1621630sBy.LJJIII(r5)
        L8c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
        L8f:
            if (r10 == 0) goto L2f
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r10.getRoomAuthStatus()
            if (r0 == 0) goto L2f
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus$IRoomAuthSpecialStyle r0 = r0.getRoomAuthSpecialStyle()
            if (r0 == 0) goto L2f
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle r0 = r0.getChatStyle()
            if (r0 == 0) goto L2f
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r10.getRoomAuthStatus()
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus$IRoomAuthSpecialStyle r0 = r0.getRoomAuthSpecialStyle()
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle r1 = r0.getChatStyle()
            java.lang.String r0 = "getChatStyle(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r9 == 0) goto Lcc
            java.lang.String r0 = r1.getSwitchStatusAnchorTipMsg()
            if (r0 == 0) goto Lcc
            int r0 = r0.length()
            if (r0 == 0) goto Lcc
            java.lang.String r3 = r1.getSwitchStatusAnchorTipMsg()
            if (r3 != 0) goto L2f
        Lc8:
            java.lang.String r3 = ""
            goto L2f
        Lcc:
            java.lang.String r0 = r1.getSwitchStatusTipMsg()
            if (r0 == 0) goto L2f
            int r0 = r0.length()
            if (r0 == 0) goto L2f
            java.lang.String r3 = r1.getSwitchStatusTipMsg()
            if (r3 != 0) goto L2f
            goto Lc8
        Ldf:
            r0 = 2131862713(0x7f11a4b9, float:1.9359335E38)
            java.lang.String r3 = X.C1621630sBy.LJJIII(r0)
            goto L8c
        Le7:
            if (r9 == 0) goto Lee
            java.lang.String r3 = X.C1621630sBy.LJJIII(r4)
            goto L8c
        Lee:
            r0 = 2131862711(0x7f11a4b7, float:1.935933E38)
            java.lang.String r3 = X.C1621630sBy.LJJIII(r0)
            goto L8c
        Lf6:
            java.lang.String r3 = r1.LIZLLL()
            goto L7c
        Lfb:
            if (r9 == 0) goto L103
            java.lang.String r3 = r1.LIZ()
            goto L7c
        L103:
            java.lang.String r3 = r1.LIZJ()
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1576400r11.LIZ(long, boolean, boolean, com.bytedance.android.livesdkapi.depend.model.live.IRoom):com.bytedance.android.live.base.model.message.IRoomMessage");
    }
}
