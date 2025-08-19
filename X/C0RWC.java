package X;

import Y.AObserverS246S0100000_16;
import Y.AObserverS387S0200000_16;
import Y.ASListenerS9S0100000_16;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;

/* renamed from: X.0RWC, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RWC implements InterfaceC1828690xZw {
    public final RecyclerView LIZ;
    public final C0RWD LIZIZ;
    public final FragmentActivity LIZJ;
    public final C0RWG LIZLLL;
    public final LinearLayoutManager LJ;
    public List<Effect> LJFF;
    public final C1827240xXb LJI;
    public final RelativeLayout LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1828690xZw
    public final void LIZJ() {
        throw null;
    }

    @Override // X.InterfaceC1828690xZw
    public final void LJIILLIIL() {
        throw null;
    }

    @Override // X.InterfaceC1828690xZw
    public final void hideStickerView() {
        throw null;
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            this.LIZ.setVisibility(0);
            return;
        }
        if (this.LJI.LJJIL && this.LJII != null && this.LIZ.getVisibility() == 0) {
            this.LJII.setBackground(null);
        }
        this.LIZ.setVisibility(8);
    }

    public C0RWC(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, View view, InterfaceC700130RRo interfaceC700130RRo, InterfaceC708930Rke interfaceC708930Rke, C0RWE c0rwe, C1827240xXb c1827240xXb) {
        C0RWF c0rwf = new C0RWG() { // from class: X.0RWF
            @Override // X.C0RWG
            public final void LIZ() {
            }
        };
        this.LJIIIZ = true;
        this.LIZJ = fragmentActivity;
        RecyclerView recyclerView = (RecyclerView) ((ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zab)).LIZ();
        this.LIZ = recyclerView;
        this.LIZLLL = c0rwf;
        C0RWD c0rwd = new C0RWD(interfaceC700130RRo, interfaceC708930Rke, c0rwe, c1827240xXb);
        this.LIZIZ = c0rwd;
        this.LJI = c1827240xXb;
        if (c1827240xXb.LJJIL && !c1827240xXb.LJJJJI) {
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1k);
            this.LJII = relativeLayout;
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            layoutParams.height = (int) UIUtils.dip2Px(200.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
        }
        recyclerView.addOnScrollListener(new ASListenerS9S0100000_16(this, 10));
        interfaceC700130RRo.stickerChanges().LJIIJ().observe(lifecycleOwner, new AObserverS246S0100000_16(this, 12));
        if (c0rwe.fK() != null) {
            c0rwe.fK().observe(lifecycleOwner, new AObserverS387S0200000_16(this, c0rwe, 4));
        }
        c0rwe.ax().observe(lifecycleOwner, new AObserverS246S0100000_16(this, 13));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext(), 0, false);
        this.LJ = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(c0rwd);
        if (c1827240xXb.LJJIL) {
            recyclerView.addItemDecoration(new C2247008kT(c1827240xXb.LJIIJJI, true));
        }
    }
}
