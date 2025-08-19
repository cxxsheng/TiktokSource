package X;

import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.HotSpotTextSwitcher;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelDialog;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotSingleChannelDialog;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319470kKc extends AbstractC1319510kKg {
    public HotSpotChannelDialog a;
    public HotSpotSingleChannelDialog b;
    public C1319820kLB c;

    public final C1319820kLB V() {
        C1319820kLB c1319820kLB = this.c;
        if (c1319820kLB != null) {
            return c1319820kLB;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hotSpotDetailPageContext");
        return null;
    }

    @Override // X.AbstractC1319510kKg
    public final void U(final C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        this.c = hotSpotDetailPageContext;
        if (hotSpotDetailPageContext.c.isFromHotSearchRanking()) {
            TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.0kKd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.W(hotSpotDetailPageContext.f);
                }
            }, 0L);
        }
        hotSpotDetailPageContext.i.g.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 17));
        hotSpotDetailPageContext.h.k.observe(hotSpotDetailPageContext.a, new AObjectS165S0100000_28(this, 69));
    }

    public final void W(HotSpotMainViewModel hotSpotMainViewModel) {
        InterfaceC1319930kLM interfaceC1319930kLM = hotSpotMainViewModel.A;
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LJII();
        } else if (!V().d.isHideSpotPanelTabs()) {
            FragmentActivity fragmentActivity = V().b;
            if (fragmentActivity == null || fragmentActivity.isFinishing()) {
                return;
            }
            if (this.a == null) {
                HotSpotChannelDialog.Companion.getClass();
                this.a = new HotSpotChannelDialog();
            }
            HotSpotChannelDialog hotSpotChannelDialog = this.a;
            if (hotSpotChannelDialog != null) {
                hotSpotChannelDialog.resetRecommendWords(((HotSpotTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yvf)).getHeaderList());
            }
            HotSpotChannelDialog hotSpotChannelDialog2 = this.a;
            Intrinsics.checkNotNull(hotSpotChannelDialog2);
            if (!hotSpotChannelDialog2.isAdded() && fragmentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                HotSpotChannelDialog hotSpotChannelDialog3 = this.a;
                Intrinsics.checkNotNull(hotSpotChannelDialog3);
                hotSpotChannelDialog3.showNow(V().a.getChildFragmentManager(), "spot_channel_dialog");
            }
            FpsMonitorFactory.Companion.create("hotspot_channel_open_board").start();
            HotSpotChannelDialog hotSpotChannelDialog4 = this.a;
            Intrinsics.checkNotNull(hotSpotChannelDialog4);
            hotSpotChannelDialog4.setClickOpenTime(System.currentTimeMillis());
            return;
        }
        FragmentActivity fragmentActivity2 = V().b;
        if (fragmentActivity2 != null && !fragmentActivity2.isFinishing()) {
            if (this.b == null) {
                HotSpotSingleChannelDialog.Companion.getClass();
                this.b = new HotSpotSingleChannelDialog();
            }
            HotSpotSingleChannelDialog hotSpotSingleChannelDialog = this.b;
            Intrinsics.checkNotNull(hotSpotSingleChannelDialog);
            if (!hotSpotSingleChannelDialog.isAdded() && fragmentActivity2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                HotSpotSingleChannelDialog hotSpotSingleChannelDialog2 = this.b;
                Intrinsics.checkNotNull(hotSpotSingleChannelDialog2);
                hotSpotSingleChannelDialog2.showNow(V().a.getChildFragmentManager(), "spot_single_channel_dialog");
            }
        }
    }
}
