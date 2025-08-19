package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651620PaP {
    @JvmStatic
    public static C651630PaQ LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC651740Pab.class);
        if (c1627510sLSLJFF instanceof C651630PaQ) {
            return (C651630PaQ) c1627510sLSLJFF;
        }
        return null;
    }

    public static boolean LJ() {
        LinkMicGameWidget linkMicGameWidgetLIZIZ = LIZIZ();
        if (linkMicGameWidgetLIZIZ != null) {
            return linkMicGameWidgetLIZIZ.isOpen();
        }
        return false;
    }

    public static LinkMicGameWidget LIZIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C651630PaQ c651630PaQLIZ = LIZ();
        if (c651630PaQLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c651630PaQLIZ.b.LIZ(c651630PaQLIZ, C651630PaQ.g[0])) != null) {
            return (LinkMicGameWidget) interfaceC1702506eq.getValue();
        }
        return null;
    }

    public static boolean LIZJ() {
        XplayGuestType xplayGuestTypeLIZ;
        C651630PaQ c651630PaQLIZ = LIZ();
        if (c651630PaQLIZ != null && c651630PaQLIZ.e == 16) {
            return false;
        }
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = C1465660o8P.LIZIZ.LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null) {
            xplayGuestTypeLIZ = interfaceC651700PaXLJIILJJIL.LIZ();
        } else {
            xplayGuestTypeLIZ = null;
        }
        if (xplayGuestTypeLIZ != XplayGuestType.SILENCE) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        C651630PaQ c651630PaQLIZ = LIZ();
        if (c651630PaQLIZ != null && c651630PaQLIZ.e == 16) {
            return true;
        }
        Boolean value = C651710PaY.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
