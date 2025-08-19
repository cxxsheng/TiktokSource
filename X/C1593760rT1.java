package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593760rT1 implements InterfaceC1593360rSN {
    public static final C1593760rT1 LIZIZ = new C1593760rT1();
    public static boolean LIZJ = true;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "CommonAnchorHeightAdjust";
    }

    @Override // X.InterfaceC1593360rSN
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        boolean z;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        Boolean value = C1593840rT9.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZJ = value.booleanValue();
        int interactLayerHeight = uiContext.getInteractLayerHeight();
        int iYP = uiContext.YP();
        int videoBottom = uiContext.getVideoBottom();
        if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3)) {
            z = true;
        } else {
            z = false;
        }
        int iLJIIJ = -10086;
        if (iYP > 0 && LIZJ) {
            int iLJIIJ2 = ((interactLayerHeight - iYP) - UtilityKotlinExtentionsKt.LJIIJ(6)) - (C0Q3R.LIZLLL - UtilityKotlinExtentionsKt.LJIIJ(12));
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1593530rSeLIZ.h.LIZ(c1593530rSeLIZ, C1593530rSe.B[6])) != null) {
                interfaceC1162304Zu2.setValue(new C1598090ra0(iLJIIJ2 + iYP, 2));
            }
            return new C1593310rSI(iLJIIJ2, iYP + UtilityKotlinExtentionsKt.LJIIJ(6), 12);
        }
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
        if (c1593530rSeLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ2.h.LIZ(c1593530rSeLIZ2, C1593530rSe.B[6])) != null) {
            interfaceC1162304Zu.setValue(new C1598090ra0(-10086, 0));
        }
        if (z && uiContext.isPortraitView() && videoBottom > 0) {
            return new C1593310rSI((int) (((interactLayerHeight - videoBottom) - C1621630sBy.LIZIZ(80.0f)) - i2), 0, 14);
        }
        int iLIZ = C1480730oWi.LIZ();
        if (LIZJ) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(60);
        }
        return new C1593310rSI(iLIZ, iLJIIJ, 12);
    }
}
