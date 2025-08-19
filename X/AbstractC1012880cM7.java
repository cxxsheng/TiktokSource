package X;

import Y.ACListenerS60S0100000_23;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui.BaseCellFeedFragment_ViewBinding;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONException;

/* renamed from: X.0cM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1012880cM7 extends C1B2O implements InterfaceC1477705jg, InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC1017820cU5 {
    public static final /* synthetic */ int r = 0;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f2799m;
    public DoubleBallSwipeRefreshLayout n;
    public C1004220c89 o;
    public AbstractC1017750cTy p;
    public boolean q;

    public abstract int BV();

    public abstract AbstractC1017750cTy EV();

    public abstract String FV();

    public abstract void GV();

    public abstract String HV();

    public abstract int IV();

    public void JV() {
    }

    public void KV() {
    }

    public void LJJIIZ() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notmaintenance/staggered/feed/ui/BaseCellFeedFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseCellFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    public C1004220c89 CV() {
        return new C1004220c89("nearby_dual");
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1004220c89 c1004220c89 = this.o;
        if (c1004220c89 != null) {
            c1004220c89.unBindView();
        }
        this.p.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        sparseArrayRegisterComponents.append(C1012910cMA.LIZIZ, this.p);
        return sparseArrayRegisterComponents;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        T t2 = this.o.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        AbstractC1017700cTt abstractC1017700cTt;
        List<T> list;
        if (EV() != null && ((abstractC1017700cTt = EV().f) == null || (list = abstractC1017700cTt.mItems) == 0 || list.size() <= 1)) {
            MV(true);
            return;
        }
        C1004280c8F c1004280c8F = new C1004280c8F();
        c1004280c8F.LIZ = 4;
        c1004280c8F.LIZIZ = this.e;
        c1004280c8F.LIZJ = 2;
        c1004280c8F.LIZLLL = BV();
        Lazy lazy = NearbyUtils.LIZ;
        c1004280c8F.LJ = 0;
        c1004280c8F.LJFF = 0;
        c1004280c8F.LJI = 1;
        this.o.sendRequest(4, c1004280c8F);
    }

    public void initView() {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS60S0100000_23(this, 12));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.title(R.string.__res_0x7f116952);
        builder2.desc(R.string.__res_0x7f1169b3);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS60S0100000_23(this, 13));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        if (IV() == 11) {
            DmtStatusView dmtStatusView = this.f2799m;
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        } else {
            DmtStatusView dmtStatusView2 = this.f2799m;
            DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder2.LIZ(R.string.__res_0x7f112b4e);
            builderCreateDefaultBuilder2.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
        }
        this.f2799m.setUseScreenHeight(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        this.n.LJI(false, (int) UIUtils.dip2Px(getActivity(), 49.0f), (int) UIUtils.dip2Px(getActivity(), 113.0f));
        this.n.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0cM9
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AbstractC1012880cM7 abstractC1012880cM7 = this.a;
                abstractC1012880cM7.nf(false);
                abstractC1012880cM7.JV();
            }
        });
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.p.handleHasMore(z);
    }

    @Override // X.C1B2O
    public void handlePageStop(boolean z) {
        super.handlePageStop(z);
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.LLIILZL();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        this.p = EV();
        super.onAttach(activity);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.p = EV();
    }

    @Override // X.C1B2O
    public final void initArguments(Bundle bundle) {
        if (!this.q) {
            super.initArguments(bundle);
            if (bundle != null) {
                bundle.getString("insert_aweme_ids");
                bundle.getInt("insert_type", 0);
                bundle.remove("insert_aweme_ids");
            }
            this.q = true;
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.p = EV();
        }
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.setUserVisibleHint(z);
        }
    }

    @Override // X.C1B2O
    public void handlePageResume(boolean z) {
        List<T> list;
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            this.p.handlePageResume();
            super.xV();
            AbstractC1017700cTt abstractC1017700cTt = this.p.f;
            if (abstractC1017700cTt == null || (list = abstractC1017700cTt.mItems) == 0 || list.size() <= 1) {
                nf(false);
            }
        }
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            this.n.setRefreshing(false);
            KV();
            return false;
        }
        if (this.o.isLoading()) {
            return false;
        }
        this.n.scrollTo(0, 0);
        C1004220c89 c1004220c89 = this.o;
        ((C1008340cEn) c1004220c89.mModel).c = z;
        c1004220c89.a = z;
        MV(false);
        return true;
    }

    public final void MV(boolean z) {
        int i;
        String str;
        int iIntValue;
        int iIntValue2;
        FragmentActivity activity = getActivity();
        if (activity instanceof InterfaceC1006050cB6) {
            i = 7;
        } else {
            i = 1;
        }
        if (activity != null) {
            C999830c14 c999830c14 = C0M4G.LIZ(activity).b.LJI;
            str = c999830c14.LIZIZ;
            c999830c14.LIZIZ = null;
            C999830c14 c999830c142 = C0M4G.LIZ(activity).b.LJI;
            Integer num = c999830c142.LIZJ;
            c999830c142.LIZJ = null;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            C999830c14 c999830c143 = C0M4G.LIZ(activity).b.LJI;
            Integer num2 = c999830c143.LIZ;
            c999830c143.LIZ = null;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            str = "";
            iIntValue = 0;
            iIntValue2 = 0;
        }
        C1004280c8F c1004280c8F = new C1004280c8F();
        c1004280c8F.LIZ = 1;
        c1004280c8F.LIZIZ = this.e;
        c1004280c8F.LIZJ = 1;
        c1004280c8F.LIZLLL = BV();
        Lazy lazy = NearbyUtils.LIZ;
        c1004280c8F.LJ = 0;
        c1004280c8F.LJFF = iIntValue;
        c1004280c8F.LJI = i;
        if (getArguments() != null) {
            c1004280c8F.LJIIIZ = getArguments().getString("to_secondary_video_id");
        }
        if (!TextUtils.isEmpty(str) && iIntValue2 > 0) {
            c1004280c8F.LJII = str;
            c1004280c8F.LJIIIIZZ = iIntValue2;
        }
        this.o.sendRequest(1, c1004280c8F);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.mUnBinder = new BaseCellFeedFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        initView();
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        abstractC1017750cTy.q = this.e;
        abstractC1017750cTy.onViewCreated(view, bundle);
        this.p.LLFZ(new C0YVS());
        AbstractC1017700cTt abstractC1017700cTt = this.p.f;
        if (abstractC1017700cTt != null) {
            abstractC1017700cTt.LLLLLL(this);
        }
        this.p.f2805m = this;
        C1004220c89 c1004220c89CV = CV();
        this.o = c1004220c89CV;
        c1004220c89CV.LJJ(this.p);
        this.o.LJJJJL(this.p);
        this.o.bindModel(new C1008340cEn(20));
        GV();
        C19353610gt.LIZJ("homepage_fresh").LJIIZILJ();
        MV(false);
        this.c = -1L;
        AbstractC1017750cTy abstractC1017750cTy2 = this.p;
        String strHV = HV();
        RecyclerView recyclerView = abstractC1017750cTy2.e;
        if (recyclerView != null && (recyclerView instanceof FpsRecyclerView)) {
            ((FpsRecyclerView) recyclerView).setLabel(strHV);
        }
        FpsMonitorFactory.LIZ(strHV).startRecyclerView(abstractC1017750cTy2.e);
        AbstractC1017700cTt abstractC1017700cTt2 = abstractC1017750cTy2.f;
        if (abstractC1017700cTt2 != null) {
            abstractC1017700cTt2.j = strHV;
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.nearby_fragment_timeline, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onClick(View view, Aweme aweme, String str) throws JSONException {
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            C562600LvD.LIZ = (AbstractC1023460cdB) this.o.getModel();
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            FragmentActivity activity = getActivity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detail/");
            sb.append(aweme.getAid());
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("refer", str);
            c1b0h.LIZIZ("video_from", FV());
            c1b0h.LIZ(aweme.getEnterpriseType(), "profile_enterprise_type");
            c1b0h.LIZ(IV(), "page_type");
            c2249061Cth.LJIIIIZZ(activity, view, c1b0h.LIZJ());
            VideoPreLoadHelper.LIZ(aweme);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_enter");
            GV();
            mobClickObtain.setLabelName("homepage_fresh");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(RequestIdService.LJ().LIZ(IV(), aweme));
            MobClickHelper.onEvent(mobClickObtain);
        }
    }
}
