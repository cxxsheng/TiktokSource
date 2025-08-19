package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595820rWL implements InterfaceC1595920rWV {
    public final /* synthetic */ C1595690rW8 LIZ;
    public final /* synthetic */ C039O LIZIZ;
    public final /* synthetic */ InterfaceC1595920rWV LIZJ;

    @Override // X.InterfaceC1595920rWV
    public final void LIZ(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ.LIZIZ.LIZLLL(this.LIZIZ);
        this.LIZJ.LIZ(drawable);
    }

    @Override // X.InterfaceC1595920rWV
    public final void LIZIZ(String str, Throwable th) {
        this.LIZ.LIZIZ.LIZIZ(this.LIZIZ, str, th);
        this.LIZJ.LIZIZ(null, null);
    }

    public C1595820rWL(C1595690rW8 c1595690rW8, C039O c039o, C1595810rWK c1595810rWK) {
        this.LIZ = c1595690rW8;
        this.LIZIZ = c039o;
        this.LIZJ = c1595810rWK;
    }
}
