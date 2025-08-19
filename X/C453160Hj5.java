package X;

/* renamed from: X.0Hj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453160Hj5 implements InterfaceC1146880fqF {
    @Override // X.InterfaceC1146880fqF
    public final void onDialogDismiss() {
        C462540HyD.onEvent("evaluate_pop_close", null);
    }

    @Override // X.InterfaceC1146880fqF
    public final void onDialogShow() {
        C462540HyD.onEvent("evaluate_pop_show", null);
    }

    @Override // X.InterfaceC1146880fqF
    public final void LIZ() {
        C462540HyD.onEvent("evaluate_pop_good", null);
        C462490Hy8.LIZLLL().LJI(false);
    }

    @Override // X.InterfaceC1146880fqF
    public final void LIZIZ() {
        C462540HyD.onEvent("evaluate_pop_bad", null);
        C462490Hy8.LIZLLL().getClass();
        C462490Hy8.LJFF();
    }
}
