package X;

import android.graphics.drawable.Animatable;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import java.lang.reflect.Method;

/* renamed from: X.0ymM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874830ymM {
    public static final Method LIZ;

    static {
        try {
            LIZ = AnimatedDrawable2.class.getDeclaredMethod("setPrivateFrameScheduler", InterfaceC1890990zCQ.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ima8.gam102", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Animatable animatable) {
        Method method;
        if ((animatable instanceof AnimatedDrawable2) && (method = LIZ) != null) {
            C406740FqP c406740FqP = new SettingKey<Boolean>() { // from class: X.0FqP
                {
                    Boolean bool = Boolean.TRUE;
                }
            };
            if (c406740FqP.getValue() != null && c406740FqP.getValue().booleanValue()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, animatable, new Object[]{new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend())});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.com.ima8.gam102", "fixslo2bug", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
