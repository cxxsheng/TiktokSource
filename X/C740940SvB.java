package X;

import com.ss.android.ugc.aweme.ab.TextStickerFontSizeSetting;
import kotlin.Lazy;

/* renamed from: X.0SvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740940SvB {
    public static final int LIZ;
    public static final float LIZIZ;

    static {
        int iIntValue;
        Lazy lazy = TextStickerFontSizeSetting.LIZ;
        Integer numValueOf = Integer.valueOf(((Number) TextStickerFontSizeSetting.LIZ.getValue()).intValue());
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 24;
        }
        LIZ = iIntValue;
        LIZIZ = 33.0f;
    }
}
