package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ab.SplashBgOptInHuaweiAB;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ED, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19ED {
    @JvmStatic
    public static final Drawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = null;
        if ((C442330HGa.LJIIIZ() || C442330HGa.LJIIIIZZ()) && C442330HGa.LJII()) {
            Lazy lazy = SplashBgOptInHuaweiAB.LIZ;
            if (((Boolean) SplashBgOptInHuaweiAB.LIZ.getValue()).booleanValue()) {
                try {
                    drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f082f00, context.getTheme());
                    return drawable;
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.bus11", "gbgdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    ALog.e("BusinessSplashBgNormal", "getBgDrawable in huawei or honor error");
                    return drawable;
                }
            }
        }
        try {
            drawable = ResourcesCompat.getDrawable(new Resources(context.getResources().getAssets(), null, context.getResources().getConfiguration()), R.drawable.__res_0x7f082f00, context.getTheme());
            return drawable;
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.bus11", "gbgdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ALog.e("BusinessSplashBgNormal", "getBgDrawable in nor huawei error");
            return drawable;
        }
    }
}
