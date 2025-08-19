package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1905707Rs extends C1905607Rr {
    public final Function2<C1905707Rs, Boolean, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Unit> f1255t;

    @Override // X.C1904207Rd
    public final View.OnClickListener LJII() {
        return new ACListenerS40S0100000_2(this, 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905707Rs(Function0 onHelpIconClick, Function2 onChanged) {
        super("口播转评论", C1905807Rt.LIZIZ().a, null, 60);
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        Intrinsics.checkNotNullParameter(onHelpIconClick, "onHelpIconClick");
        this.s = onChanged;
        this.f1255t = onHelpIconClick;
    }

    @Override // X.C1905607Rr, X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LIZLLL(holder, z);
        this.s.invoke(this, Boolean.valueOf(z));
    }
}
