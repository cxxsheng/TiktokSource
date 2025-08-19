package X;

import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VHP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHP {
    @JvmStatic
    public final void LJIJ(int i) {
        TerminalMonitor.monitorStatusRate("monitor_pad_qrcode_login_result", i, LIZIZ(this, 0, null, null, null, null, 120));
    }

    @JvmStatic
    public static void LJIIL(String loginMethod) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 == null || (strLJIIJ = c0vj5.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        if (!TextUtils.isEmpty(strLJIIJ)) {
            eventJsonBuilderNewBuilder.addValuePair("cur_show_theme_id", strLJIIJ);
        }
        if (!TextUtils.isEmpty(loginMethod)) {
            eventJsonBuilderNewBuilder.addValuePair("login_suggest_method", loginMethod);
        }
        TerminalMonitor.monitorStatusRate("monitor_login_guide_dialog_show", 0, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public static void LIZJ(int i, int i2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
        TerminalMonitor.monitorStatusRate("monitor_change_password", i, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public static void LJIIIIZZ(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        TerminalMonitor.monitorStatusRate("monitor_hotsoon_account_auth", i, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public static void LJIILIIL(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        TerminalMonitor.monitorStatusRate("monitor_login_with_agree_terms", 0, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public final void LJI(int i, int i2, String str) {
        TerminalMonitor.monitorStatusRate("monitor_pad_get_login_qrcode", i, LIZIZ(this, i2, str, null, null, null, 120));
    }

    @JvmStatic
    public static void LIZLLL(int i, int i2, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        if (i2 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_cold_launch_account_data", i, jSONObjectBuild);
    }

    @JvmStatic
    public static void LJ(int i, int i2, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        if (i2 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_find_password", i, jSONObjectBuild);
    }

    @JvmStatic
    public static void LJIILJJIL(int i, int i2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_non_mainland_phone_verify", i, jSONObjectBuild);
    }

    public static void LJIJI(int i, int i2, String str) {
        String scene;
        if ((i2 & 2) != 0) {
            scene = "user";
        } else {
            scene = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, scene);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_save_account_data", i, jSONObjectBuild);
    }

    @JvmStatic
    public static void LJII(int i, int i2, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        if (i2 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_high_risk_phone_verify", i, jSONObjectBuild);
    }

    public static void LJIIIZ(int i, int i2, int i3, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "user");
        eventJsonBuilderNewBuilder.addValuePair("load_type", Integer.valueOf(i2));
        if (i3 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i3));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_load_account_data", i, jSONObjectBuild);
    }

    @JvmStatic
    public static void LJIIJJI(int i, long j, String imgUrl, String imgType) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(imgType, "imgType");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 == null || (strLJIIJ = c0vj5.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        if (!TextUtils.isEmpty(strLJIIJ)) {
            eventJsonBuilderNewBuilder.addValuePair("cur_show_theme_id", strLJIIJ);
        }
        eventJsonBuilderNewBuilder.addValuePair("image_url", imgUrl);
        eventJsonBuilderNewBuilder.addValuePair("image_type", imgType);
        eventJsonBuilderNewBuilder.addValuePair("cost_time", Long.valueOf(j));
        TerminalMonitor.monitorStatusRate("monitor_login_guide_dialog_img_load", i, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r9
      0x0019: PHI (r9v6 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String) binds: [B:7:0x000f, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[PHI: r9 r10
      0x001c: PHI (r9v1 java.lang.String) = (r9v6 java.lang.String), (r9v7 java.lang.String) binds: [B:11:0x001a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r10v0 java.lang.String) = (r10v5 java.lang.String), (r10v6 java.lang.String) binds: [B:11:0x001a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[PHI: r9 r10
      0x0024: PHI (r9v5 java.lang.String) = (r9v1 java.lang.String), (r9v6 java.lang.String) binds: [B:13:0x0022, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r10v4 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:13:0x0022, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[PHI: r9 r10 r11
      0x0027: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:13:0x0022, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:13:0x0022, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:13:0x0022, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f A[PHI: r9 r10 r11
      0x002f: PHI (r9v2 java.lang.String) = (r9v4 java.lang.String), (r9v5 java.lang.String) binds: [B:17:0x002d, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r10v1 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:17:0x002d, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r11v1 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String) binds: [B:17:0x002d, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011 A[PHI: r9
      0x0011: PHI (r9v7 java.lang.String) = (r9v0 java.lang.String), (r9v8 java.lang.String) binds: [B:7:0x000f, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r20, android.os.Bundle r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VHP.LJIIJ(int, android.os.Bundle, java.lang.String, boolean):void");
    }

    @JvmStatic
    public final void LJIILLIIL(int i, String str, String enterFrom, String enterMethod, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        TerminalMonitor.monitorStatusRate("monitor_login_phone_passport", !z ? 1 : 0, LIZIZ(this, i, str, enterFrom, enterMethod, str2, 8));
    }

    @JvmStatic
    public final void LJIIZILJ(int i, String str, String enterFrom, String enterMethod, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        TerminalMonitor.monitorStatusRate("monitor_login_phone_sms", !z ? 1 : 0, LIZIZ(this, i, str, enterFrom, enterMethod, str2, 8));
    }

    public static JSONObject LIZIZ(C0VHP c0vhp, int i, String str, String str2, String str3, String str4, int i2) {
        String str5 = str3;
        String str6 = str2;
        String carrierType = "";
        String str7 = null;
        if ((i2 & 8) == 0) {
            carrierType = null;
        }
        if ((i2 & 16) != 0) {
            str6 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) == 0) {
            str7 = str4;
        }
        c0vhp.getClass();
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        return LIZ(i, str, carrierType, "", str6, str5, str7);
    }

    @JvmStatic
    public static JSONObject LIZ(int i, String str, String carrierType, String errorType, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (i != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        if (!TextUtils.isEmpty("")) {
            eventJsonBuilderNewBuilder.addValuePair("platform", "");
        }
        if (!TextUtils.isEmpty(carrierType)) {
            eventJsonBuilderNewBuilder.addValuePair("carrier_type", carrierType);
        }
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_method", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            eventJsonBuilderNewBuilder.addValuePair("theme_id", str4);
        }
        if (!TextUtils.isEmpty(errorType)) {
            eventJsonBuilderNewBuilder.addValuePair("type", errorType);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    public static void LJIJJ(int i, String enterFrom, String enterMethod, String str, String str2, long j, String imgType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(imgType, "imgType");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (!TextUtils.isEmpty(enterFrom)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        }
        if (!TextUtils.isEmpty(enterMethod)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_method", enterMethod);
        }
        if (!TextUtils.isEmpty(str)) {
            eventJsonBuilderNewBuilder.addValuePair("theme_id", str);
        }
        if (!TextUtils.isEmpty(null)) {
            eventJsonBuilderNewBuilder.addValuePair("image_path", (String) null);
        }
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("image_url", str2);
        }
        if (!TextUtils.isEmpty(imgType)) {
            eventJsonBuilderNewBuilder.addValuePair("image_type", imgType);
        }
        eventJsonBuilderNewBuilder.addValuePair("image_from", (Integer) 2);
        eventJsonBuilderNewBuilder.addValuePair("cost_time", Long.valueOf(j));
        TerminalMonitor.monitorStatusRate("monitor_theme_image_load", i, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJLI(int r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            java.lang.String r2 = "platform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            int r0 = r8.hashCode()
            java.lang.String r1 = "toutiao"
            switch(r0) {
                case -1530308138: goto L6f;
                case -1134307907: goto L7a;
                case -791575966: goto L81;
                case -471473230: goto L8b;
                case 635922494: goto L97;
                default: goto Le;
            }
        Le:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = X.C0VHQ.LIZIZ
            long r4 = r4 - r0
            r0 = 0
            X.C0VHQ.LIZIZ = r0
            if (r7 == 0) goto L2d
            java.lang.String r1 = "error_code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.addValuePair(r1, r0)
            java.lang.String r0 = "error_desc"
            r3.addValuePair(r0, r9)
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L36
            r3.addValuePair(r2, r8)
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L41
            java.lang.String r0 = "enter_from"
            r3.addValuePair(r0, r10)
        L41:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L4c
            java.lang.String r0 = "enter_method"
            r3.addValuePair(r0, r11)
        L4c:
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L57
            java.lang.String r0 = "theme_id"
            r3.addValuePair(r0, r12)
        L57:
            java.lang.String r1 = "time"
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r3.addValuePair(r1, r0)
            org.json.JSONObject r1 = r3.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "monitor_login_thirdparty"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r0, r6, r1)
            return
        L6f:
            java.lang.String r0 = "qzone_sns"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r8 = "qq"
            goto Le
        L7a:
            boolean r0 = r8.equals(r1)
            if (r0 != 0) goto La1
            goto Le
        L81:
            java.lang.String r1 = "weixin"
            boolean r0 = r8.equals(r1)
            if (r0 == 0) goto Le
            r8 = r1
            goto Le
        L8b:
            java.lang.String r0 = "sina_weibo"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r8 = "weibo"
            goto Le
        L97:
            java.lang.String r0 = "toutiao_v2"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto La1
            goto Le
        La1:
            r8 = r1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VHP.LJIJJLI(int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static void LJIILL(String str, int i, int i2, String carrierType, String errorType, String enterFrom, String enterMethod, String str2) {
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        TerminalMonitor.monitorStatusRate("monitor_login_quick", i, LIZ(i2, str, carrierType, errorType, enterFrom, enterMethod, str2));
    }
}
