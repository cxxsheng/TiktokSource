package X;

import com.ss.android.ugc.aweme.setting.EnableShoot3MinOptimize;
import com.ss.android.ugc.aweme.setting.MaxShootingDuration;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694460R5t {
    public static final long LIZIZ() {
        if (EnableShoot3MinOptimize.enableOptimize()) {
            int iLIZIZ = C0RXV.LIZIZ();
            if (iLIZIZ != 11) {
                if (iLIZIZ != 14) {
                    return MaxShootingDuration.getLength();
                }
                return 180000L;
            }
            return C694470R5u.LIZ();
        }
        return MaxShootingDuration.getLength();
    }

    public static final long LIZJ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return 15000L;
        }
        return LIZLLL(shortVideoContext, shortVideoContext.b.x);
    }

    public static final long LIZ(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = context.x2;
        if (i == 19) {
            return 30000L;
        }
        if ((i == 15 || C701330RWe.LJJLI(context)) && C686960QqJ.LIZ(context)) {
            return context.X6;
        }
        if (EnableShoot3MinOptimize.enableOptimize()) {
            int i2 = context.x2;
            if (i2 != 11) {
                if (i2 != 14) {
                    return MaxShootingDuration.getLength();
                }
                return 180000L;
            }
            return C694470R5u.LIZ();
        }
        return MaxShootingDuration.getLength();
    }

    public static final long LIZLLL(ShortVideoContext context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jLJ = C0RE4.LJ(context.U6);
        if (jLJ > 0 && C0RE4.LIZIZ(context)) {
            return jLJ;
        }
        if (z) {
            return LIZ(context);
        }
        return 15000L;
    }
}
