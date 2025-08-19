package X;

import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623730sFM implements C07VH, InterfaceC1767406pJ {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1767406pJ
    public final void LIZ(boolean z, Float f, Float f2, Float f3, Float f4) {
        MsgWindowAdjustSource msgWindowAdjustSource = MsgWindowAdjustSource.VS_LANDSCAPE_MSG_BOARD;
        if (!Intrinsics.areEqual("vsLandscapeMessageBoard", msgWindowAdjustSource.getDescription())) {
            msgWindowAdjustSource = MsgWindowAdjustSource.UNKNOWN;
        }
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class);
        C1623740sFN c1623740sFN = new C1623740sFN();
        c1623740sFN.LIZ = z;
        c1623740sFN.LIZIZ = f;
        c1623740sFN.LIZJ = f2;
        c1623740sFN.LIZLLL = f3;
        c1623740sFN.LJ = f4;
        iMsgWindowService.msgWindowPositionAdjust(msgWindowAdjustSource, c1623740sFN);
    }
}
