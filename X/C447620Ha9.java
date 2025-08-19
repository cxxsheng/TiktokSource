package X;

import android.content.IntentFilter;
import java.lang.reflect.Method;

/* renamed from: X.0Ha9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447620Ha9 extends AbstractC447610Ha8 {
    public static volatile C447620Ha9 b;
    public final C447650HaC a = new C447650HaC();

    @Override // X.AbstractC447610Ha8
    public final void LIZ(Method method, Object[] objArr, Object obj) {
    }

    public static C447620Ha9 LIZJ() {
        if (b == null) {
            synchronized (C447620Ha9.class) {
                if (b == null) {
                    b = new C447620Ha9();
                }
            }
        }
        return b;
    }

    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        IntentFilter intentFilter;
        if ("registerReceiverWithFeature".equals(method.getName()) && objArr != null && objArr.length >= 6) {
            Object obj2 = objArr[5];
            if ((obj2 instanceof IntentFilter) && (intentFilter = (IntentFilter) obj2) != null && intentFilter.hasAction("action_force_invalidate")) {
                C447650HaC c447650HaC = this.a;
                c447650HaC.LIZ = true;
                c447650HaC.LIZIZ = null;
                return c447650HaC;
            }
        }
        return new C447650HaC();
    }
}
