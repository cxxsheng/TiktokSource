package X;

import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.UnDeadLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440720H9v implements InvocationHandler {
    public final List<Integer> a = new ArrayList();
    public final IBinder b;

    public C440720H9v(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean zContains;
        String name = method.getName();
        if ("transact".equals(name) && objArr != null && objArr.length == 4 && (objArr[3] instanceof Integer)) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Integer) {
                int iIntValue = ((Integer) obj2).intValue();
                synchronized (this.a) {
                    zContains = ((ArrayList) this.a).contains(Integer.valueOf(iIntValue));
                }
                if (zContains) {
                    objArr[3] = Integer.valueOf(((Integer) objArr[3]).intValue() | 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.b);
                    sb.append("#");
                    sb.append(name);
                    sb.append(" invoked, c = ");
                    sb.append(iIntValue);
                    UnDeadLog.d("IpcProxyImpl", StringBuilderCache.release(sb));
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.b, objArr);
    }
}
