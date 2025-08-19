package X;

import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.category.utils.Quad;
import com.bytedance.ies.ugc.aweme.horizon.experiment.SlidesPhotoResizeRatioSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0t78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657070t78 {
    @JvmStatic
    public static Integer LIZ(Aweme aweme, Quad quad) {
        float fFloatValue;
        float f;
        if (aweme == null) {
            return null;
        }
        aweme.getAid();
        int iIntValue = ((Number) quad.getFirst()).intValue();
        int iIntValue2 = ((Number) quad.getSecond()).intValue();
        int iIntValue3 = ((Number) quad.getThird()).intValue();
        int iIntValue4 = ((Number) quad.getFourth()).intValue();
        if (Math.min(iIntValue, iIntValue2) <= 0) {
            return null;
        }
        Lazy lazy = SlidesPhotoResizeRatioSetting.LIZ;
        if (((Number) lazy.getValue()).floatValue() > 0.0f) {
            fFloatValue = ((Number) lazy.getValue()).floatValue();
        } else {
            fFloatValue = 0.5625f;
        }
        if (iIntValue2 == 0) {
            f = 1.0f;
        } else {
            f = iIntValue / iIntValue2;
        }
        LogLevel logLevel = LogLevel.VERBOSE;
        if (C1664950tJq.LIZJ(f, fFloatValue)) {
            return Integer.valueOf(iIntValue4);
        }
        int i = (int) (iIntValue3 / f);
        if (i >= iIntValue4) {
            return Integer.valueOf(iIntValue4);
        }
        return Integer.valueOf((iIntValue4 + i) / 2);
    }
}
