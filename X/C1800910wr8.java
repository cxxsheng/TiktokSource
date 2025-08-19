package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomRadiusConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800910wr8 extends BdpHostBaseUIServiceImpl {
    public BdpCustomUiConfig b;

    @Override // com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl, com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService
    public final BdpCustomUiConfig getHostCustomUiConfig() {
        if (this.b == null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            BdpCustomUiConfig.Builder builder = new BdpCustomUiConfig.Builder();
            BdpCustomColorConfig.Builder builder2 = new BdpCustomColorConfig.Builder();
            builder2.setPositiveColor("#FE2C55");
            builder2.setPositiveTextColor("#FE2C55");
            builder2.setPositiveItemNegativeColor("#FFFFFFFF");
            builder.setBdpCustomColorConfig(builder2.build());
            BdpCustomRadiusConfig.Builder builder3 = new BdpCustomRadiusConfig.Builder();
            builder3.setAvatarCornerRadiusRatio(0.5f);
            builder3.setBtnCornerRadius(8);
            builder.setBdpCustomRadiusConfig(builder3.build());
            int intValue = ABManager.getInstance().getIntValue(true, "miniapp_orignal", 31744, 0);
            if (intValue != 0 && intValue != 3) {
                BdpCustomDrawableConfig.Builder builder4 = new BdpCustomDrawableConfig.Builder();
                builder4.setAppCapsuleDrawable(new ColorDrawable(0));
                builder4.setAppCapsuleBlackDrawable(new ColorDrawable(0));
                builder4.setAppLoadingCapsuleDrawable(new ColorDrawable(0));
                builder4.setAppCloseIconDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084782));
                builder4.setAppMoreMenuDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084784));
                builder4.setAppCloseIconBlackDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084781));
                builder4.setAppMoreMenuBlackDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084783));
                builder4.setAppLoadingCloseIconDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084782));
                builder4.setAppLoadingMoreMenuDrawable(ContextCompat.getDrawable(hostApplication, R.drawable.__res_0x7f084784));
                builder.setBdpCustomDrawableConfig(builder4.build());
                this.b = builder.build();
                if (intValue == 1) {
                    FrameLayout frameLayout = new FrameLayout(hostApplication);
                    View viewInflate = LayoutInflater.from(hostApplication).inflate(R.layout.__res_0x7f0d2533, (ViewGroup) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.loading).setVisibility(0);
                    View viewInflate2 = LayoutInflater.from(hostApplication).inflate(R.layout.__res_0x7f0d2534, (ViewGroup) null);
                    BdpCustomLaunchViewConfig.Builder builder5 = new BdpCustomLaunchViewConfig.Builder();
                    builder5.setAppLaunchLoadingView(frameLayout);
                    builder5.setAppLaunchLoadingListener(new C1420405aR(this, frameLayout, viewInflate, viewInflate2));
                    builder.setBdpCustomLaunchViewConfig(builder5.build());
                    this.b = builder.build();
                }
            } else {
                this.b = builder.build();
            }
        }
        return this.b;
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl, com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService
    public final ILoadingWithText getLoadingView(final Context context) {
        return new ILoadingWithText(context) { // from class: X.05Cd
            public final DmtTextLoadingLayout a;

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingSrc(Drawable drawable) {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setSpaceBetween(Float f) {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final View getView() {
                return this.a;
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void hide() {
                this.a.setVisibility(8);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void show() {
                this.a.setVisibility(0);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingViewBackground(Drawable drawable) {
                this.a.setBoxViewBackground(drawable);
            }

            {
                this.a = new DmtTextLoadingLayout(context, null);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingText(String str) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1s3_res_0x7f0ab4c0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && str != null) {
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(str);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingTextColor(Integer num) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1s3_res_0x7f0ab4c0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && num != null) {
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setTextColor(num.intValue());
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingTextSize(Float f) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1s3_res_0x7f0ab4c0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && f != null) {
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setTextSize(f.floatValue());
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText
            public final void setLoadingSrcSize(Float f) {
                if (f == null) {
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gb7);
                int iFloatValue = (int) (f.floatValue() + 0.5d);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DoubleColorBallAnimationView) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iFloatValue;
                        layoutParams.height = iFloatValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewGroup.LayoutParams(iFloatValue, iFloatValue));
                }
            }
        };
    }

    public static int LIZIZ(View view) {
        if (view != null && view.getVisibility() == 0) {
            return view.getMeasuredHeight() + LIZ(view);
        }
        return 0;
    }

    public static int LIZ(View view) {
        if (view != null && view.getVisibility() == 0) {
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            try {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                paddingBottom = paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                return paddingBottom;
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ui.bdp116", "gpad2mar2", "java/lang/ClassCastException", ProfileManager.VERSION);
                return paddingBottom;
            }
        }
        return 0;
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl, com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService
    public final void showToast(Context context, String str, Drawable drawable) {
        if (drawable == null) {
            DuxToast.showText(context, str);
        } else {
            DuxToast.showToast(context, str, drawable);
        }
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl, com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService
    public final void showDialog(Activity activity, BdpModalConfig bdpModalConfig, View view, BdpShowModalCallback bdpShowModalCallback) {
        BdpPool.postMain(new RunnableC1801290wrk(this, activity, bdpModalConfig, bdpShowModalCallback, view));
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.BdpHostBaseUIServiceImpl, com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService
    public final void overridePendingTransition(Activity activity, int i, int i2, int i3, String str) {
        if (ABManager.getInstance().getIntValue(true, "miniapp_orignal", 31744, 0) > 0 && "app".equals(str)) {
            if (i3 == 1) {
                super.overridePendingTransition(activity, R.anim.microapp_i_loading_slide_in_right, R.anim.microapp_i_loading_scale_out, i3, str);
                return;
            } else {
                super.overridePendingTransition(activity, R.anim.microapp_i_loading_scale_in, R.anim.microapp_i_loading_slide_out_left, i3, str);
                return;
            }
        }
        super.overridePendingTransition(activity, i, i2, i3, str);
    }
}
