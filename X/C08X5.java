package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.08X5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08X5 {
    public static float LIZ() {
        int i = C08X4.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1 && i != 2) {
            return 1.0f;
        }
        return 1.15f;
    }

    public static boolean LIZIZ() {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (!c21620319cc.LIZLLL() || !ABManager.getInstance().getBooleanValue(true, "feed_ec_anchor_large_font_adaptation", 31744, false) || !ArraysKt___ArraysKt.contains(new FeedFontMode[]{FeedFontMode.SCALE_115, FeedFontMode.SCALE_130}, c21620319cc.LIZIZ())) {
            return false;
        }
        return true;
    }
}
