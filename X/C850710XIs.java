package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850710XIs {
    public static final float LIZ(float f) {
        return UIUtils.dip2Px(ApplicationHolder.getApplication(), f);
    }

    public static final float LIZIZ(int i) {
        return UIUtils.dip2Px(ApplicationHolder.getApplication(), i);
    }

    public static final int LIZLLL(int i) {
        return UIUtils.px2dip(ApplicationHolder.getApplication(), i);
    }

    public static final int LIZJ(int i) {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
