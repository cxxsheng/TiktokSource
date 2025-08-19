package X;

import Y.AObserverS262S0100000_32;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.1EMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2284191EMc extends C04YA implements InterfaceC2284561ENn {
    public static final /* synthetic */ int g = 0;
    public C1EN1 c;
    public C1EMU d;
    public RecyclerView e;
    public C1ENR f;

    public abstract List<Integer> AV();

    public abstract DoubleBallSwipeRefreshLayout BV();

    public abstract String CV();

    public long EH() {
        return 0L;
    }

    public void EV() {
    }

    public boolean FV() {
        return false;
    }

    @Override // X.InterfaceC2284561ENn
    public final int Hr() {
        return 4;
    }

    @Override // X.InterfaceC2284561ENn
    public final int Qm() {
        return 10;
    }

    public abstract int getLayoutRes();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/drawerfeed/BaseDrawerFeedFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDrawerFeedFragment";
    }

    public String k2() {
        return "";
    }

    public abstract C1EMU uV();

    public String un() {
        return "";
    }

    public C2284261EMj wV(C2284261EMj c2284261EMj) {
        return c2284261EMj;
    }

    public abstract C1ENQ xV();

    public abstract RecyclerView.ItemDecoration zV();

    public RecyclerView.LayoutManager getLayoutManager() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.setGapStrategy(0);
        return staggeredGridLayoutManager;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1EN1 c1en1 = this.c;
        if (c1en1 != null) {
            c1en1.il1(false);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (xV() != null) {
            C1ENQ c1enqXV = xV();
            c1enqXV.B.onNext(RxUtil.LIZLLL);
            QmiHandler.removeCallbacksAndMessages2(c1enqXV.f4794t, null);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (xV() != null) {
            C1ENQ c1enqXV = xV();
            c1enqXV.A.onNext(RxUtil.LIZLLL);
            c1enqXV.E = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (xV() != null) {
            C1ENQ.LLLLZ(xV().w);
        }
    }

    public C1EN1 vV() {
        C1EMU c1emu = this.d;
        c1emu.d = this;
        return (C1EN1) ViewModelProviders.of(this, c1emu).get(C1EN1.class);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = uV();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1EN1 c1en1 = this.c;
        if (c1en1 != null) {
            c1en1.il1(z);
        }
        if (xV() != null) {
            xV().LLLLZI(z);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.c = vV();
        C2284261EMj c2284261EMj = new C2284261EMj();
        c2284261EMj.LJI = this;
        c2284261EMj.LIZJ = this.c;
        c2284261EMj.LIZIZ = this.e;
        c2284261EMj.LJIIIIZZ = new C1ENZ() { // from class: X.1ENA
            @Override // X.C1ENZ
            public final void LIZ(FeedItem feedItem) {
                this.LIZ.getClass();
            }
        };
        c2284261EMj.LIZ = xV();
        c2284261EMj.LIZLLL = getLayoutManager();
        c2284261EMj.LJFF = zV();
        c2284261EMj.LJII = false;
        c2284261EMj.LJ = 2;
        c2284261EMj.LJIIJ = CV();
        wV(c2284261EMj);
        this.f = c2284261EMj.LIZ();
        if (!FV()) {
            this.f.LIZIZ();
            this.c.il1(getUserVisibleHint());
        }
        this.e.addOnScrollListener(new C0MF8(2));
        this.e.addOnScrollListener(new C17NB());
        this.c.x.observe(this, new AObserverS262S0100000_32(this, 0));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getLayoutRes(), viewGroup, false);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.list);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
