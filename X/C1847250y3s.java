package X;

import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847250y3s {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "homepage_hot_container") != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() {
        /*
            com.im.platform.PlatformAbility r5 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r5.getApplication()
            android.app.Activity r0 = r0.getCurrentActivity()
            java.lang.String r4 = "others"
            if (r0 != 0) goto Lf
            return r4
        Lf:
            X.0yXr r0 = r5.getAwemeMain()
            java.lang.String r3 = r0.h0()
            X.0yXr r0 = r5.getAwemeMain()
            java.lang.String r2 = r0.i0()
            X.0yXr r0 = r5.getAwemeMain()
            r0.L0()
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L4d
            X.0yXr r0 = r5.getAwemeMain()
            r0.Q0()
            java.lang.String r1 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L4c
            X.0yXr r0 = r5.getAwemeMain()
            r0.j0()
            java.lang.String r0 = "homepage_hot_container"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L4d
        L4c:
            return r1
        L4d:
            X.0yXr r0 = r5.getAwemeMain()
            r0.u0()
            java.lang.String r0 = "homepage_notification"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5f
            java.lang.String r4 = "message"
            return r4
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1847250y3s.LIZ():java.lang.String");
    }

    public static void LJI(boolean z) {
        String str;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (z) {
            str = "private";
        } else {
            str = "group";
        }
        c1849320y7DLJI.LJJIFFI("invite_type", str);
        mobEvent.onEventV3("password_copy_success", c1849320y7DLJI.builder());
    }

    public static void LIZLLL(String clickLocation, String str, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(clickLocation, "clickLocation");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", LIZ());
        if (z) {
            str3 = "private";
        } else {
            str3 = "group";
        }
        c1849320y7DLJI.LJJIFFI("invite_type", str3);
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("from_user_id", str);
        c1849320y7DLJI.LJJIFFI("click_location", clickLocation);
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str2);
        mobEvent.onEventV3("invite_follow_reflux_click", c1849320y7DLJI.builder());
    }

    public static void LJ(Integer num, Long l, String enterFrom, String scene, String phase, String str) {
        int iIntValue;
        long jLongValue;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(phase, "phase");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7DLJI.LJJIFFI("phase", phase);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c1849320y7DLJI.LJIL(iIntValue, "error_code");
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI(PushMessageHelper.ERROR_MESSAGE, str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        c1849320y7DLJI.LJIJJLI(jLongValue, "biz_status_code");
        mobEvent.onEventV3("incentive_chat_tech_funnel", c1849320y7DLJI.builder());
    }

    public static void LIZIZ(String clickLocation, String str, String str2, boolean z, String str3, String str4, String str5, Integer num) {
        String str6;
        Intrinsics.checkNotNullParameter(clickLocation, "clickLocation");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (str5 != null) {
            c1849320y7DLJI.LJJIFFI("conversation_id", str5);
        }
        if (str2 != null) {
            c1849320y7DLJI.LJJIFFI("to_user_id", str2);
        }
        if (z) {
            str6 = "private";
        } else {
            str6 = "group";
        }
        c1849320y7DLJI.LJJIFFI("invite_type", str6);
        c1849320y7DLJI.LJJIFFI("click_location", clickLocation);
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        c1849320y7DLJI.LJJIFFI("cell_order", String.valueOf(obj));
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("invite_button_content", str);
        if (IMExtensionsKt.isNonNullOrEmpty(str3)) {
            c1849320y7DLJI.LJJIFFI("enter_from_first", str3);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str4)) {
            c1849320y7DLJI.LJJIFFI("enter_from_second", str4);
        }
        mobEvent.onEventV3("invite_friends_panel_click", c1849320y7DLJI.builder());
    }
}
