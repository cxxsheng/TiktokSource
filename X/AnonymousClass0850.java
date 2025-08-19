package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0850, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0850 {
    public static final float LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LIZ = UIUtils.dip2Px(appContextManager.getApplicationContext(), 572.0f);
        LIZIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 556.0f);
        LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
