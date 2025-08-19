package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0H4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC439430H4w<V> implements Callable {
    public static final CallableC439430H4w<V> a = new CallableC439430H4w<>();

    @Override // java.util.concurrent.Callable
    public final Object call() throws NoSuchMethodException, SecurityException {
        try {
            int defaultBitmapDensity = C1275970jCS.LIZ.getDefaultBitmapDensity();
            if (defaultBitmapDensity > 0) {
                Method declaredMethod = Bitmap.class.getDeclaredMethod("setDefaultDensity", Integer.TYPE);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{Integer.valueOf(defaultBitmapDensity)});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.scr1.DensityModifyDispatcher$setBitmapDefaultDensity$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
