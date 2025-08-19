package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728840Sbf implements InterfaceC1772730w7g {
    public final C728830Sbe LIZ;

    @Override // X.InterfaceC1772730w7g
    public final void LIZ() {
        this.LIZ.LJ();
    }

    @Override // X.InterfaceC1772730w7g
    public final void LIZJ() {
        this.LIZ.LJFF();
    }

    @Override // X.InterfaceC1772730w7g
    public final void hide() {
        this.LIZ.hide();
    }

    @Override // X.InterfaceC1772730w7g
    public final void LIZIZ() {
        View view;
        C728830Sbe c728830Sbe = this.LIZ;
        View view2 = c728830Sbe.d;
        if (view2 != null && view2.getVisibility() == 8 && (view = c728830Sbe.d) != null) {
            view.setVisibility(0);
        }
    }

    public C728840Sbf(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C728830Sbe c728830Sbe = new C728830Sbe(context);
        View view = c728830Sbe.c;
        if (view != null) {
            view.setBackground(c728830Sbe.getContext().getResources().getDrawable(R.drawable.__res_0x7f081c8d));
        }
        this.LIZ = c728830Sbe;
    }
}
