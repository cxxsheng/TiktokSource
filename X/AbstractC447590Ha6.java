package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Ha6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC447590Ha6 implements InvocationHandler {
    public boolean hookSuccess;
    public Object mBase;
    public String TAG = getLogTag();
    public final Set<AbstractC447610Ha8> mAbsMethodInvokeProxySet = new HashSet();

    public abstract boolean doHook();

    public abstract String getLogTag();

    public synchronized boolean addMethodInvokeProxy(AbstractC447610Ha8 abstractC447610Ha8) {
        if (abstractC447610Ha8 == null) {
            return false;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add MethodInvokeProxy to mMethodInvokeProxySet:");
        sb.append(abstractC447610Ha8);
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        if (!this.hookSuccess) {
            C0HZA.LIZIZ(this.TAG, "not hook success,star hook");
            this.hookSuccess = doHook();
        } else {
            C0HZA.LIZIZ(this.TAG, "has hook success,needn't hook");
        }
        if (this.hookSuccess) {
            synchronized (this.mAbsMethodInvokeProxySet) {
                this.mAbsMethodInvokeProxySet.add(abstractC447610Ha8);
            }
        }
        return this.hookSuccess;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Object[] array;
        synchronized (this.mAbsMethodInvokeProxySet) {
            array = this.mAbsMethodInvokeProxySet.toArray();
        }
        for (Object obj2 : array) {
            AbstractC447610Ha8 abstractC447610Ha8 = (AbstractC447610Ha8) obj2;
            if (abstractC447610Ha8 != null) {
                C447650HaC c447650HaCLIZIZ = abstractC447610Ha8.LIZIZ(this.mBase, method, objArr);
                if (c447650HaCLIZIZ.LIZ) {
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("intercept ");
                    sb.append(method.getName());
                    sb.append(" method");
                    C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
                    return c447650HaCLIZIZ.LIZIZ;
                }
            }
        }
        Object obj3 = this.mBase;
        if (obj3 != null) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, objArr);
            for (Object obj4 : array) {
                ((AbstractC447610Ha8) obj4).LIZ(method, objArr, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            }
            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        }
        return null;
    }
}
