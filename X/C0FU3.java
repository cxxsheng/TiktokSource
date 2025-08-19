package X;

import O.O;
import android.graphics.Bitmap;
import android.view.animation.PathInterpolator;
import androidx.core.graphics.ColorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FU3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FU3 {
    public int LIZJ;
    public Integer LJI;
    public Integer LJII;
    public List<C0FU4> LJIIIIZZ;
    public int LIZ = 8;
    public int LIZIZ = 8;
    public final ArrayList<Integer> LIZLLL = new ArrayList<>();
    public final ArrayList<Integer> LJ = new ArrayList<>();
    public final ArrayList<float[]> LJFF = new ArrayList<>();

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static float LIZLLL(float f) {
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.25f, 0.7f, 1.0f);
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.0f, 0.6f, 0.7f, 1.0f);
        if (f >= 50.0f) {
            float f2 = 100;
            return pathInterpolator.getInterpolation((f2 - f) / 50) * f2;
        }
        return pathInterpolator2.getInterpolation(f / 50) * 100;
    }

    public final void LIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            this.LIZJ = 0;
            this.LIZLLL.clear();
            this.LJ.clear();
            this.LJFF.clear();
            this.LJI = null;
            this.LJII = null;
            this.LJIIIIZZ = null;
            C0FU5 c0fu5 = new C0FU5();
            c0fu5.LIZIZ(this.LIZIZ, this.LIZ, bitmap);
            List<C0FU4> list = c0fu5.LIZIZ;
            this.LJIIIIZZ = list;
            if (list != null) {
                LIZIZ(list);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.CalColorUtils", "calColor", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZIZ("OctreeTree", O.C("cal color error, e = ", ExceptionsKt__ExceptionsKt.stackTraceToString(th)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x037c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.List<X.C0FU4> r35) {
        /*
            Method dump skipped, instructions count: 1455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FU3.LIZIZ(java.util.List):void");
    }

    public static int LIZJ(String str, float f, float f2, float f3, float f4) {
        float f5;
        float fLIZLLL = LIZLLL(f3);
        float fLIZLLL2 = LIZLLL(f4);
        if (fLIZLLL2 > 0.0f) {
            f5 = (fLIZLLL / fLIZLLL2) * f2;
        } else {
            f5 = f2;
        }
        if (f5 > 100.0f) {
            f5 = 100.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generate ");
        sb.append(str);
        sb.append(", 原HSL(");
        sb.append(f);
        sb.append(',');
        sb.append(f2);
        sb.append(',');
        sb.append(f3);
        sb.append("), 结果HSL(");
        sb.append(f);
        sb.append(", ");
        sb.append(f5);
        sb.append(", ");
        sb.append(f4);
        sb.append(')');
        LJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toColor, h = ");
        sb2.append(f);
        sb2.append(", s = ");
        sb2.append(f5);
        sb2.append(", l = min(");
        sb2.append(f3);
        sb2.append(", ");
        sb2.append(f4);
        sb2.append(')');
        LJ(StringBuilderCache.release(sb2));
        float f6 = 100;
        return ColorUtils.HSLToColor(new float[]{f, f5 / f6, Math.min(f3, f4) / f6});
    }
}
