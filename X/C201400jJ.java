package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("text_sticker_black_market_min_width")
/* renamed from: X.00jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C201400jJ {
    @JvmStatic
    public static final float LIZ() {
        return ABManager.getInstance().getFloatValue(true, "text_sticker_black_market_min_width", 31744, 1.2f);
    }
}
