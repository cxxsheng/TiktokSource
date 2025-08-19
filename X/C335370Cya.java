package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335370Cya {
    public static boolean LIZ() {
        float fFloatValue;
        if (ECExperiments.LJJIFFI() != 1 && ECExperiments.LJJIFFI() != 2) {
            return false;
        }
        Float fValueOf = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
        if (fValueOf.floatValue() > 0.0f) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float f = r3.widthPixels / fFloatValue;
        if (ExperimentEntityUtiilKt.setting("iesec_pdp_small_device_width", Integer.class, 360, Setting.INSTANCE.isSticky()) == null) {
            Intrinsics.throwNpe();
        }
        if (f < ((Number) r0).intValue()) {
            return false;
        }
        return true;
    }
}
