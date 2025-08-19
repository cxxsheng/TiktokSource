package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.UnStickyLifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780460wK9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map.Entry entry, IFeedComponent iFeedComponent) {
        try {
            Method[] declaredMethods = iFeedComponent.getClass().getDeclaredMethods();
            Intrinsics.checkNotNull(declaredMethods);
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(method.getName(), entry.getKey()) && !method.isAnnotationPresent(UnStickyLifecycle.class)) {
                    Object[] objArr = (Object[]) entry.getValue();
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, iFeedComponent, Arrays.copyOf(objArr, objArr.length));
                        return;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.fee48", "dis2lif1metbref1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        return;
                    } catch (IllegalArgumentException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.fee48", "dis2lif1metbref1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        return;
                    } catch (InvocationTargetException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ut.fee48", "dis2lif1metbref1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        } catch (SecurityException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.ut.fee48", "dis2lif1metbref1", "java/lang/SecurityException", ProfileManager.VERSION);
        }
    }
}
