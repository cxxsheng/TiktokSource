package X;

import android.app.FragmentManager;
import android.os.Build;

/* renamed from: X.15gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20624415gN<T> extends AbstractC20624915gS<T> {
    public abstract FragmentManager LJ();

    public AbstractC20624415gN(T t2) {
        super(t2);
    }

    @Override // X.AbstractC20624915gS
    public final void LIZLLL(String str, String str2, String str3, int i, int i2, String... strArr) {
        FragmentManager fragmentManagerLJ = LJ();
        if (fragmentManagerLJ.findFragmentByTag("RationaleDialogFragment") instanceof DialogFragmentC20625115gU) {
            return;
        }
        DialogFragmentC20625115gU dialogFragmentC20625115gU = new DialogFragmentC20625115gU();
        dialogFragmentC20625115gU.setArguments(new C20625215gV(str2, str3, str, i, i2, strArr).LIZ());
        if ((Build.VERSION.SDK_INT >= 26 && fragmentManagerLJ.isStateSaved()) || dialogFragmentC20625115gU.b) {
            return;
        }
        dialogFragmentC20625115gU.show(fragmentManagerLJ, "RationaleDialogFragment");
    }
}
