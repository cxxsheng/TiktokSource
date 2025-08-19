package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16I0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16I0 {
    public final int LIZ;
    public float LIZIZ;
    public final TransformGestureDetector LIZJ;

    public final float LIZ() {
        float f = 1 - (this.LIZJ.f / this.LIZ);
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.3f) {
            return 0.3f;
        }
        return f;
    }

    public C16I0(TransformGestureDetector detector, Context context) {
        int i;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.LIZJ = detector;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            i = displayMetrics.heightPixels;
        } else {
            i = 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        this.LIZ = (i + (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 ? context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) : 0)) / 2;
        this.LIZIZ = 0.4f;
    }
}
