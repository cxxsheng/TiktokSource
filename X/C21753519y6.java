package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.19y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21753519y6 implements InvocationHandler {
    public final List<String> a;
    public boolean b;
    public String c;

    public C21753519y6(List<String> list) {
        this.a = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = C1292090jcS.LIZIZ;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.b = true;
            return null;
        }
        if (name.equals("protocols") && objArr.length == 0) {
            return this.a;
        }
        if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.contains(list.get(i))) {
                        String str = (String) list.get(i);
                        this.c = str;
                        return str;
                    }
                }
                String str2 = this.a.get(0);
                this.c = str2;
                return str2;
            }
        }
        if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
            this.c = (String) objArr[0];
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, objArr);
    }
}
