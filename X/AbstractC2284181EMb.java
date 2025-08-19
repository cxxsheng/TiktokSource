package X;

import Y.AObserverS262S0100000_32;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1EMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2284181EMb extends C04YA implements InterfaceC2284561ENn {
    public static final /* synthetic */ int h = 0;
    public C1EN1 c;
    public C1EMU d;
    public RecyclerView e;
    public C1ENR f;
    public C1EN0 g;

    public int BV() {
        return 2;
    }

    public void CV() {
    }

    public long EH() {
        return 0L;
    }

    public void EV() {
    }

    public int Hr() {
        return 4;
    }

    @Override // X.InterfaceC2284561ENn
    public final int Qm() {
        return 10;
    }

    public abstract int getLayoutRes();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/fragment/BaseFeedFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFeedFragment";
    }

    public String k2() {
        return "";
    }

    public String un() {
        return "";
    }

    public C2284261EMj wV(C2284261EMj c2284261EMj) {
        return c2284261EMj;
    }

    public abstract C1ENQ xV();

    public abstract RecyclerView.ItemDecoration zV();

    public RecyclerView.LayoutManager getLayoutManager() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(BV(), 1);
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
    public void onPause() {
        super.onPause();
        if (xV() != null) {
            C1ENQ c1enqXV = xV();
            c1enqXV.B.onNext(RxUtil.LIZLLL);
            QmiHandler.removeCallbacksAndMessages2(c1enqXV.f4794t, null);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onResume() {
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

    public final C1EN0 AV() {
        C1EN0 c1en0 = new C1EN0();
        if (getActivity() != null && getActivity().getIntent() != null) {
            Intent intent = getActivity().getIntent();
            String stringExtra = intent.getStringExtra("is_first_req");
            if (!TextUtils.isEmpty(stringExtra)) {
                c1en0.LIZ = ProfileManager.VERSION.equals(stringExtra);
                intent.removeExtra("is_first_req");
            }
            String stringExtra2 = intent.getStringExtra("req_from");
            c1en0.LIZIZ = stringExtra2;
            if (!TextUtils.isEmpty(stringExtra2)) {
                intent.removeExtra("req_from");
            }
            String stringExtra3 = intent.getStringExtra("hometown_city_code");
            if (!TextUtils.isEmpty(stringExtra3)) {
                c1en0.LIZLLL = C918490Zts.LIZLLL(stringExtra3);
                intent.removeExtra("hometown_city_code");
            }
            String stringExtra4 = intent.getStringExtra("live_subtab_id");
            if (!TextUtils.isEmpty(stringExtra4)) {
                c1en0.LIZJ = C918490Zts.LIZLLL(stringExtra4);
                intent.removeExtra("live_subtab_id");
            }
        }
        return c1en0;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.1EMW] */
    public C1EMU uV() {
        C773800UGx.LIZ.getClass();
        C1EO9 c1eo9 = new C1EO9(C773800UGx.LIZ(), (FeedApi) LiveClient.get().getService(FeedApi.class), new C1636750saM(), new C1636780saP(), new C1636750saM(), C773800UGx.LIZIZ(), new C1END(C2284831EOo.LJFF()));
        C2284821EOn c2284821EOnLJFF = C2284831EOo.LJFF();
        Context applicationContext = LiveFeedContext.appContext().getApplicationContext();
        ?? r5 = new C1ENN() { // from class: X.1EMW
            @Override // X.C1ENN
            public final void LIZ() {
            }
        };
        C1EN3 c1en3 = new C1EN3();
        EV();
        return new C1EMU(c1eo9, c2284821EOnLJFF, applicationContext, r5, c1en3, true);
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
        C1EN0 c1en0AV = AV();
        this.g = c1en0AV;
        IFeedRepository iFeedRepository = this.c.s;
        if (iFeedRepository != null && (iFeedRepository instanceof C1EO9)) {
            C1EO9 c1eo9 = (C1EO9) iFeedRepository;
            c1eo9.v = c1en0AV;
            C1EOB c1eob = c1eo9.s;
            if (c1eob != null) {
                c1eob.f4804m = c1en0AV;
            }
        }
        this.g = null;
        C2284261EMj c2284261EMj = new C2284261EMj();
        c2284261EMj.LJI = this;
        c2284261EMj.LIZJ = this.c;
        c2284261EMj.LIZIZ = this.e;
        c2284261EMj.LJIIIIZZ = new C1ENZ() { // from class: X.1EN8
            @Override // X.C1ENZ
            public final void LIZ(FeedItem feedItem) {
                this.LIZ.CV();
            }
        };
        c2284261EMj.LIZ = xV();
        c2284261EMj.LIZLLL = getLayoutManager();
        c2284261EMj.LJFF = zV();
        c2284261EMj.LJII = false;
        c2284261EMj.LJ = BV();
        C1ENR c1enrLIZ = wV(c2284261EMj).LIZ();
        this.f = c1enrLIZ;
        c1enrLIZ.LIZIZ();
        this.c.il1(getUserVisibleHint());
        this.e.addOnScrollListener(new C0MF8(BV()));
        this.e.addOnScrollListener(new C17NB());
        this.c.x.observe(this, new AObserverS262S0100000_32(this, 3));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getLayoutRes(), viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.list);
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setContentDescription(null);
            this.e.setFocusable(false);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
