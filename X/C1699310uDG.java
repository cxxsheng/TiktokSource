package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS70S0100000_33;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.search.AutoMixAuthorInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699310uDG {
    public final Activity LIZ;
    public final View LIZIZ;
    public String LIZJ;
    public final CompilationListFragment LIZLLL;
    public final InterfaceC1699710uDu LJ;
    public final InterfaceC1364630lVS LJFF;
    public final Lazy LJI;
    public final ViewGroup LJII;
    public final AppBarLayout LJIIIIZZ;
    public final CoordinatorLayout LJIIIZ;
    public final RemoteImageView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final DmtTextView LJIIL;
    public final View LJIILIIL;
    public final ImageView LJIILJJIL;
    public final ImageView LJIILL;
    public final DmtTextView LJIILLIIL;
    public final DmtTextView LJIIZILJ;
    public final View LJIJ;
    public final DmtTextView LJIJI;
    public final LinearLayout LJIJJ;
    public final ImageView LJIJJLI;
    public final DuxTextView LJIL;
    public final DmtTextView LJJ;
    public final ImageView LJJI;
    public final DmtTextView LJJIFFI;
    public final LinearLayout LJJII;
    public final DuxTextView LJJIII;
    public final DuxTextView LJJIIJ;
    public final ViewGroup LJJIIJZLJL;
    public final LinearLayout LJJIIZ;
    public final DuxTextView LJJIIZI;
    public final RemoteImageView LJJIJ;
    public final DuxTextView LJJIJIIJI;
    public final DuxTextView LJJIJIIJIL;
    public final DuxTextView LJJIJIL;
    public final View LJJIJL;
    public final View LJJIJLIJ;
    public final View LJJIL;
    public final View LJJIZ;
    public final View LJJJ;
    public final View LJJJI;
    public final View LJJJIL;
    public C1699090uCu LJJJJ;
    public C1699090uCu LJJJJI;
    public final DuxTextView LJJJJIZL;
    public int LJJJJJ;
    public Boolean LJJJJJL;
    public final ACListenerS70S0100000_33 LJJJJL;
    public final ACListenerS40S0100000_2 LJJJJLI;
    public final C1699340uDJ LJJJJLL;
    public View.OnClickListener LJJJJZ;
    public View.OnClickListener LJJJJZI;
    public final Lazy LJJJLIIL;

    public final C1699660uDp LIZJ() {
        return this.LJ.lE();
    }

    public final int LIZIZ() {
        return ((Number) this.LJJJLIIL.getValue()).intValue();
    }

    public final void LJI(boolean z) {
        if (z) {
            this.LJII.setVisibility(0);
        } else {
            this.LJII.setVisibility(4);
        }
    }

    public final void LIZ(boolean z) {
        AppBarLayout.LayoutParams layoutParams;
        AppBarLayout.LayoutParams layoutParams2;
        if (this.LJJJJJ != 0) {
            this.LJJJJJL = Boolean.valueOf(z);
            return;
        }
        this.LJJJJJL = null;
        if (z) {
            ViewGroup.LayoutParams layoutParams3 = this.LJII.getLayoutParams();
            if ((layoutParams3 instanceof AppBarLayout.LayoutParams) && (layoutParams2 = (AppBarLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.setScrollFlags(1);
            }
        } else {
            ViewGroup.LayoutParams layoutParams4 = this.LJII.getLayoutParams();
            if ((layoutParams4 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.setScrollFlags(0);
            }
        }
        this.LJII.requestLayout();
    }

    public final String LIZLLL(MixStruct mixStruct) {
        String title;
        if (C1699130uCy.LJIIL(mixStruct)) {
            String playListInfo = mixStruct.getPlayListInfo();
            if (playListInfo != null && playListInfo.length() > 0) {
                return playListInfo;
            }
            return "由抖音为你智能生成";
        }
        AutoMixAuthorInfo autoMixAuthorInfo = mixStruct.autoMixAuthorInfo;
        if (autoMixAuthorInfo != null && (title = autoMixAuthorInfo.getTitle()) != null && title.length() > 0) {
            return title;
        }
        String string = this.LIZ.getString(R.string.__res_0x7f115d32);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LJ(MixStruct mixStruct) {
        this.LJIIL.setText(LIZLLL(mixStruct));
        C094Z.LIZLLL(this.LJIIL, 13.0f, 1.15f, 1.3f);
        this.LJIILJJIL.setImageResource(R.drawable.__res_0x7f0848af);
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 14.0f);
        UIUtils.updateLayout(this.LJIILJJIL, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILJJIL, this.LJJJJLI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIL, this.LJJJJLI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILIIL, this.LJJJJLI);
    }

    public final void LJFF(boolean z) {
        ViewOffsetBehavior viewOffsetBehavior;
        CompilationListFragment compilationListFragment;
        RecyclerView recyclerViewJV;
        C1699660uDp c1699660uDpLIZJ;
        CompilationFlow compilationFlowLIZ;
        BaseDataFlowViewModel<T, K>.a aVar;
        CoordinatorLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = this.LJIIIIZZ.getLayoutParams();
        CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        if ((behavior instanceof AppBarLayout.Behavior) && (viewOffsetBehavior = (ViewOffsetBehavior) behavior) != null) {
            int height = 0;
            if (!z && (compilationListFragment = this.LIZLLL) != null && (recyclerViewJV = compilationListFragment.JV()) != null) {
                height = (recyclerViewJV.isLaidOut() && recyclerViewJV.getHeight() > 0 && ((c1699660uDpLIZJ = LIZJ()) == null || (compilationFlowLIZ = c1699660uDpLIZJ.LIZ()) == null || (aVar = compilationFlowLIZ.f10126t) == null || !BaseDataFlowViewModel.this.r)) ? (this.LJIIIZ.getHeight() - recyclerViewJV.getHeight()) - this.LJIIIIZZ.getHeight() : -this.LJII.getHeight();
            }
            viewOffsetBehavior.setTopAndBottomOffset(height);
            this.LJJJJLL.onOffsetChanged(this.LJIIIIZZ, height);
        }
    }

    @Subscribe
    public final void updateCollectNum(C09C8 event) {
        String str;
        Long l;
        long jLongValue;
        MixStruct mixStructZk1;
        MixStatisStruct mixStatisStruct;
        MixStruct mixStructZk12;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        C1699210uD6 c1699210uD6H2 = this.LJ.H2();
        if (c1699210uD6H2 != null && (mixStructZk12 = c1699210uD6H2.Zk1()) != null) {
            str = mixStructZk12.mixId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str) && (l = event.LIZJ) != null) {
            l.longValue();
            Long l2 = event.LIZJ;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            String strLIZIZ = C1HGI.LIZIZ(jLongValue);
            C1699210uD6 c1699210uD6H22 = this.LJ.H2();
            if (c1699210uD6H22 != null && (mixStructZk1 = c1699210uD6H22.Zk1()) != null && (mixStatisStruct = mixStructZk1.statis) != null) {
                mixStatisStruct.collectNum = jLongValue;
            }
            DuxTextView duxTextView = this.LJJIII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" | ");
            sb.append(strLIZIZ);
            sb.append(" 收藏");
            duxTextView.setText(StringBuilderCache.release(sb));
        }
    }

    public C1699310uDG(FragmentActivity activity, View pageRoot, String eventType, CompilationListFragment compilationListFragment, InterfaceC1699710uDu flowProvider, InterfaceC1364630lVS detailContext) {
        CompilationFlow compilationFlowLIZ;
        C1699630uDm c1699630uDmFl1;
        MutableLiveData<MixStruct> mutableLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageRoot, "pageRoot");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(detailContext, "detailContext");
        this.LIZ = activity;
        this.LIZIZ = pageRoot;
        this.LIZJ = eventType;
        this.LIZLLL = compilationListFragment;
        this.LJ = flowProvider;
        this.LJFF = detailContext;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 564));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.header_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.rc__res_0x7f0a7322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AppBarLayout appBarLayout = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIIZZ = appBarLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.et3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIZ = (CoordinatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIJJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a_i_res_0x7f0a0cca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a___res_0x7f0a0cbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fet);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIILJJIL = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_u_res_0x7f0a130d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3xv_res_0x7f0ac21f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILLIIL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIIZILJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fvx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJIJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.LJIJJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._5bi_res_0x7f0acb38);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.LJIJJLI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_s_res_0x7f0a130b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1_j_res_0x7f0ab77e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.LJJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.myf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.LJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tjn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.LJJIFFI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d6q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.LJJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d6r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.LJJIII = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.LJJIIJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.LJJIIJZLJL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.et__res_0x7f0a2395);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        this.LJJIIZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.et__res_0x7f0a2396);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.LJJIIZI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.et_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.LJJIJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eua);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.LJJIJIIJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.LJJIJIIJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.rfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.LJJIJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rd__res_0x7f0a7349);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.LJJIJL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.rd__res_0x7f0a734a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.LJJIJLIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.b___res_0x7f0a12f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.LJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rd9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.LJJIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.LJJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.rc__res_0x7f0a7321);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
        this.LJJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageRoot, R.id.rc__res_0x7f0a7321);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
        this.LJJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.euw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37, "findViewById(...)");
        this.LJJJJIZL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37;
        this.LJJJJL = new ACListenerS70S0100000_33(this, 10);
        this.LJJJJLI = new ACListenerS40S0100000_2(this, 3173);
        C1699340uDJ c1699340uDJ = new C1699340uDJ(this);
        this.LJJJJLL = c1699340uDJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(imageView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uDN
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LJIIL.setMaxWidth((int) ((UIUtils.getScreenWidth(this.a.LIZ) - UIUtils.dip2Px(this.a.LIZ, 184.0f)) - this.a.LJIILJJIL.getWidth()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LJIILJJIL.getViewTreeObserver(), this);
            }
        });
        C1699660uDp c1699660uDpLIZJ = LIZJ();
        if (c1699660uDpLIZJ != null && (compilationFlowLIZ = c1699660uDpLIZJ.LIZ()) != null && (c1699630uDmFl1 = compilationFlowLIZ.Fl1()) != null && (mutableLiveData = c1699630uDmFl1.LIZIZ) != null) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe(activity, new C1312404y7(new ALambdaS917S0100000_33(this, 408)));
        }
        appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) c1699340uDJ);
        this.LJJJLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(LivePhotoEditExperiments.DEFAULT));
    }
}
