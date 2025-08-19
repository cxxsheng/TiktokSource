package X;

import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponLiveCoverResizeRatioExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0bry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994190bry {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(int i) {
        return (int) (i / ((Number) GrouponLiveCoverResizeRatioExperiment.LIZ.getValue()).floatValue());
    }

    public static void LJFF(String str, List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((Number) it.next()).intValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("column(");
        sb2.append(str);
        sb2.append("):");
        sb2.append((Object) sb);
        Log.d("TabPinTopTAG", StringBuilderCache.release(sb2));
    }

    public static int LIZIZ(int i, int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            float f = i2 / i3;
            if (f < 1.0f) {
                return (i * 4) / 3;
            }
            if (f == 1.0f) {
                return i;
            }
            return (i * 3) / 4;
        }
        return i;
    }

    public static int LIZLLL(int i, int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            float f = i2 / i3;
            if (f < 0.9f) {
                return (i * 4) / 3;
            }
            if (0.9f <= f && f <= 1.1f) {
                return i;
            }
            return (i * 3) / 4;
        }
        return i;
    }

    public static int LJ(int i, int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            float f = i2 / i3;
            if (f < 1.0f) {
                return (i * 4) / 3;
            }
            if (f >= 1.0f && f < 2.0f) {
                return i;
            }
            return (i * 3) / 4;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0269 A[PHI: r2 r6
      0x0269: PHI (r2v5 int) = (r2v4 int), (r2v4 int), (r2v8 int) binds: [B:11:0x0073, B:13:0x0079, B:20:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x0269: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v3 int) binds: [B:11:0x0073, B:13:0x0079, B:20:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.util.List r14, int r15, int r16, X.C1B2O r17, X.C985670beE r18) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C994190bry.LIZ(java.util.List, int, int, X.1B2O, X.0beE):java.util.List");
    }
}
