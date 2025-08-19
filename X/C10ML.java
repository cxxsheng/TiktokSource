package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.10ML, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ML extends PadBaseFragment {
    public Uri n;
    public BulletContainerView o;
    public SSWebView p;
    public View q;
    public int r;
    public int s = 150;

    /* renamed from: t, reason: collision with root package name */
    public final int f3907t = StatusBarUtil.getStatusBarHeight();
    public final int u = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/web/PadWebChannelFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadWebChannelFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "pad_web";
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        Task.delay(500L).continueWithTask((Continuation<Void, Task<TContinuationResult>>) new Continuation() { // from class: X.0LjF
            @Override // bolts.Continuation
            public final Object then(Task task) {
                EventBusWrapper.post(new C20222813xn());
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewRealView;
        IKitViewService kitView;
        IKitViewService kitView2;
        String string;
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("web_channel_schema")) != null) {
            try {
                Uri uri = Uri.parse(string);
                this.n = uri;
                String queryParameter = uri.getQueryParameter("sliding_gradient_height");
                boolean z2 = false;
                if (queryParameter != null) {
                    if (queryParameter.length() <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        this.s = RangesKt___RangesKt.coerceAtLeast(1, Integer.parseInt(queryParameter));
                    }
                }
                String queryParameter2 = uri.getQueryParameter("top_bar_color");
                if (queryParameter2 != null) {
                    if (queryParameter2.length() > 0) {
                        z2 = true;
                    }
                    if (z2) {
                        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#".concat(queryParameter2));
                    }
                }
                C109X.LIZLLL("PadHomeFragment", "Init. showUri=" + this.n + ", slidingGradientHeight=" + this.s + ", topBarColor=" + this.r);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.cha1.web.pad53", "insc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C109X.LIZIZ("PadHomeFragment", "init schema error:" + thM1869exceptionOrNullimpl.getMessage());
            }
        }
        if (getContext() != null && getActivity() != null && this.n != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
            BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
            this.o = bulletContainerView;
            bulletContainerView.bind("default_bid");
            Uri uri2 = this.n;
            Intrinsics.checkNotNull(uri2);
            IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView, uri2, null, new C854220XWf("pad_web"), 2, null);
            int paddingLeft = bulletContainerView.getPaddingLeft();
            int paddingTop = bulletContainerView.getPaddingTop();
            int paddingRight = bulletContainerView.getPaddingRight();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            bulletContainerView.setPadding(paddingLeft, paddingTop, paddingRight, C14HE.LJ(activity));
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            View view = new View(context2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f3907t + this.u);
            layoutParams.gravity = 48;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            this.q = view;
            BulletContainerView bulletContainerView2 = this.o;
            if (bulletContainerView2 != null) {
                bulletContainerView2.addView(view);
            }
            BulletContainerView bulletContainerView3 = this.o;
            View viewRealView2 = null;
            if (bulletContainerView3 != null && (kitView2 = bulletContainerView3.getKitView()) != null) {
                viewRealView = kitView2.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView != null) {
                BulletContainerView bulletContainerView4 = this.o;
                if (bulletContainerView4 != null && (kitView = bulletContainerView4.getKitView()) != null) {
                    viewRealView2 = kitView.realView();
                }
                Intrinsics.checkNotNull(viewRealView2, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
                this.p = (SSWebView) viewRealView2;
            }
            SSWebView sSWebView = this.p;
            if (sSWebView != null) {
                sSWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.10MM
                    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
                        int colorWithAlpha = ColorUtil.getColorWithAlpha(i3 / UnitUtils.dp2px(this.a.s), this.a.r);
                        View view2 = this.a.q;
                        if (view2 != null) {
                            view2.setBackgroundColor(colorWithAlpha);
                        }
                    }
                });
            }
            return this.o;
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
