package com.bytedance.alligator.tools.now.camera.utils;

import X.C1771900w6L;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SystemPermissionMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(17));

    public static String LIZ(String str) {
        if (((Keva) LIZ.getValue()).getBoolean(str, true)) {
            return "app_toast";
        }
        return "system_page";
    }

    public static void LJ(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        C1771900w6L.LIZ("permission_toast_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "close_friends_moment"), TuplesKt.to("permission_type", LIZIZ(permission)), TuplesKt.to("landing_type", LIZ(permission))));
    }

    public static String LIZIZ(String str) {
        switch (str.hashCode()) {
            case 175802396:
                if (!str.equals("android.permission.READ_MEDIA_IMAGES")) {
                    return "";
                }
                return "storage";
            case 463403621:
                if (!str.equals("android.permission.CAMERA")) {
                    return "";
                }
                return "camera";
            case 1365911975:
                if (!str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    return "";
                }
                return "storage";
            case 1831139720:
                if (!str.equals("android.permission.RECORD_AUDIO")) {
                    return "";
                }
                return "mic";
            default:
                return "";
        }
    }

    public static void LIZJ(String permission, String clickType) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1771900w6L.LIZ("permission_toast_click", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "close_friends_moment"), TuplesKt.to("permission_type", LIZIZ(permission)), TuplesKt.to("landing_type", LIZ(permission)), TuplesKt.to("click_type", clickType)));
    }

    public static void LIZLLL(String permission, String permissionResult) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        C1771900w6L.LIZ("permission_toast_result", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "close_friends_moment"), TuplesKt.to("permission_type", LIZIZ(permission)), TuplesKt.to("landing_type", LIZ(permission)), TuplesKt.to("permission_result", permissionResult)));
    }
}
