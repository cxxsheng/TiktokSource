package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327110kWw implements InterfaceC1299620job {
    public final Context a;
    public final Lifecycle b;
    public final List<InterfaceC1298840jnL> c;

    @Override // X.InterfaceC1299620job
    public final List<InterfaceC1298840jnL> A5() {
        return this.c;
    }

    @Override // X.InterfaceC1299620job
    public final Context getContext() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final void LIZ(InterfaceC1298840jnL widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        ((ArrayList) this.c).add(widget);
    }

    public C1327110kWw(FragmentActivity context, Lifecycle _lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        this.a = context;
        this.b = _lifecycle;
        this.c = new ArrayList();
    }
}
