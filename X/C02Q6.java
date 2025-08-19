package X;

import android.graphics.Region;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Q6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Q6 implements InvocationHandler {
    public Region a;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] args) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Field declaredField = args[0].getClass().getDeclaredField("touchableRegion");
            declaredField.setAccessible(true);
            Field declaredField2 = args[0].getClass().getDeclaredField("mTouchableInsets");
            declaredField2.setAccessible(true);
            if (this.a != null) {
                Object obj = declaredField.get(args[0]);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Region");
                Region region = this.a;
                Intrinsics.checkNotNull(region);
                ((Region) obj).set(region);
                declaredField2.set(args[0], 3);
            } else {
                declaredField2.set(args[0], 0);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.onc", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
