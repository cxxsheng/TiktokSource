package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.IMEnterChatServiceLogicDispatchOptExp;
import com.ss.android.ugc.aweme.rips.DINotFoundException;
import com.ss.android.ugc.aweme.rips.DIProviderException;
import com.ss.android.ugc.aweme.rips.DuplicateDIException;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279951E5u {
    public final ConcurrentHashMap<C550401yV, Object> LIZ;
    public final ConcurrentHashMap<C550401yV, Function0<?>> LIZIZ;
    public final TransmitHandler LIZJ;
    public final Function1<Class<? extends RipsServiceLogic>, RipsServiceLogic> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C2279951E5u(Function1<? super Class<? extends RipsServiceLogic>, ? extends RipsServiceLogic> serviceLogicProvider) {
        Intrinsics.checkNotNullParameter(serviceLogicProvider, "serviceLogicProvider");
        this.LIZLLL = serviceLogicProvider;
        this.LIZ = new ConcurrentHashMap<>();
        this.LIZIZ = new ConcurrentHashMap<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsContainer_<init>_sHandler");
        this.LIZJ = transmitHandler;
    }

    public final <T> T LIZ(Class<T> rClass, String str) {
        Intrinsics.checkNotNullParameter(rClass, "rClass");
        T t2 = (T) LIZIZ(rClass, str);
        if (t2 == null) {
            C550401yV c550401yV = new C550401yV(str, rClass);
            Function0<?> function0 = this.LIZIZ.get(c550401yV);
            if (function0 != null) {
                T t3 = (T) function0.invoke();
                if ((t3 instanceof Object) && t3 != null) {
                    LIZJ(c550401yV, t3, true);
                    return t3;
                }
                throw new DIProviderException(rClass);
            }
            throw new DINotFoundException(rClass);
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1E5u] */
    public final <T> T LIZIZ(Class<T> rClass, String str) {
        Intrinsics.checkNotNullParameter(rClass, "rClass");
        C550401yV c550401yV = new C550401yV(str, rClass);
        T t2 = (T) this.LIZ.get(c550401yV);
        T t3 = null;
        if (!(t2 instanceof Object)) {
            t2 = null;
        } else {
            if (t2 == null) {
            }
            return t2;
        }
        Function0<?> function0 = this.LIZIZ.get(c550401yV);
        if (function0 != null) {
            t2 = (T) function0.invoke();
            if (!(t2 instanceof Object)) {
                t2 = null;
            } else if (t2 != null) {
                LIZJ(c550401yV, t2, true);
                return t2;
            }
        }
        Lazy lazy = IMEnterChatServiceLogicDispatchOptExp.LIZ;
        if (((Boolean) IMEnterChatServiceLogicDispatchOptExp.LIZJ.getValue()).booleanValue() && RipsServiceLogic.class.isAssignableFrom(rClass)) {
            ?? Invoke = this.LIZLLL.invoke(rClass);
            if ((Invoke instanceof Object) && (t3 = Invoke) != null) {
                LIZJ(c550401yV, t3, true);
                return t3;
            }
            return t3;
        }
        return t2;
    }

    public final C2280001E5z LIZLLL(Class rClass, Object value, String str) {
        Intrinsics.checkNotNullParameter(rClass, "rClass");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ(new C550401yV(str, rClass), value, false);
        return new C2280001E5z(this, str, value);
    }

    public final void LIZJ(C550401yV c550401yV, Object obj, boolean z) {
        if (z) {
            this.LIZ.put(c550401yV, obj);
            return;
        }
        if (this.LIZ.putIfAbsent(c550401yV, obj) == null || !(!Intrinsics.areEqual(r0, obj))) {
            return;
        }
        Type type = c550401yV.LIZ;
        Intrinsics.checkNotNullExpressionValue(type, "key.type");
        throw new DuplicateDIException(type);
    }
}
