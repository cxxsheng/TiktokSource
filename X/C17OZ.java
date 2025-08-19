package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1148580fsz c1148580fsz) {
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.DRAWER_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
    }

    public static void LIZIZ(boolean z) {
        String str;
        String str2;
        C1148580fsz c1148580fsz = new C1148580fsz();
        LIZ(c1148580fsz);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        c1148680ft9.LIZ("click_type", str);
        if (C1641980sin.LJII()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1148680ft9.LIZ("is_anchor", str2);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_voice_setting_close_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZJ(Boolean bool, String clickType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1148580fsz c1148580fsz = new C1148580fsz();
        LIZ(c1148580fsz);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("click_type", clickType);
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = "open";
            } else {
                str2 = "close";
            }
            c1148680ft9.LIZ("switch_status", str2);
        }
        if (C1641980sin.LJII()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1148680ft9.LIZ("is_anchor", str);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_audience_gift_effects_setting_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
