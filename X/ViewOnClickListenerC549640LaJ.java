package X;

import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC549640LaJ extends AbstractC550300LbN implements View.OnClickListener {
    public DmtTextView q;
    public View r;
    public String s;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        FragmentActivity fragmentActivityLJIILIIL;
        FragmentManager supportFragmentManager;
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = this.l;
        if (fragmentLifecycleCallbacks != null && (fragmentActivityLJIILIIL = LJIILIIL(this.d)) != null && (supportFragmentManager = fragmentActivityLJIILIIL.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC549640LaJ.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C547910LUc viewModel = this.i.getViewModel();
        viewModel.i.observe(owner, new AObjectS151S0100000_13(this, 108));
        viewModel.f.observe(owner, new AObjectS151S0100000_13(this, 109));
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4cb_res_0x7f0ac507);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ca_res_0x7f0ac506);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._145_res_0x7f0ab6a4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cg_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        this.l = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0VtL
            public int a;

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                int i = this.a - 1;
                this.a = i;
                if (i == 0) {
                    FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentAttached(fm, f, context);
                this.a++;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC549640LaJ(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIFFI(X.ViewOnClickListenerC549640LaJ r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC549640LaJ.LJJIFFI(X.0LaJ, android.view.View):void");
    }
}
