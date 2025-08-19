package X;

import com.bytedance.router.OpenResultCallback;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863310yTm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual(str, "from_top_window_familiar") && !Intrinsics.areEqual(str, "from_left_swipe_familiar") && !Intrinsics.areEqual(str, "from_global_plane_familiar")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (!Intrinsics.areEqual(str, "from_global_plane_feed") && !Intrinsics.areEqual(str, "from_left_swipe_feed") && !Intrinsics.areEqual(str, "from_top_window_feed")) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        if (!Intrinsics.areEqual(str, "from_global_plane_feed") && !Intrinsics.areEqual(str, "from_global_plane_familiar") && !Intrinsics.areEqual(str, "from_global_plane_profiler")) {
            return false;
        }
        return true;
    }

    public static boolean LJ(String str) {
        if (!Intrinsics.areEqual(str, "from_left_swipe_feed") && !Intrinsics.areEqual(str, "from_left_swipe_familiar")) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(String str) {
        if (!Intrinsics.areEqual(str, "from_top_window_feed") && !Intrinsics.areEqual(str, "from_top_window_familiar")) {
            return false;
        }
        return true;
    }

    public static void LIZ(EnterMessageListActivityParams params, OpenResultCallback openResultCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/enter_messages_page", "messages_activity");
        c16etLIZ.LIZJ.putExtra("key_enter_param", params);
        if (openResultCallback != null) {
            c16etLIZ.LJI = openResultCallback;
        }
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }
}
