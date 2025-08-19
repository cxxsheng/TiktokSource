package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("subtitle_template_feature_max_duration")
/* renamed from: X.00kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C208300kQ {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "subtitle_template_feature_max_duration", 31744, 600000);
    }
}
