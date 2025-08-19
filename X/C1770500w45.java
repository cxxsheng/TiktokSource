package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0w45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770500w45 {
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static String LIZ = "";
    public static boolean LIZIZ = true;
    public static C1770510w46 LJIIJJI = new C1770510w46(0);

    public static void LIZ(C1770510w46 params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIIZ = params.LIZ;
        if (LJII <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", LJIIIZ - LJII);
        jSONObject.put("content_type", params.LIZIZ);
        jSONObject.put("content_source", params.LIZJ);
        C1771900w6L.LIZIZ("im_camera_performance_content_first_frame", jSONObject);
    }
}
