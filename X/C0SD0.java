package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SD0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD0 {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1390140mAb.LIZ);
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static int LIZIZ() {
        Integer lightEnhanceThreshold = C01Z8.LIZIZ.LIZ.getLightEnhanceThreshold();
        Intrinsics.checkNotNullExpressionValue(lightEnhanceThreshold, "getLightEnhanceThreshold(...)");
        return lightEnhanceThreshold.intValue();
    }

    public static boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "use_open_gl_three", 31744, 1) == 1) {
            C0SDR c0sdr = C0SDR.LIZ;
            if (C0SDR.LJFF()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
