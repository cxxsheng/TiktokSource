package X;

import android.content.Context;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05BW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05BW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final float LIZ(float f) {
        return (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f;
    }

    @JvmStatic
    public static final float LIZIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }
}
