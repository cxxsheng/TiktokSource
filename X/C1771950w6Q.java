package X;

import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0w6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771950w6Q {
    public static boolean LIZJ;
    public static long LJ;
    public static boolean LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static final C0L4T LIZLLL = new C0L4T();
    public static C1771960w6R LJIIIZ = new C1771960w6R(0, (String) null, (String) null, 15);

    public static void LJFF(C1771960w6R params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIIIZZ = params.LIZ;
        if (LJII <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", LJIIIIZZ - LJII);
        jSONObject.put("content_type", params.LIZIZ);
        jSONObject.put("content_source", params.LIZJ);
        jSONObject.put("enter_from", LIZ);
        C1771900w6L.LIZIZ("alligator_performance_content_first_frame", jSONObject);
    }

    public static void LJ(C1771960w6R params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJIIL <= 0) {
            return;
        }
        C1771900w6L.LIZIZ("alligator_performance_publish_first_frame", C029P.LIZ(TuplesKt.to("duration", Long.valueOf(params.LIZ - LJIIL)), TuplesKt.to("enter_from", LIZ), TuplesKt.to("content_source", params.LIZJ), TuplesKt.to("content_type", params.LIZIZ)));
        LJIIL = 0L;
    }

    public static void LIZLLL(int i, boolean z) {
        if (LJIIJ > 0) {
            C1771900w6L.LIZIZ("rd_now_open_camera", C029P.LIZ(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - LJIIJ)), TuplesKt.to("status", String.valueOf(!z ? 1 : 0)), TuplesKt.to("error_code", Integer.valueOf(i))));
            LJIIJ = 0L;
        }
    }

    public static void LIZJ(long j, String str, boolean z) {
        if (LJIIIZ.LIZ <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j - LJIIIZ.LIZ);
        jSONObject.put("content_type", LJIIIZ.LIZIZ);
        jSONObject.put("content_source", LJIIIZ.LIZJ);
        InterfaceC1771940w6P mobService = C1795780wir.LIZ().getMobService();
        mobService.getShootWay();
        jSONObject.put("shoot_way", "close_friends_moment");
        mobService.getEnterFrom();
        jSONObject.put("enter_from", "video_shoot_page");
        mobService.getEnterMethod();
        jSONObject.put("status", String.valueOf(z ? 1 : 0));
        jSONObject.put("download_type", LJIIIZ.LIZLLL);
        if (str != null) {
            jSONObject.put("error_msg", str);
        }
        C1771900w6L.LIZIZ("alligator_performance_media_save_finish", jSONObject);
    }

    public static void LIZIZ(long j, String str, String str2, boolean z, boolean z2) {
        C942780aX3 c942780aX3 = new C942780aX3();
        InterfaceC1771940w6P mobService = C1795780wir.LIZ().getMobService();
        mobService.getShootWay();
        c942780aX3.LIZLLL("shoot_way", "close_friends_moment");
        mobService.getEnterFrom();
        c942780aX3.LIZLLL("enter_from", "video_shoot_page");
        mobService.getEnterMethod();
        if (str != null) {
            c942780aX3.LIZLLL("font_name", str);
        }
        c942780aX3.LIZLLL("is_preload", String.valueOf(z ? 1 : 0));
        c942780aX3.LIZLLL("status", String.valueOf(z2 ? 1 : 0));
        c942780aX3.LIZIZ(j, "duration");
        if (str2 != null) {
            c942780aX3.LIZLLL("error_msg", str2);
        }
        C1771900w6L.LIZ("alligator_performance_polaroid_font_download", c942780aX3.LIZ);
    }

    public static void LIZ(long j, String str, boolean z, String polaroidUrl, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(polaroidUrl, "polaroidUrl");
        C942780aX3 c942780aX3 = new C942780aX3();
        InterfaceC1771940w6P mobService = C1795780wir.LIZ().getMobService();
        mobService.getShootWay();
        c942780aX3.LIZLLL("shoot_way", "close_friends_moment");
        mobService.getEnterFrom();
        c942780aX3.LIZLLL("enter_from", "video_shoot_page");
        mobService.getEnterMethod();
        if (str != null) {
            c942780aX3.LIZLLL("filter_id", str);
        }
        c942780aX3.LIZLLL("is_preload", String.valueOf(z ? 1 : 0));
        c942780aX3.LIZLLL("status", String.valueOf(z2 ? 1 : 0));
        c942780aX3.LIZLLL("polaroid_url", polaroidUrl);
        c942780aX3.LIZIZ(j, "duration");
        if (str2 != null) {
            c942780aX3.LIZLLL("error_msg", str2);
        }
        C1771900w6L.LIZ("alligator_performance_polaroid_url_download", c942780aX3.LIZ);
    }
}
