package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.IVideoEffectProcessor;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* renamed from: X.0OhZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C630580OhZ implements InvocationHandler {
    public final IVideoEffectProcessor.EffectMsgListener a;
    public WeakReference<Object> b;

    public C630580OhZ(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        this.a = effectMsgListener;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String str;
        boolean z = true;
        if (method.getName().equals("onMessageReceived")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke method:");
            sb.append(method);
            sb.append(" args ");
            sb.append(objArr.length);
            sb.append(" listener ");
            sb.append(this.a);
            C1614180rzx.LIZ(3, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
            int iIntValue = ((Integer) objArr[0]).intValue();
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            int iIntValue3 = ((Integer) objArr[2]).intValue();
            Object obj2 = objArr[3];
            if (obj2 == null) {
                str = "";
            } else {
                str = (String) obj2;
            }
            IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.a;
            if (effectMsgListener != null) {
                effectMsgListener.onMessageReceived(iIntValue, iIntValue2, iIntValue3, str);
            }
            return obj;
        }
        if (objArr == null) {
            objArr = C630570OhY.LJFF;
        }
        if (objArr.length == 0 && method.getName().equals("hashCode")) {
            return Integer.valueOf(hashCode());
        }
        if (objArr.length == 1 && method.getName().equals("equals") && method.getParameterTypes()[0] == Object.class) {
            Object obj3 = objArr[0];
            if (obj3 == null) {
                return Boolean.FALSE;
            }
            if (obj == obj3) {
                return Boolean.TRUE;
            }
            Class<?> cls = obj.getClass();
            if ((!cls.isInstance(obj3) && (!Proxy.isProxyClass(obj3.getClass()) || !Arrays.equals(obj3.getClass().getInterfaces(), cls.getInterfaces()))) || !equals(Proxy.getInvocationHandler(obj3))) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (objArr.length == 0 && method.getName().equals("toString")) {
            return toString();
        }
        return obj;
    }
}
