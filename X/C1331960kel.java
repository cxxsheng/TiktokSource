package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailMoreEffectiveItemDecoration;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailShimmerLoadOptimize;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.PropDetailFirstFramePerformanceMonitor;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerDetailAwemeListProvider;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0kel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331960kel extends DetailAwemeListFragment {

    /* renamed from: O, reason: collision with root package name */
    public List<NewFaceStickerBean> f3217O;
    public String P;
    public String Q;
    public Boolean R = Boolean.FALSE;
    public C281450Ato S = null;
    public boolean T = false;
    public boolean U = false;
    public String V;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final WrapGridLayoutManager CV() {
        final FragmentActivity activity = getActivity();
        final int i = this.c;
        return new WrapGridLayoutManager(activity, i) { // from class: X.0kem
            @Override // com.ss.android.ugc.aweme.views.WrapGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                super.onLayoutChildren(recycler, state);
                C1331960kel c1331960kel = this.c;
                if (c1331960kel.T && !c1331960kel.U) {
                    c1331960kel.U = true;
                    C1338580kpR.LJ().step("prop_page", "list_render");
                    DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.c.M;
                    if (detailAwemeListProvider instanceof StickerDetailAwemeListProvider) {
                        ((StickerDetailAwemeListProvider) detailAwemeListProvider).setCanRecordFirstCoverShow(true);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C281450Ato c281450Ato = this.S;
        if (c281450Ato != null) {
            c281450Ato.getShimmerView().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C0NQ8 BV() {
        if (((Boolean) PropDetailShimmerLoadOptimize.LIZ.getValue()).booleanValue()) {
            return new C0NQ8((int) UIUtils.dip2Px(requireContext(), 2.0f));
        }
        return super.BV();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C1331690keK FV() {
        boolean z;
        C1331690keK c1331690keKFV = super.FV();
        if (((Boolean) PropDetailMoreEffectiveItemDecoration.LIZ.getValue()).booleanValue()) {
            boolean z2 = true;
            if (this.M.getSpanIndex() != null) {
                z = true;
            } else {
                z = false;
            }
            c1331690keKFV.q = z;
            if (this.M.getSpanGroupIndex() == null) {
                z2 = false;
            }
            c1331690keKFV.r = z2;
        }
        return c1331690keKFV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String str;
        super.onPause();
        DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
        if (detailAwemeListProvider instanceof StickerDetailAwemeListProvider) {
            ((StickerDetailAwemeListProvider) detailAwemeListProvider).setIsLeaveDetailPage(true);
            str = ((StickerDetailAwemeListProvider) this.M).creationId;
        } else {
            str = "no_id";
        }
        C1338580kpR.LJ().end(new PropDetailFirstFramePerformanceMonitor(str), "leave_detail", "first_cover_render");
        C281450Ato c281450Ato = this.S;
        if (c281450Ato != null) {
            c281450Ato.getShimmerView().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final DmtStatusView.Builder EV() {
        if (((Boolean) PropDetailShimmerLoadOptimize.LIZ.getValue()).booleanValue()) {
            Context context = requireContext();
            Intrinsics.checkNotNullParameter(context, "context");
            C281450Ato c281450Ato = new C281450Ato(context, null, 14);
            this.S = c281450Ato;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c281450Ato, new ViewGroup.LayoutParams(-1, -1));
            this.S.getShimmerView().setShimmerColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0603ad));
            this.S.getShimmerView().LIZIZ();
            this.S.getSkeletonView().setSkeletonColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06001d));
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.LJIIIZ(this.S);
            return builder;
        }
        return super.EV();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
        LJFF((AbstractC1331410kds) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        EventBus.getDefault().register(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.w = new C1331740keP(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    /* renamed from: KV */
    public final void LJFF(AbstractC1331410kds abstractC1331410kds) throws JSONException {
        super.LJFF(abstractC1331410kds);
        C1339010kq8.LJ("prop_page", this.Q, (Aweme) abstractC1331410kds.a, this.R, null);
    }

    @Subscribe
    public void onEvent(C1332060kev c1332060kev) {
        List<NewFaceStickerBean> list = this.f3217O;
        if (list != null && !list.isEmpty()) {
            for (NewFaceStickerBean newFaceStickerBean : this.f3217O) {
                if (Objects.equals(c1332060kev.LIZ.id, newFaceStickerBean.id)) {
                    newFaceStickerBean.isFavorite = c1332060kev.LIZ.isFavorite;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtStatusView dmtStatusView;
        super.onViewCreated(view, bundle);
        if (((Boolean) PropDetailShimmerLoadOptimize.LIZ.getValue()).booleanValue() && (dmtStatusView = this.p) != null) {
            ViewGroup.LayoutParams layoutParams = dmtStatusView.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams);
            }
            this.p.showLoading();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0184  */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.router.SmartRoute wV(X.C1331750keQ r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1331960kel.wV(X.0keQ, com.ss.android.ugc.aweme.feed.model.Aweme):com.bytedance.router.SmartRoute");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        if (!NetworkUtils.isNetworkAvailable(requireContext()) && this.R.booleanValue()) {
            DmtToast.makeNeutralToast(requireContext(), R.string.__res_0x7f116154).show();
        } else {
            super.onClick(view, aweme, str);
        }
    }
}
