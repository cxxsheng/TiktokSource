package X;

import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10DL, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10DL extends BasePadGridTabFragment {
    public FeedSwipeRefreshLayout H;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
    }

    public abstract void PV();

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d204b;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/game/skylight/fragment/BaseGridTitleFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGridTitleFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void BV() {
        super.BV();
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), 0, recyclerView.getPaddingRight(), 0);
        }
        View view = this.q;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void MV() {
        C1018000cUN c1018000cUN;
        super.MV();
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H;
        if (feedSwipeRefreshLayout != null) {
            c1018000cUN = new C1018000cUN(feedSwipeRefreshLayout);
        } else {
            c1018000cUN = null;
        }
        this.v = c1018000cUN;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10DS
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.nf(false);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void initView() {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        final DuxNormalTitleBar duxNormalTitleBar;
        super.initView();
        View view = getView();
        if (view != null && (duxNormalTitleBar = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suv)) != null) {
            duxNormalTitleBar.setPadding(duxNormalTitleBar.getPaddingLeft(), StatusBarUtils.getStatusBarHeight(duxNormalTitleBar.getContext()), duxNormalTitleBar.getPaddingRight(), duxNormalTitleBar.getPaddingBottom());
            duxNormalTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener(duxNormalTitleBar) { // from class: X.10DN
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view2) {
                    this.a.PV();
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
            PV();
            ImageView endBtn = duxNormalTitleBar.getEndBtn();
            if (endBtn != null) {
                endBtn.setVisibility(8);
            }
            duxNormalTitleBar.setCenterText(this.r);
            duxNormalTitleBar.LIZLLL(true);
        }
        View view2 = getView();
        if (view2 != null) {
            feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s73);
        } else {
            feedSwipeRefreshLayout = null;
        }
        this.H = feedSwipeRefreshLayout;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void CV(boolean z) {
        super.CV(z);
        View view = getView();
        if (view != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), C19244310Ak.LIZ(0, z).LIZ);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), C19244310Ak.LIZ(0, z).LIZJ);
            DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suv);
            if (duxNormalTitleBar != null) {
                duxNormalTitleBar.setDividerLineBackground(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H;
                if (feedSwipeRefreshLayout != null) {
                    feedSwipeRefreshLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                duxNormalTitleBar.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                duxNormalTitleBar.getTitleView().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                DrawableCompat.setTint(duxNormalTitleBar.getStartBtn().getDrawable(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                DrawableCompat.setTint(duxNormalTitleBar.getEndBtn().getDrawable(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            C10BA c10ba = this.E;
            if (c10ba != null) {
                c10ba.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                c10ba.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
        }
    }
}
