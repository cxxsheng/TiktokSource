package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.widget.SwipeBackLayout;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297460jl7 {
    public final Activity LIZ;
    public final boolean LIZIZ;
    public InterfaceC1297480jl9 LIZJ;
    public SwipeBackLayout LIZLLL;
    public float LJ;
    public boolean LJFF;

    public final void LIZ(boolean z) {
        if (!this.LIZIZ) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            this.LIZ.setTranslucent(z);
            if (!z) {
                return;
            }
        } else if (z) {
            C0JW1.LIZ(this.LIZ);
        } else {
            Activity activity = this.LIZ;
            try {
                Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.act20", "con1acftra10", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        this.LIZ.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    public C1297460jl7(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = z;
    }
}
