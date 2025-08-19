package X;

import android.content.Context;
import android.view.OrientationEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270181Dmf extends OrientationEventListener {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        if (Math.abs(i - 90) < this.LIZ || Math.abs(i - 270) < this.LIZ) {
            this.LIZIZ.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2270181Dmf(Context context, Function0 invoker) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.LIZ = 45;
        this.LIZIZ = invoker;
    }
}
