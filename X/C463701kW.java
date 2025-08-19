package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C463701kW implements InvocationHandler {
    public InterfaceC463801kX a;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        InterfaceC463801kX interfaceC463801kX = this.a;
        if (interfaceC463801kX != null) {
            Object obj2 = args[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.videoshop.fullscreen.FullScreenOperator");
            Object obj3 = args[2];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            Object obj4 = args[3];
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj4).intValue();
            Object obj5 = args[4];
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FullScreenOperator: ");
            sb.append(obj2);
            sb.append(", targetOrientation: ");
            sb.append(iIntValue);
            sb.append(", currentOrientation: ");
            sb.append(iIntValue2);
            sb.append(", systemAutoRotateEnabled: ");
            sb.append(zBooleanValue);
            ALogger.i("ScreenOrientationChangeListenerProxy", StringBuilderCache.release(sb));
            interfaceC463801kX.LIZ(iIntValue, iIntValue2, zBooleanValue);
            return null;
        }
        return null;
    }
}
