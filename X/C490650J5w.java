package X;

import Y.ACListenerS24S0200000_11;
import Y.AObjectS302S0100000_11;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.util.InteractTitleBarUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.about.AboutInfo;
import com.tt.miniapp.about.AboutService;
import com.tt.miniapp.about.IAboutView;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.view.AppbrandSwitch;
import defpackage.v2;

/* renamed from: X.0J5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490650J5w extends C489340J0v implements LifecycleOwner, IAboutView {
    public RoundedImageView h;
    public TextView i;
    public TextView j;
    public LinearLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f1615m;
    public TextView n;
    public ImageView o;
    public TextView p;
    public LinearLayout q;
    public AppbrandSwitch r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final LifecycleRegistry f1616t;

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f1616t;
    }

    @Override // com.tt.miniapp.about.IAboutView
    public final void showTargetView(final AboutInfo aboutInfo) {
        BdpPool.runOnMain(new Runnable() { // from class: X.0J61
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C490650J5w c490650J5w = this.b;
                AboutInfo aboutInfo2 = aboutInfo;
                c490650J5w.getClass();
                if (!TextUtils.isEmpty(aboutInfo2.icon)) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(aboutInfo2.icon));
                    bdpLoadImageOptions.into(c490650J5w.h);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(c490650J5w.getContext(), bdpLoadImageOptions);
                } else {
                    c490650J5w.h.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f08465f));
                }
                if (!TextUtils.isEmpty(aboutInfo2.name)) {
                    c490650J5w.i.setText(aboutInfo2.name);
                }
                if (!TextUtils.isEmpty(aboutInfo2.summary)) {
                    c490650J5w.j.setText(aboutInfo2.summary);
                }
                if (!TextUtils.isEmpty(aboutInfo2.service_category)) {
                    c490650J5w.k.setVisibility(0);
                    c490650J5w.l.setText(aboutInfo2.service_category);
                }
                if (aboutInfo2.is_corp && !TextUtils.isEmpty(aboutInfo2.corp_name)) {
                    c490650J5w.n.setText(aboutInfo2.corp_name);
                } else {
                    if (aboutInfo2.is_corp || TextUtils.isEmpty(aboutInfo2.id_name)) {
                        return;
                    }
                    c490650J5w.n.setText(c490650J5w.getContext().getString(R.string.__res_0x7f110cc4));
                }
            }
        });
        ACListenerS24S0200000_11 aCListenerS24S0200000_11 = new ACListenerS24S0200000_11(this, aboutInfo, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, aCListenerS24S0200000_11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1615m, aCListenerS24S0200000_11);
    }

    @Override // X.C489340J0v, X.C489600J1v, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.it.abo.InteractAboutView", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_item_about_InteractAboutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C490650J5w(BdpAppContext bdpAppContext, C489610J1w c489610J1w) {
        super(bdpAppContext, c489610J1w);
        this.f1616t = new LifecycleRegistry(this);
        this.s = bdpAppContext.getAppInfo().getAppId();
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1d6d, this.c, true);
        this.h = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2p);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l21);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l24);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2z);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpu);
        this.f1615m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5x);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l23);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2q);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2o);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2u);
        this.r = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l2v);
        this.d.addHeader(InteractTitleBarUtil.LIZ(getContext(), getContext().getString(R.string.__res_0x7f1158f7), new AObjectS302S0100000_11(this, 0)));
        if (DebugUtil.debug() && ChannelUtil.isLocalTest()) {
            this.p.setText(C476640Ifr.LIZ(this.b));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new C490670J5y(this));
        final float microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.h.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J5x
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.h.getViewTreeObserver(), this);
                RoundedImageView roundedImageView = this.b.h;
                int measuredHeight = (int) (microAppLogoCornerRadiusRatio * roundedImageView.getMeasuredHeight());
                if (measuredHeight >= 0) {
                    roundedImageView.setCornerRadius(measuredHeight);
                }
            }
        });
        this.p.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0J5n
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.b.e.setScrollTop(!viewGroup.canScrollVertically(-1));
            }
        });
        ((AboutService) bdpAppContext.getService(AboutService.class)).getAndShowAboutInfo(getContext(), this.s, this, bdpAppContext, Boolean.TRUE);
    }
}
