package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.03dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C927803dB {
    public static boolean LIZ(Context context) {
        Activity activity;
        boolean z;
        View viewFindViewById;
        int measuredHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) != null && (measuredHeight = viewFindViewById.getMeasuredHeight()) > 0) {
            screenHeight += measuredHeight;
        }
        if (screenWidth * 17 > screenHeight * 10) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (screenHeight > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 800, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                return false;
            }
            return true;
        }
        if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) || screenHeight > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 800, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return false;
        }
        return true;
    }
}
