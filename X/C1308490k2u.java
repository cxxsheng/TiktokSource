package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308490k2u extends AbstractC1309620k4j {
    public final InterfaceC1309350k4I i;
    public final int j;
    public final boolean k;
    public boolean l;

    public C1308490k2u() {
        this(null, 0, 7);
    }

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3655;
    }

    public final void LJJ() {
        TeenSeekBarWidgetView teenSeekBarWidgetView;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar;
        FragmentActivity fragmentActivity;
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        if (this.l) {
            AbstractC1309630k4k abstractC1309630k4k = this.h;
            if ((abstractC1309630k4k instanceof TeenSeekBarWidgetView) && (teenSeekBarWidgetView = (TeenSeekBarWidgetView) abstractC1309630k4k) != null && (teenCustomizedUISeekBar = teenSeekBarWidgetView.s) != null) {
                Activity activityLJIILL = LJIILL();
                if (!(activityLJIILL instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLJIILL) == null || (supportSeekBarFrameLayout = C1300320jpj.LIZ(fragmentActivity).a) == null) {
                    return;
                }
                C1306740k05.LIZ(supportSeekBarFrameLayout, teenCustomizedUISeekBar);
            }
        }
    }

    @Override // X.AbstractC1309620k4j, X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIJ(view);
        LJJ();
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new TeenSeekBarWidgetView(view, this.i, this.j, this.k);
    }

    public C1308490k2u(InterfaceC1309350k4I interfaceC1309350k4I, int i, int i2) {
        boolean z;
        interfaceC1309350k4I = (i2 & 1) != 0 ? null : interfaceC1309350k4I;
        i = (i2 & 2) != 0 ? -1 : i;
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.i = interfaceC1309350k4I;
        this.j = i;
        this.k = z;
    }
}
