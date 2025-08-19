package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.runtime.AdImageDependCompatKt;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnClickListenerC21433818nd extends LinearLayout implements View.OnClickListener {
    public ProgressBar a;
    public TextView b;
    public TextView c;
    public ImageView d;
    public View e;
    public final InterfaceC21433918ne f;
    public IAdImageView g;
    public int h;

    public ImageView getBtnClose() {
        return this.d;
    }

    public View getPlaceHolderImage() {
        return this.e;
    }

    public ProgressBar getProgressBar() {
        return this.a;
    }

    public static Boolean LIZIZ() {
        boolean z;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null && settings.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21433818nd.class.getName());
            LIZ(this, view);
        }
    }

    public void setProgressBarVisibility(boolean z) {
        if (z) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.v.RewardStateView", "com_ss_android_excitingvideo_view_RewardStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.exc.v.RewardStateView", "com_ss_android_excitingvideo_view_RewardStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPlaceHolderImage(ImageInfo imageInfo) {
        if (this.g != null && imageInfo != null && LIZIZ().booleanValue()) {
            String url = imageInfo.getUrl();
            if (!TextUtils.isEmpty(url)) {
                this.g.display(new AdImageParams(url, UIUtils.getScreenWidth(getContext()), UIUtils.getRealScreenSizeHeight(getContext())), null);
            }
        }
    }

    public final void LIZJ(int i) throws Resources.NotFoundException {
        InterfaceC21433918ne interfaceC21433918ne;
        Drawable drawable;
        if (i == 1) {
            this.c.setVisibility(8);
            this.b.setText(getResources().getString(R.string.__res_0x7f112c5f));
            if (LIZIZ().booleanValue()) {
                drawable = getResources().getDrawable(R.drawable.__res_0x7f0852cb);
            } else {
                drawable = getResources().getDrawable(R.drawable.__res_0x7f081cbd);
            }
            int i2 = this.h;
            drawable.setBounds(1, 1, i2, i2);
            this.a.setIndeterminateDrawable(drawable);
            return;
        }
        if (i != 2) {
            return;
        }
        this.c.setVisibility(0);
        this.b.setText(getResources().getString(R.string.__res_0x7f1176b4));
        Drawable drawable2 = getResources().getDrawable(R.drawable.__res_0x7f0852cd);
        int i3 = this.h;
        drawable2.setBounds(1, 1, i3, i3);
        this.a.setIndeterminateDrawable(drawable2);
        if (!LIZIZ().booleanValue() || (interfaceC21433918ne = this.f) == null) {
            return;
        }
        interfaceC21433918ne.onStateChangeEvent(16);
    }

    public ViewOnClickListenerC21433818nd(Context context, InterfaceC21433918ne interfaceC21433918ne) throws Resources.NotFoundException {
        super(context, null);
        this.f = interfaceC21433918ne;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d20c6, this);
        IAdImageView iAdImageViewCreateAdImageView = AdImageDependCompatKt.createAdImageView(getContext());
        this.g = iAdImageViewCreateAdImageView;
        if (iAdImageViewCreateAdImageView != null) {
            View view = iAdImageViewCreateAdImageView.getView();
            this.e = view;
            addView(view);
        }
        this.a = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k0u);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xns);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x73);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bex);
        this.d = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        this.h = (int) UIUtils.dip2Px(getContext(), 40.0f);
        LIZJ(interfaceC21433918ne.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061703));
    }

    public static void LIZ(ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd, View view) {
        String simpleName;
        if (viewOnClickListenerC21433818nd.f != null) {
            if (view.getId() == R.id.bex) {
                viewOnClickListenerC21433818nd.f.close();
            } else if (view.getId() == R.id.x73) {
                viewOnClickListenerC21433818nd.f.retry();
                if (LIZIZ().booleanValue()) {
                    viewOnClickListenerC21433818nd.f.onStateChangeEvent(17);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21433818nd.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.v.RewardStateView", "com_ss_android_excitingvideo_view_RewardStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
