package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        switch (scene.hashCode()) {
            case -1046463890:
                if (!scene.equals("life_service_video")) {
                    return false;
                }
                return true;
            case -863806461:
                if (!scene.equals("homepage_search_result")) {
                    return false;
                }
                return true;
            case 111178:
                if (!scene.equals("poi")) {
                    return false;
                }
                return true;
            case 243040409:
                if (!scene.equals("life_service_live")) {
                    return false;
                }
                return true;
            case 998835423:
                if (!scene.equals("general_search")) {
                    return false;
                }
                return true;
            case 1013336645:
                if (!scene.equals("homepage_search_home")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }
}
