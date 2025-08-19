package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenSeekBarAnimateState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309340k4H extends AbstractC1309620k4j {
    public final InterfaceC1309350k4I i;

    public C1309340k4H() {
        this(0);
    }

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3655;
    }

    public C1309340k4H(int i) {
        this.i = null;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final InterfaceC1309350k4I interfaceC1309350k4I = this.i;
        return new TeenSeekBarWidgetView(view, interfaceC1309350k4I) { // from class: X.0k4D
            @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
            public final boolean LJIJJ() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
            public final int LJIILJJIL() {
                InterfaceC1309030k3m interfaceC1309030k3m = this.h;
                if (interfaceC1309030k3m != null) {
                    return (int) interfaceC1309030k3m.getCurPosition();
                }
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
            public final void LJIILLIIL() {
                TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
                if (teenCustomizedUISeekBar != null) {
                    float f = 0.0f;
                    long j = 0;
                    teenCustomizedUISeekBar.setDefaultAnimateState(new TeenSeekBarAnimateState(f, f, j, 0, UnitUtils.dp2px(10), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), 87, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), f, (boolean) (0 == true ? 1 : 0), j, 16239));
                }
                LJIJI(UnitUtils.dp2px(3));
                super.LJIILLIIL();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, interfaceC1309350k4I, 4);
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };
    }
}
