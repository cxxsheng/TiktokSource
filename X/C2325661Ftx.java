package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ftx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325661Ftx extends C2325721Fu3 {
    public static long LIZLLL;
    public static boolean LJ;
    public static boolean LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static String LJIIIZ;
    public static final C2325661Ftx LIZJ = new C2325661Ftx();
    public static String LJFF = "";

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIIIZZ() {
        LJIJ();
        LIZLLL = System.currentTimeMillis();
    }

    public final void LJIJ() {
        this.LIZIZ = "";
        this.LIZ = new JSONObject();
        LIZLLL = 0L;
        LJ = false;
        LJFF = "";
        LJI = false;
        LJII = 0;
        LJIIIIZZ = 0;
        LJIIIZ = null;
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIL(String str) {
        if (str != null && str.length() > 0) {
            LJIIIZ = str;
        }
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LIZLLL(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LJII += text.length();
        if (!LJ) {
            String strLIZ = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_stream_text_render");
            LJFF = strLIZ;
            C2325971FuS.LJ(LIZLLL, strLIZ, "timing_text_waiting_start");
            C2325971FuS.LJFF(LJFF, "timing_text_output_start");
            C2325971FuS.LJFF(LJFF, "timing_text_waiting_end");
            C2325971FuS.LJFF(LJFF, "timing_text_render_waiting_start");
        }
        C2325971FuS.LJFF(LJFF, "timing_text_output_end");
        LJ = true;
    }
}
