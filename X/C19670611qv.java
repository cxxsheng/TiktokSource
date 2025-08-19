package X;

import com.bytedance.ies.sve_core.PureWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19670611qv implements InterfaceC19669111qg {
    public final InterfaceC19669111qg a;
    public final C19670711qw b;
    public boolean c;
    public boolean d;

    @Override // X.InterfaceC19666511qG
    public final C19670711qw ng() {
        return this.b;
    }

    public C19670611qv(InterfaceC19669111qg origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.a = origin;
        this.b = new C19670711qw(0);
        this.c = true;
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.b.LIZJ = System.currentTimeMillis();
        } else {
            this.b.LIZJ = System.currentTimeMillis() - this.b.LIZJ;
        }
    }

    public final void LIZIZ(boolean z) {
        if (!this.c) {
            return;
        }
        if (z) {
            this.b.LJ = System.currentTimeMillis();
        } else {
            this.b.LJ = System.currentTimeMillis() - this.b.LJ;
            this.c = false;
        }
    }

    public final void LIZJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ(false);
        this.b.LIZLLL = System.currentTimeMillis();
        callback.invoke();
        this.b.LIZLLL = System.currentTimeMillis() - this.b.LIZLLL;
    }

    public final void LIZLLL(InterfaceC673990QPa props) {
        PureWidget pureWidget;
        InterfaceC19673111rK interfaceC19673111rK;
        Intrinsics.checkNotNullParameter(props, "props");
        if (this.d) {
            return;
        }
        this.d = true;
        Object obj = this.a;
        if ((obj instanceof PureWidget) && (pureWidget = (PureWidget) obj) != null && !pureWidget.isDestroyed && (props instanceof InterfaceC19673111rK) && (interfaceC19673111rK = (InterfaceC19673111rK) props) != null) {
            pureWidget.sendIntent(new C19672111rA(interfaceC19673111rK.getId(), pureWidget.contentView, this.b));
        }
    }
}
