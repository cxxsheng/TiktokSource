package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import kotlin.Unit;

/* renamed from: X.11oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655811oX {
    public static void LIZ(Long l) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        if (!C826890WPc.LIZIZ().getBoolean("live.pref.SHOW_GAME_PROMOTE_BACK_TO_TOP_POPUP", false) && l != null && l.longValue() > C19677511s2.h * 2) {
            GameCPLogger.LIZJ("GameBackToTopPopupWindow", "show ppw");
            C826890WPc.LIZ().putBoolean("live.pref.SHOW_GAME_PROMOTE_BACK_TO_TOP_POPUP", true).apply();
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
            if (!(c1627510sLSLJFF instanceof C19617511iM)) {
                c1627510sLSLJFF = null;
            }
            C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
            if (c19617511iM != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c19617511iM.p.LIZ(c19617511iM, C19617511iM.u[2])) != null) {
                interfaceC1616790s4A.LIZ(Unit.INSTANCE);
            }
        }
    }
}
