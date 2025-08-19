package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC785750UlG implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC785790UlK a;
    public final Function1<RunnableC785750UlG, Unit> b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RunnableC785750UlG) {
            return CheckNpe.checkEqual(((RunnableC785750UlG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAlignHelper$Entry:%s,%s", LIZ());
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.invoke(this);
    }

    public RunnableC785750UlG(C785740UlF message, Function1 runAction) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(runAction, "runAction");
        this.a = message;
        this.b = runAction;
    }
}
