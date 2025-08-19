package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308470k2s extends AbstractC1309620k4j {
    public final InterfaceC1309350k4I i;
    public Function0<Boolean> j;
    public boolean k;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3655;
    }

    public final void LJJ() {
        FragmentActivity fragmentActivity;
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        TeenSeekBarWidgetView teenSeekBarWidgetView;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar;
        if (this.k) {
            try {
                Activity activityLJIILL = LJIILL();
                if (!(activityLJIILL instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLJIILL) == null || (supportSeekBarFrameLayout = C1300320jpj.LIZ(fragmentActivity).a) == null) {
                    return;
                }
                AbstractC1309630k4k abstractC1309630k4k = this.h;
                if ((abstractC1309630k4k instanceof TeenSeekBarWidgetView) && (teenSeekBarWidgetView = (TeenSeekBarWidgetView) abstractC1309630k4k) != null && (teenCustomizedUISeekBar = teenSeekBarWidgetView.s) != null) {
                    C1306740k05.LIZ(supportSeekBarFrameLayout, teenCustomizedUISeekBar);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.w.tee57", "trseseebrdel2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C1308470k2s(C1308520k2x c1308520k2x) {
        this.i = c1308520k2x;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new TeenAlbumSeekBarWidgetView(view, this.i);
    }

    @Override // X.AbstractC1309620k4j, X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        TeenSeekBarWidgetView teenSeekBarWidgetView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIJ(view);
        Function0<Boolean> function0 = this.j;
        if (function0 != null && function0.invoke().booleanValue()) {
            AbstractC1309630k4k abstractC1309630k4k = this.h;
            if ((abstractC1309630k4k instanceof TeenAlbumSeekBarWidgetView) && (teenSeekBarWidgetView = (TeenSeekBarWidgetView) abstractC1309630k4k) != null) {
                View view2 = teenSeekBarWidgetView.f12923m;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = teenSeekBarWidgetView.f12923m;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                teenSeekBarWidgetView.LJIJJLI();
            }
        }
        LJJ();
    }
}
