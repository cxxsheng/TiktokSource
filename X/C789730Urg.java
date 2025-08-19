package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Urg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789730Urg {
    public final PthreadHandlerThreadV2 LIZ;
    public TransmitHandler LIZIZ;

    public C789730Urg(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = new PthreadHandlerThreadV2(name);
    }

    public final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.myLooper(), this.LIZ.getLooper())) {
            runnable.invoke();
            return;
        }
        TransmitHandler transmitHandler = this.LIZIZ;
        if (transmitHandler == null) {
            return;
        }
        transmitHandler.post(new RunnableC783560Uhj(runnable));
    }
}
