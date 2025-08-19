package com.bytedance.alliance.hipc;

import X.C0HTH;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class IpcProxyImpl implements InvocationHandler {
    public final List<Integer> mOnewayCodeList = new ArrayList();
    public final IBinder mTarget;

    public IpcProxyImpl(IBinder iBinder) {
        this.mTarget = iBinder;
    }

    private boolean hasCode(int i) {
        boolean zContains;
        synchronized (this.mOnewayCodeList) {
            zContains = this.mOnewayCodeList.contains(Integer.valueOf(i));
        }
        return zContains;
    }

    public boolean newProxy(int i) {
        boolean zAdd;
        synchronized (this.mOnewayCodeList) {
            if (this.mOnewayCodeList.contains(Integer.valueOf(i))) {
                zAdd = true;
            } else {
                zAdd = this.mOnewayCodeList.add(Integer.valueOf(i));
            }
        }
        return zAdd;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if ("transact".equals(name) && objArr != null && objArr.length == 4 && (objArr[3] instanceof Integer)) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Integer) {
                int iIntValue = ((Integer) obj2).intValue();
                if (hasCode(iIntValue)) {
                    objArr[3] = Integer.valueOf(((Integer) objArr[3]).intValue() | 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.mTarget);
                    sb.append("#");
                    sb.append(name);
                    sb.append(" invoked, c = ");
                    sb.append(iIntValue);
                    C0HTH.LIZ("IpcProxyImpl", StringBuilderCache.release(sb));
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mTarget, objArr);
    }
}
