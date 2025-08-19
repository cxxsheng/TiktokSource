package X;

import Y.ACListenerS61S0100000_24;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.a;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.s;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.flowfeed.view.c;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;

/* renamed from: X.0dvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073560dvz extends c<C0YVP, FollowFeed> {
    public static final int s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f2907t;
    public static final int u;
    public RelativeLayout j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView.Builder f2908m;
    public C1073210dvQ n;
    public final boolean o;
    public boolean p;
    public boolean q;
    public InterfaceC1073580dw1 r;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0YVP] */
    public final C0YVP LJIILIIL() {
        final NestedScrollingRecyclerView nestedScrollingRecyclerView = this.b;
        final boolean z = this.o;
        return new C0YVO<FollowFeed>(nestedScrollingRecyclerView, z) { // from class: X.0YVP
            @Override // X.C0YVO, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                super.onViewAttachedToWindow(viewHolder);
                C14F6.LIZJ(1, this.f2603O).LJIILLIIL();
            }

            @Override // X.AbstractC1334170kiK
            public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
                if (this.f2603O) {
                    dmtStatusView.setPadding(0, 0, 0, dmtStatusView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070975));
                }
            }

            @Override // X.AbstractC1334170kiK
            public final int LLLLIL(View view) {
                if (view == null) {
                    return 0;
                }
                Resources resources = view.getResources();
                if (this.f2603O) {
                    return resources.getDimensionPixelSize(R.dimen.default_list_loadmore_height) + resources.getDimensionPixelSize(R.dimen.__res_0x7f070975);
                }
                return resources.getDimensionPixelSize(R.dimen.default_list_loadmore_height);
            }

            {
                IHittingArea vVar;
                super(nestedScrollingRecyclerView);
                this.f2603O = z;
                this.M = "trends";
                a0 a0Var = this.B;
                if (s.LIZ) {
                    vVar = new a(nestedScrollingRecyclerView, this.B);
                } else {
                    vVar = new v(nestedScrollingRecyclerView, a0Var);
                }
                a0Var.LJII = vVar;
            }

            @Override // X.C0YVO, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                RecyclerView.ViewHolder viewHolderOnCreateBasicViewHolder = super.onCreateBasicViewHolder(viewGroup, i);
                if (viewHolderOnCreateBasicViewHolder instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
                    ((AbstractViewOnAttachStateChangeListenerC872800Y5r) viewHolderOnCreateBasicViewHolder).A.LIZ |= 2;
                }
                if (viewHolderOnCreateBasicViewHolder instanceof C868340XvB) {
                    ((C868340XvB) viewHolderOnCreateBasicViewHolder).X4 = this;
                }
                return viewHolderOnCreateBasicViewHolder;
            }
        };
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        s = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 16.0f);
        f2907t = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 16.0f);
        u = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 0.5f);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.view.c
    public final void LJII() {
        if (this.n == null) {
            return;
        }
        C14F6.LIZJ(1, this.o).LJIIZILJ();
        this.n.sendRequest(1, this.k, this.l);
    }

    public final void LJIILLIIL() {
        int i;
        if (this.f2908m == null) {
            this.f2908m = DmtStatusView.Builder.createDefaultBuilder(getContext());
            DmtTextView dmtTextViewLJIILJJIL = LJIILJJIL(R.string.__res_0x7f115413);
            if (this.o) {
                i = R.string.__res_0x7f112b51;
            } else {
                i = R.string.__res_0x7f112b3b;
            }
            DmtTextView dmtTextViewLJIILJJIL2 = LJIILJJIL(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJIILJJIL, new ACListenerS61S0100000_24(this, 129));
            DmtStatusView.Builder builder = this.f2908m;
            builder.setEmptyView(dmtTextViewLJIILJJIL2);
            builder.setErrorView(dmtTextViewLJIILJJIL);
        }
        this.c.setBuilder(this.f2908m);
    }

    public final void LJIJ() {
        int i;
        DmtStatusView dmtStatusView;
        boolean z = this.q;
        if ((z || this.p) && !this.o) {
            if (z) {
                i = R.string.__res_0x7f110e26;
            } else {
                i = 0;
            }
            if (this.p) {
                i = R.string.__res_0x7f110e17;
            } else if (i == 0) {
                return;
            }
            if (this.f2908m != null && (dmtStatusView = this.c) != null) {
                dmtStatusView.reset();
                this.f2908m.setEmptyView(LJIILJJIL(i));
                this.c.setBuilder(this.f2908m);
            }
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1073210dvQ c1073210dvQ;
        if (isViewValid() && !((AbstractC1023460cdB) this.n.mModel).isDataEmpty() && (c1073210dvQ = this.n) != null) {
            c1073210dvQ.sendRequest(4, this.k, this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.view.c
    public final void LJ(String str) {
        EventBusWrapper.post(new C21629419e5(31));
        if (this.c.getVisibility() == 0) {
            this.c.setVisibility(8);
        }
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.view.c
    public final void LIZJ(String str) {
        int iLLLZI = this.d.LLLZI(str);
        if (iLLLZI >= 0) {
            EventBusWrapper.post(new C21629419e5(32));
            this.d.LLZILL(iLLLZI);
            if (this.d.mItems.isEmpty() && isViewValid()) {
                LJIJ();
                this.j.setVisibility(4);
                this.c.setVisibility(0);
                this.c.showEmpty();
            }
        }
    }

    public final DmtTextView LJIILJJIL(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        AbsFragment absFragment = this.g;
        if (absFragment != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(absFragment.getResources(), R.color.TextSecondary));
            dmtTextView.setText(i);
        }
        return dmtTextView;
    }

    public final void LJIIZILJ(View view) {
        this.a = (InterfaceC1017880cUB) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.b = (NestedScrollingRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        this.c = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jc4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jeu);
        this.j = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uoz);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.view.c
    public final void LJIIJ(int i) {
        if (!isViewValid()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                T t2 = this.d;
                if (t2 != 0) {
                    t2.LLLLLLLLLL();
                }
                C14F5.LIZLLL(1, this.o);
                return;
            }
            T t3 = this.d;
            if (t3 != 0) {
                t3.showLoadMoreLoading();
            }
            C14F5.LJFF(1, 4, this.o);
            return;
        }
        T t4 = this.d;
        if (t4 != 0) {
            t4.LLLLLLLZIL(this.b, true);
        }
        if (this.n != null) {
            C14F5.LIZIZ(1, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), this.n.j), this.o);
        }
    }

    public final boolean LJIILL(List<FollowFeed> list) {
        List<T> list2 = this.d.mItems;
        if (CollectionUtils.isEmpty(list2) || CollectionUtils.isEmpty(list) || list2.size() != list.size()) {
            return true;
        }
        for (int i = 0; i < list2.size(); i++) {
            Aweme aweme = list.get(i).getAweme();
            Aweme aweme2 = ((BaseFlowFeed) list2.get(i)).getAweme();
            if (aweme == null || aweme2 == null || !TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.view.c
    public final void LJIIJJI(int i) {
        if (!isViewValid()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    super.LJIIJJI(i);
                    return;
                }
                T t2 = this.d;
                if (t2 != 0) {
                    t2.setData(null);
                }
                DmtStatusView dmtStatusView = this.c;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(0);
                    LJIJ();
                    this.c.showEmpty();
                }
                T t3 = this.d;
                if (t3 != 0) {
                    t3.LLLLLLLLLL();
                }
                C14F5.LIZLLL(1, this.o);
                C14F6.LIZIZ(1, this.o);
                InterfaceC1073580dw1 interfaceC1073580dw1 = this.r;
                if (interfaceC1073580dw1 == null) {
                    return;
                }
                interfaceC1073580dw1.LIZ();
                return;
            }
            T t4 = this.d;
            if (t4 != 0 && t4.getItemCount() == 0 && this.c != null) {
                this.j.setVisibility(8);
                this.c.setVisibility(0);
                this.c.showLoading();
            }
            C14F5.LJFF(1, 1, this.o);
            return;
        }
        DmtStatusView dmtStatusView2 = this.c;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(0);
            this.b.setVisibility(4);
            this.c.showError();
        }
        T t5 = this.d;
        if (t5 != 0) {
            t5.LLLLLLLLLL();
        }
        if (this.n != null) {
            C14F5.LIZIZ(1, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), this.n.j), this.o);
        }
        C14F6.LIZIZ(1, this.o);
    }

    public C1073560dvz(String str, String str2, boolean z) {
        this.k = str;
        this.l = str2;
        this.o = z;
    }
}
