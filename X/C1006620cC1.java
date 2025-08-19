package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0cC1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006620cC1 {
    public static C1006630cC2 LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ = true;
    public static String LIZLLL = "dual";
    public static final boolean LJ = MainPageExperimentServiceImpl.LJI().LJFF();
    public static long LJFF = -1;
    public static String LJI = "";
    public static boolean LJII;

    @JvmStatic
    public static final void LIZJ() {
        C1006630cC2 c1006630cC2 = LIZ;
        if (c1006630cC2 != null && c1006630cC2.LIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1006630cC2 c1006630cC22 = LIZ;
            if (c1006630cC22 != null) {
                c1006630cC22.LIZJ = jCurrentTimeMillis;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StaggeredFragmentCreatedFinish time = ");
            sb.append(jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
    }

    @JvmStatic
    public static final void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1006630cC2 c1006630cC2 = LIZ;
        if (c1006630cC2 != null) {
            c1006630cC2.LJFF = jCurrentTimeMillis;
            c1006630cC2.LJI = false;
        }
        LIZIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network finished time = ");
        sb.append(jCurrentTimeMillis);
        sb.append(" failed");
        StringBuilderCache.release(sb);
        LIZIZ();
    }

    @JvmStatic
    public static final void LJFF() throws JSONException {
        if (LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewHolder preDraw finish curTime = ");
            sb.append(jCurrentTimeMillis);
            StringBuilderCache.release(sb);
            C1006630cC2 c1006630cC2 = LIZ;
            if (c1006630cC2 != null) {
                c1006630cC2.LJIIIZ = jCurrentTimeMillis;
            }
            LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1006620cC1.LIZIZ():void");
    }

    @JvmStatic
    public static final void LIZ(String display) {
        Intrinsics.checkNotNullParameter(display, "display");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZLLL = display;
        LIZ = new C1006630cC2(true, jCurrentTimeMillis, display, 764);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment start time = ");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LJ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1006630cC2 c1006630cC2 = LIZ;
        boolean z = true;
        if (c1006630cC2 != null) {
            c1006630cC2.LJFF = jCurrentTimeMillis;
            c1006630cC2.LJ = i;
            c1006630cC2.LJI = true;
        }
        if (i == 0) {
            z = false;
        }
        LIZIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network finished time success = ");
        sb.append(jCurrentTimeMillis);
        sb.append("  count = ");
        sb.append(i);
        StringBuilderCache.release(sb);
    }
}
