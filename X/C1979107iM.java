package X;

import Y.ARunnableS77S0300000_4;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.common.widget.SurfaceViewAnchorContainer;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C1979107iM {
    public static final /* synthetic */ int LJIL = 0;
    public final BaseListFragmentPanel LIZ;
    public final C1964007fv LIZIZ;
    public InterfaceC1690430tyw LIZJ;
    public LoadMoreFrameLayout LIZLLL;
    public VerticalViewPager LJ;
    public SurfaceViewAnchorContainer LJFF;
    public View LJI;
    public BottomSpace LJII;
    public FeedSwipeRefreshLayout LJIIIIZZ;
    public DiggLayout LJIIIZ;
    public final TransmitHandler LJIIJ;
    public ARunnableS77S0300000_4 LJIIJJI;
    public Aweme LJIIL;
    public IFeedPanelPlayerService LJIILIIL;
    public C1977007i1 LJIILJJIL;
    public IFeedViewHolder LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public ViewGroup LJIJ;
    public ViewGroup LJIJI;
    public AbstractFeedAdapter LJIJJ;
    public int LJIJJLI;

    public void LIZ() {
    }

    public ManualResolution LJ() {
        return null;
    }

    public IPlayerManager LJII() {
        return null;
    }

    public ManualResolution[] LJIIIIZZ() {
        return null;
    }

    public void LJIIJ(Aweme aweme, boolean z, boolean z2) {
    }

    public void LJIIJJI(C21629419e5 c21629419e5) {
    }

    public void LJIIL() {
    }

    public boolean LJIILIIL() {
        return false;
    }

    public boolean LJIILJJIL(IFeedViewHolder iFeedViewHolder) {
        return false;
    }

    public void LJIILL() {
    }

    public void LJIILLIIL() {
    }

    public void LJIIZILJ() {
    }

    public void LJIJ(String str, boolean z) {
    }

    public void LJIJI(String str, long j, long j2) {
    }

    public void LJIJJ() {
    }

    public void LJIJJLI() {
    }

    public void LJIL() {
    }

    public void LJJ() {
    }

    public void LJJI() {
    }

    public void LJJIFFI(C1655110t3y c1655110t3y) {
    }

    public void LJJII(View view) {
    }

    public void LJJIII() {
    }

    public void LJJIIJ(boolean z) {
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZI(String str) {
    }

    public void LJJIJ() {
    }

    public void LJJIJIIJI(Aweme aweme, boolean z) {
    }

    public void LJJIJIIJIL(ManualResolution manualResolution) {
    }

    public void LJJIJIL() {
    }

    public void LJJIJL() {
    }

    public void LJJIJLIJ(String str) {
    }

    public void LJJIL() {
    }

    public String LJJIZ(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        return "";
    }

    public final Context LIZJ() {
        return this.LIZ.getContext();
    }

    public final IFeedViewHolder LIZLLL() {
        return this.LIZ.getCurViewHolder();
    }

    public final String LJFF() {
        return this.LIZ.getEventType();
    }

    public final boolean LJIIIZ() {
        return this.LIZ.getUserVisibleHint();
    }

    public final Fragment LJI() {
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel == null) {
            return null;
        }
        return baseListFragmentPanel.getFragment();
    }

    public final Activity LIZIZ() {
        Activity activity = this.LIZ.getActivity();
        if (activity == null) {
            return this.LIZ.getFragment().getActivity();
        }
        return activity;
    }

    public C1979107iM(BaseListFragmentPanel baseListFragmentPanel) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsBasePanelProxy_<init>_mHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIJJLI = 0;
        this.LIZ = baseListFragmentPanel;
        this.LIZIZ = baseListFragmentPanel.mControllerHolder;
    }

    public static void LJJIIZ(List list) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C20055213Sh.LJIIIZ(((Aweme) it.next()).getVideo()));
        }
        C20059413Tx.LIZLLL.execute(new Runnable() { // from class: X.13Pe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ((SimVideo) it2.next());
                    if (simVideoUrlModelLJIIIZ != null) {
                        C13OA c13oa = new C13OA();
                        c13oa.LIZ = simVideoUrlModelLJIIIZ;
                        c13oa.LIZIZ = false;
                        c13oa.LJIIIIZZ = false;
                        c13oa.LIZJ = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
                        c13oa.LJII = 2;
                        if (SimPlayerConfigCenter.instance().playerConfig().createVideoUrlProcessor().LJI(c13oa) != null) {
                            throw null;
                        }
                    }
                }
            }
        });
    }
}
