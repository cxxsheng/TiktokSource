package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.CommentFeedDialogFragment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051940dN7 {
    public final C1035830cx8 LIZ = new C1035830cx8();
    public final CommentFeedFragment LIZIZ = new CommentFeedFragment();
    public InterfaceC1038170d0u LIZJ;
    public InterfaceC1035380cwP LIZLLL;
    public InterfaceC1050720dL9 LJ;
    public InterfaceC1052820dOX LJFF;
    public InterfaceC1052840dOZ LJI;

    public final C1051940dN7 LJ(InterfaceC1038170d0u interfaceC1038170d0u) {
        this.LIZIZ.g = interfaceC1038170d0u;
        this.LIZJ = interfaceC1038170d0u;
        return this;
    }

    public final C1051940dN7 LJFF(InterfaceC1035380cwP interfaceC1035380cwP) {
        this.LIZIZ.h = interfaceC1035380cwP;
        this.LIZLLL = interfaceC1035380cwP;
        return this;
    }

    public final C1051940dN7 LJII(C1050490dKm longClickListener) {
        Intrinsics.checkNotNullParameter(longClickListener, "longClickListener");
        this.LIZIZ.j = longClickListener;
        return this;
    }

    public final C1051940dN7 LJIIIIZZ(C1061600dch longPanelListener) {
        Intrinsics.checkNotNullParameter(longPanelListener, "longPanelListener");
        this.LIZIZ.k = longPanelListener;
        this.LJ = longPanelListener;
        return this;
    }

    public final C1051940dN7 LJIIIZ(C1051760dMp publishObserver) {
        Intrinsics.checkNotNullParameter(publishObserver, "publishObserver");
        this.LIZIZ.l = publishObserver;
        return this;
    }

    public final void LIZ(C1051980dNB c1051980dNB) {
        C1035830cx8 c1035830cx8 = this.LIZ;
        String str = c1051980dNB.LIZLLL;
        c1035830cx8.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1035830cx8.LIZJ = str;
        C1035830cx8 c1035830cx82 = this.LIZ;
        c1035830cx82.LIZLLL = c1051980dNB.LIZIZ;
        c1035830cx82.LJ = c1051980dNB.LIZJ;
        c1035830cx82.LJFF = c1051980dNB.LIZ;
    }

    public final void LIZJ(C1051970dNA params) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        FragmentActivity fragmentActivity = params.LIZ;
        if (!fragmentActivity.isFinishing()) {
            if (Intrinsics.areEqual(this.LIZ.LJII, "VIDEO") && this.LJI == null) {
                return;
            }
            if (params.LJII) {
                CommentFeedDialogFragment commentFeedDialogFragment = new CommentFeedDialogFragment();
                commentFeedDialogFragment.setPageFragment(this.LIZIZ);
                FragmentManager supportFragmentManager = params.LIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                CommentFeedFragment commentFeedFragment = this.LIZIZ;
                commentFeedFragment.getClass();
                commentFeedFragment.C = commentFeedDialogFragment;
                commentFeedDialogFragment.setSceneType(this.LIZ.LIZJ);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                LIZIZ(params, fragmentTransactionBeginTransaction);
                fragmentTransactionBeginTransaction.add(commentFeedDialogFragment, "Comment_feed_dialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            if (Intrinsics.areEqual(params.LIZJ, Boolean.FALSE)) {
                Integer num = params.LIZIZ;
                FragmentManager fragmentManager = params.LIZLLL;
                if (num != null && fragmentActivity.findViewById(num.intValue()) == null && fragmentManager == null) {
                    return;
                }
                Integer num2 = params.LIZIZ;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    FrameLayout frameLayout = new FrameLayout(fragmentActivity);
                    frameLayout.setId(R.id.d_6);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.commentfeed.access.CommentFeedController.getNormalContainer()");
                    ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(android.R.id.content);
                    if (viewGroup != null) {
                        viewGroup.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                    }
                    iIntValue = R.id.d_6;
                }
                FragmentManager supportFragmentManager2 = params.LIZLLL;
                if (supportFragmentManager2 == null) {
                    supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                }
                CommentFeedFragment commentFeedFragment2 = this.LIZIZ;
                commentFeedFragment2.getClass();
                commentFeedFragment2.r = supportFragmentManager2;
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                LIZIZ(params, fragmentTransactionBeginTransaction2);
                fragmentTransactionBeginTransaction2.add(iIntValue, this.LIZIZ, "comment_feed_page");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//comment_feed_detail");
            Intrinsics.checkNotNull(smartRouteBuildRoute);
            C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_param", this.LIZ);
            C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_normal_animate", Boolean.valueOf(params.LJI));
            InterfaceC1038170d0u interfaceC1038170d0u = this.LIZJ;
            if (interfaceC1038170d0u != null) {
                C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_internal", interfaceC1038170d0u);
            }
            InterfaceC1035380cwP interfaceC1035380cwP = this.LIZLLL;
            if (interfaceC1035380cwP != null) {
                C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_publish_tag", interfaceC1035380cwP);
            }
            InterfaceC1052820dOX interfaceC1052820dOX = this.LJFF;
            if (interfaceC1052820dOX != null) {
                C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_intercept", interfaceC1052820dOX);
            }
            InterfaceC1050720dL9 interfaceC1050720dL9 = this.LJ;
            if (interfaceC1050720dL9 != null) {
                C0M2K.LIZJ(smartRouteBuildRoute, "comment_feed_long_panel_listener", interfaceC1050720dL9);
            }
            if (params.LJI) {
                smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZIZ(R.anim.__res_0x7f0103f8, R.anim.__res_0x7f0103f8, fragmentActivity).toBundle());
            }
            smartRouteBuildRoute.open();
        }
    }

    public final void LIZIZ(C1051970dNA c1051970dNA, FragmentTransaction fragmentTransaction) {
        CommentFeedFragment commentFeedFragment = this.LIZIZ;
        C1036780cyf c1036780cyf = new C1036780cyf();
        commentFeedFragment.getClass();
        commentFeedFragment.o = c1036780cyf;
        if (Intrinsics.areEqual(c1051970dNA.LJ, Boolean.TRUE)) {
            this.LIZ.LIZIZ = true;
        }
        ImageView imageView = c1051970dNA.LJFF;
        if (imageView != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], imageView.getWidth() + i, iArr[1] + imageView.getHeight());
            CommentFeedFragment commentFeedFragment2 = this.LIZIZ;
            commentFeedFragment2.getClass();
            commentFeedFragment2.q = rect;
            return;
        }
        fragmentTransaction.setCustomAnimations(R.anim.__res_0x7f0103fa, R.anim.__res_0x7f0103fb);
        Intrinsics.checkNotNull(fragmentTransaction);
    }

    public final C1051940dN7 LIZLLL(C1051980dNB accessConfig, C1051960dN9 browseConfig) {
        Intrinsics.checkNotNullParameter(accessConfig, "accessConfig");
        Intrinsics.checkNotNullParameter(browseConfig, "browseConfig");
        this.LIZ.LIZ = "BROWSE";
        LIZ(accessConfig);
        C1035830cx8 c1035830cx8 = this.LIZ;
        c1035830cx8.LJIILIIL = browseConfig.LIZIZ;
        c1035830cx8.LJII = browseConfig.LIZ;
        c1035830cx8.LJIJ = browseConfig.LIZJ;
        c1035830cx8.LJIIIZ = browseConfig.LIZLLL;
        c1035830cx8.LJIIJ = browseConfig.LJ;
        c1035830cx8.LJIIL = browseConfig.LJFF;
        c1035830cx8.LJJII = browseConfig.LJI;
        c1035830cx8.LJJIII = browseConfig.LJII;
        c1035830cx8.LJI = browseConfig.LJIIIIZZ;
        c1035830cx8.LJJI = browseConfig.LJIIIZ;
        c1035830cx8.LJJIFFI = browseConfig.LJIIJ;
        c1035830cx8.LJJIIJ = browseConfig.LJIIJJI;
        c1035830cx8.LJJIIJZLJL = browseConfig.LJIIL;
        CommentFeedFragment commentFeedFragment = this.LIZIZ;
        commentFeedFragment.getClass();
        commentFeedFragment.c = c1035830cx8;
        return this;
    }

    public final C1051940dN7 LJI(C1051980dNB accessConfig, C1051950dN8 inFlowConfig) {
        Intrinsics.checkNotNullParameter(accessConfig, "accessConfig");
        Intrinsics.checkNotNullParameter(inFlowConfig, "inFlowConfig");
        this.LIZ.LIZ = "INFLOW";
        LIZ(accessConfig);
        C1035830cx8 c1035830cx8 = this.LIZ;
        c1035830cx8.LJI = inFlowConfig.LIZ;
        c1035830cx8.LJIIIZ = inFlowConfig.LIZIZ;
        c1035830cx8.LJIIJJI = inFlowConfig.LIZJ;
        c1035830cx8.LJIIIIZZ = inFlowConfig.LIZLLL;
        c1035830cx8.LJIILLIIL = inFlowConfig.LJI;
        c1035830cx8.LJIILJJIL = inFlowConfig.LJ;
        c1035830cx8.LJIIZILJ = inFlowConfig.LJII;
        c1035830cx8.LJIILL = inFlowConfig.LJFF;
        c1035830cx8.LJIJJ = inFlowConfig.LJIIJ;
        c1035830cx8.LJIJ = inFlowConfig.LJIIIIZZ;
        c1035830cx8.LJIJI = inFlowConfig.LJIIIZ;
        c1035830cx8.LJIJJLI = inFlowConfig.LJIIJJI;
        c1035830cx8.LJIL = inFlowConfig.LJIIL;
        c1035830cx8.LJJIIJZLJL = inFlowConfig.LJIILIIL;
        c1035830cx8.LJJ = inFlowConfig.LJIILJJIL;
        CommentFeedFragment commentFeedFragment = this.LIZIZ;
        commentFeedFragment.getClass();
        commentFeedFragment.c = c1035830cx8;
        return this;
    }
}
