package X;

import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0qwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1573420qwD<T extends QModel> extends AbstractC1573430qwE<T> {
    public T LJ;

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    @Override // X.AbstractC1573430qwE
    public final void LIZIZ() {
        Fragment fragment;
        FragmentActivity activity;
        Fragment fragment2;
        C1673740tY1 c1673740tY1LIZ;
        Fragment fragment3;
        C1673830tYA<Boolean> c1673830tYA;
        Fragment fragment4 = this.LIZ;
        if (fragment4 != null && fragment4.getActivity() != null && (fragment = this.LIZ) != null && (activity = fragment.getActivity()) != null && activity.getApplication() != null && (fragment2 = this.LIZ) != null && (c1673740tY1LIZ = C08OV.LIZ(fragment2, 6)) != null && (fragment3 = this.LIZ) != null && (c1673830tYA = c1673740tY1LIZ.b) != null) {
            c1673830tYA.observe(fragment3, new AObjectS168S0100000_31(this, 88), true);
        }
    }
}
