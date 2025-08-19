package X;

import androidx.fragment.app.FragmentManager;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* renamed from: X.15gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20624515gO<T> extends AbstractC20624915gS<T> {
    public abstract FragmentManager LJ();

    public AbstractC20624515gO(T t2) {
        super(t2);
    }

    @Override // X.AbstractC20624915gS
    public final void LIZLLL(String str, String str2, String str3, int i, int i2, String... strArr) {
        FragmentManager fragmentManagerLJ = LJ();
        if (fragmentManagerLJ.findFragmentByTag("RationaleDialogFragmentCompat") instanceof RationaleDialogFragmentCompat) {
            return;
        }
        RationaleDialogFragmentCompat.newInstance(str, str2, str3, i, i2, strArr).showAllowingStateLoss(fragmentManagerLJ, "RationaleDialogFragmentCompat");
    }
}
