package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdLandingPageCommentTabAB;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.BaseCommentProfileDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573840qwt extends BaseCommentProfileDelegate {
    public View LJIIJJI;
    public Fragment LJIIL;

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIIZ() {
        View view;
        if (!LJIJ() && (view = this.LJIIJJI) != null) {
            LJIJI(view, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.container.profile.delegate.BaseCommentProfileDelegate
    public final void LJIILLIIL() {
        View view = this.LJIIJJI;
        if (view != null) {
            LJIJI(view, false);
        }
    }

    public final boolean LJIJ() {
        View view = (View) this.LIZIZ.getValue();
        if (view != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oe1) != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[PHI: r0
      0x0035: PHI (r0v6 androidx.fragment.app.FragmentManager) = (r0v5 androidx.fragment.app.FragmentManager), (r0v11 androidx.fragment.app.FragmentManager) binds: [B:8:0x0023, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.ad.container.profile.delegate.BaseCommentProfileDelegate, com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r5 = this;
            super.LIZ()
            boolean r0 = r5.LJIJ()
            if (r0 == 0) goto La
            return
        La:
            long r3 = r5.LIZJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L58
            com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend r2 = com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl.LJIIJJI()
            long r0 = r5.LIZJ
            X.0dk2 r0 = r2.LJII(r0)
            r5.LJIIL = r0
            X.0qqB r1 = r5.LIZ
            androidx.fragment.app.FragmentManager r0 = r1.LJII
            r3 = 0
            if (r0 != 0) goto L35
            android.app.Activity r1 = r1.LIZ
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L39
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L39
            androidx.fragment.app.FragmentManager r0 = r1.getSupportFragmentManager()
            if (r0 == 0) goto L39
        L35:
            androidx.fragment.app.FragmentTransaction r3 = r0.beginTransaction()
        L39:
            androidx.fragment.app.Fragment r2 = r5.LJIIL
            if (r2 == 0) goto L58
            if (r3 == 0) goto L4a
            r1 = 2131386516(0x7f0a6094, float:1.8393493E38)
            java.lang.String r0 = "LandPageCommentTabFragment"
            r3.replace(r1, r2, r0)
            r3.commitAllowingStateLoss()
        L4a:
            androidx.fragment.app.Fragment r1 = r5.LJIIL
            boolean r0 = r1 instanceof com.bytedance.ies.uikit.base.AbsFragment
            if (r0 == 0) goto L58
            com.bytedance.ies.uikit.base.AbsFragment r1 = (com.bytedance.ies.uikit.base.AbsFragment) r1
            if (r1 == 0) goto L58
            r0 = 0
            r1.setUserVisibleHintCompat(r0)
        L58:
            java.lang.String r1 = "othershow"
            java.lang.String r0 = "comment_button"
            r5.LJIIZILJ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1573840qwt.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1573840qwt(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIILL(View view) throws Throwable {
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel;
        ConvertFeedbackDetailModel convertFeedbackDetailModel;
        ViewGroup viewGroupInvoke = this.LIZ.LIZJ.invoke();
        if (viewGroupInvoke == null || LJIJ()) {
            return;
        }
        this.LJIIJJI = viewGroupInvoke;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupInvoke, R.id.oe2);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroupInvoke.getContext()), R.layout.__res_0x7f0d35ad, viewGroup, true);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupInvoke, R.id.zcy);
            if (AdLandingPageCommentTabAB.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL)) != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && (convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel()) != null) {
                long feedbackCount = convertFeedbackDetailModel.getFeedbackCount();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("评价(");
                sb.append(CommentDisplayHelper.getDisplayCount(Long.valueOf(feedbackCount)));
                sb.append(')');
                textView.setText(StringBuilderCache.release(sb));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupInvoke, R.id.zc0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(this, viewGroupInvoke, 294));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupInvoke, R.id.zcw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, viewGroupInvoke, 295));
            }
            viewGroup.setVisibility(0);
        }
    }

    public final void LJIJI(View view, boolean z) {
        ViewGroup bulletContainer;
        AbsFragment absFragment;
        if (this.LJ == z) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zc2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zc1);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcy);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9m);
        InterfaceC1553110qPS interfaceC1553110qPS = this.LIZ.LJIIIZ;
        AbsFragment absFragment2 = null;
        if (interfaceC1553110qPS != null) {
            bulletContainer = interfaceC1553110qPS.getBulletContainer();
        } else {
            bulletContainer = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oe1);
        if (z) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            if (bulletContainer != null) {
                bulletContainer.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
            }
            Fragment fragment = this.LJIIL;
            if ((fragment instanceof AbsFragment) && (absFragment = (AbsFragment) fragment) != null) {
                absFragment.setUserVisibleHintCompat(false);
            }
        } else {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
            }
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            }
            if (bulletContainer != null) {
                bulletContainer.setVisibility(4);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            Fragment fragment2 = this.LJIIL;
            if (fragment2 instanceof AbsFragment) {
                absFragment2 = (AbsFragment) fragment2;
            }
            if (absFragment2 != null) {
                absFragment2.setUserVisibleHintCompat(true);
            }
            LJIIZILJ("othershow", "comment_list");
            this.LJFF = true;
            RunnableC1573850qwu runnableC1573850qwu = this.LJIIJ;
            if (runnableC1573850qwu != null) {
                QmiHandler.removeCallbacks2(this.LJIIIZ, runnableC1573850qwu);
            }
        }
        this.LJ = z;
    }
}
