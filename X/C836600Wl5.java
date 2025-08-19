package X;

import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836600Wl5 {
    public static final float LIZ(Number number) {
        float fFloatValue = number.floatValue();
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkExpressionValueIsNotNull(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        return TypedValue.applyDimension(1, fFloatValue, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics());
    }
}
