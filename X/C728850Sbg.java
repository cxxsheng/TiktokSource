package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728850Sbg implements C0SEV {
    public final C728830Sbe a;

    @Override // X.C0SEV
    public final void LIZJ() {
        this.a.LIZJ();
    }

    @Override // X.C0SEV
    public final View getContentView() {
        C728830Sbe c728830Sbe = this.a;
        c728830Sbe.getContentView();
        return c728830Sbe;
    }

    @Override // X.C0SEV
    public final void hide() {
        this.a.hide();
    }

    @Override // X.C0SEV
    public final boolean isShowing() {
        return this.a.isShowing();
    }

    public C728850Sbg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (C728830Sbe) C728500Sb7.LIZ.LIZ(context);
    }

    @Override // X.C0SEV
    public final int LIZ(int i, int i2, boolean z, boolean z2) {
        return this.a.LIZ(i, i2, z, z2);
    }

    @Override // X.C0SEV
    public final int LIZIZ(int i, int i2, boolean z, boolean z2) {
        this.a.LIZIZ(i, i2, z, z2);
        return 0;
    }
}
