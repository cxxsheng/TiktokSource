package X;

import android.graphics.Color;
import android.graphics.Paint;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("enable_danmaku_adjust_shadow")
/* renamed from: X.08HJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HJ {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "enable_danmaku_adjust_shadow", 31744, false);

    public static void LIZ(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        if (!LIZ) {
            return;
        }
        if (C225500nC.LIZ) {
            paint.setShadowLayer(0.01f, 0.0f, TypedValue.applyDimension(1, (float) 0.3d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), Color.argb(128, 0, 0, 0));
        } else {
            float f = (float) 0.2d;
            paint.setShadowLayer(0.01f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), Color.argb(128, 0, 0, 0));
        }
    }
}
