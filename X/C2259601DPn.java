package X;

import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;

/* renamed from: X.1DPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259601DPn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Integer num) {
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("time_cost_ms", num);
        IMusicExternalServiceKt.LIZ().LJIIJ().monitorStatusRate("ies_ai_recommend_request_monitor", 1, c20306014Qt.LIZ());
    }

    public static void LIZIZ(Integer num, Integer num2) {
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("time_cost_ms", num);
        if (num2 != null) {
            num2.intValue();
            c20306014Qt.LIZ.put("photo_to_video_assets_count", num2);
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().monitorStatusRate("ies_ai_recommend_request_monitor", 0, c20306014Qt.LIZ());
    }
}
