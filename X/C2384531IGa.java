package X;

import androidx.core.math.MathUtils;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;

/* renamed from: X.1IGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384531IGa {
    public static final float[] LIZ = new float[8];

    public static float LIZ(float f, float f2, float f3, boolean z) {
        float f4 = f2 * f;
        if (CoverToolsExperienceOpt.INSTANCE.enable() && z) {
            if (f < 0.0f) {
                return MathUtils.clamp(f4, f3 * (-4.0f), -0.1f);
            }
            return MathUtils.clamp(f4, 0.1f, f3 * 4.0f);
        }
        if (f < 0.0f) {
            return MathUtils.clamp(f4, -4.0f, -0.1f);
        }
        return MathUtils.clamp(f4, 0.1f, 4.0f);
    }
}
