package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("watermark_res_setting")
/* renamed from: X.011X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011X {
    @JvmStatic
    public static final String LIZ() {
        return ABManager.getInstance().getStringValue(true, "watermark_res_setting", 31744, "");
    }
}
