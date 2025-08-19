package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199870hDi implements C0QLV {
    public final Activity a;
    public final Lazy b;

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        ComponentCallbacks2 componentCallbacks2 = this.a;
        if (componentCallbacks2 instanceof C0QLV) {
            return ((C0QLV) componentCallbacks2).getInflater();
        }
        return (InterfaceC1017790cU2) this.b.getValue();
    }

    public C1199870hDi(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 983));
    }
}
