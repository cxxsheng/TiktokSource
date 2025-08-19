package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0w1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769160w1v implements InvocationHandler {
    public final Object a;
    public boolean b;

    public C1769160w1v(Object obj) {
        this.a = obj;
    }

    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedHandleException, needHandleException: ");
        sb.append(z);
        C1766350vxO.LIZLLL("ICameraDeviceUser", StringBuilderCache.release(sb));
        this.b = z;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Exception {
        String message;
        try {
            C1766350vxO.LIZLLL("ICameraDeviceUser", "method: " + method.getName() + " has been invoked.");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.dynamicproxy.AnyProxyYouWant", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("exception occurred：");
            sb.append(e.getClass().getName());
            sb.append(", message: ");
            sb.append(e.getMessage());
            sb.append(", cause: ");
            sb.append(e.getCause());
            sb.append(", cause message: ");
            if (e.getCause() != null) {
                message = e.getCause().getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            C1766350vxO.LIZIZ("ICameraDeviceUser", sb.toString());
            if (e instanceof InvocationTargetException) {
                Throwable cause = e.getCause();
                if (cause == null || !cause.getClass().getName().equals("android.os.ServiceSpecificException") || cause.getMessage() == null || !cause.getMessage().contains("Attempt to use camera from a different process than original client") || !this.b || method.getName() == null || (!method.getName().equals("endConfigure") && !method.getName().equals("deleteStream") && !method.getName().equals("waitUntilIdle"))) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw e;
                }
                throw new IllegalArgumentException("The multi-process exception occurred when closed preview session on some special devices, so convert the exception to IllegalArgumentException.", cause);
            }
            throw e;
        }
    }
}
