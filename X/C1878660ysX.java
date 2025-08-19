package X;

import com.ss.android.ugc.aweme.aitext.AiTextStickerConfigureExperiment;
import kotlin.Pair;

/* renamed from: X.0ysX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878660ysX {
    public static final Pair<Float, Float> LIZ(float f, float f2) {
        float f3;
        float fMax = Math.max(100.0f, AiTextStickerConfigureExperiment.LIZ().LIZIZ());
        float fMax2 = Math.max(100.0f, AiTextStickerConfigureExperiment.LIZ().LIZ());
        float fMax3 = Math.max(fMax, fMax2);
        if (f > 0.0f) {
            fMax = 0.0f;
        }
        if (f2 > 0.0f) {
            fMax2 = 0.0f;
        }
        if (fMax <= 0.0f && fMax2 <= 0.0f) {
            if (f > f2) {
                f3 = f2 / (f / fMax3);
            } else {
                float f4 = f / (f2 / fMax3);
                f3 = fMax3;
                fMax3 = f4;
            }
            return new Pair<>(Float.valueOf(Math.max(100.0f, fMax3)), Float.valueOf(Math.max(100.0f, f3)));
        }
        return new Pair<>(Float.valueOf(fMax), Float.valueOf(fMax2));
    }
}
