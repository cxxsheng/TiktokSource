package X;

import com.ss.android.vesdk.VEListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761410vpQ implements VEListener.VECallListener {
    public final /* synthetic */ Function1 LIZ;

    public C1761410vpQ(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // com.ss.android.vesdk.VEListener.VECallListener
    public final /* synthetic */ void onDone(int i) {
        this.LIZ.invoke(Integer.valueOf(i));
    }
}
