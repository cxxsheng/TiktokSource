package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842950WvK {
    public static final int LIZIZ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final String LJ(int i) {
        Resources resources = AppUtils.LIZ().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources.getString(i);
    }

    public static final int LJFF(ComponentActivity componentActivity) {
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (C845590Wza.LIZLLL(componentActivity) && componentActivity != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = componentActivity.getResources()), "navigation_bar_height", "dimen", "android")) > 0) {
            return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static final int LIZJ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public static final Drawable LIZLLL(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(AppUtils.LIZ(), i);
    }

    public static final int LIZ(float f, int i) {
        int i2 = (int) ((f * 255) + 0.5f);
        if (i2 >= 0 && i2 < 256) {
            return (i2 << 24) | (i & ViewCompat.MEASURED_SIZE_MASK);
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
