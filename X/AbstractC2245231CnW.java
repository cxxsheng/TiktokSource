package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushNormativeExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2245231CnW extends BaseBannerView {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public AntiAddictionBannerInfo bannerInfo;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AbsAntiAddictionPushBanner__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AbsAntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    public final AntiAddictionBannerInfo getBannerInfo() {
        return this.bannerInfo;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.ADDICTION_PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        String string;
        String toastType;
        CharSequence text;
        IAntiAddictionService iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ();
        DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id.content);
        if (dmtTextView != null && (text = dmtTextView.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        AntiAddictionBannerInfo antiAddictionBannerInfo = this.bannerInfo;
        if (antiAddictionBannerInfo == null || (toastType = antiAddictionBannerInfo.getToastType()) == null) {
            toastType = "";
        }
        iAntiAddictionServiceLIZIZ.LJIIIZ(string, toastType);
        reportNormativeInnerPush("show");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            reportNormativeInnerPush("slide_up");
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        AntiAddictionBannerInfo antiAddictionBannerInfo;
        Intrinsics.checkNotNullParameter(content, "content");
        if ((content instanceof AntiAddictionBannerInfo) && (antiAddictionBannerInfo = (AntiAddictionBannerInfo) content) != null) {
            this.bannerInfo = antiAddictionBannerInfo;
        }
    }

    private final void reportNormativeInnerPush(String str) {
        if (!((Boolean) AntiAddictionPushNormativeExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams(str, C2246431CpS.LIZ(), ""), null);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AbsAntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbstractC2245231CnW abstractC2245231CnW, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC2245231CnW.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AbsAntiAddictionPushBanner__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC2245231CnW);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.AbsAntiAddictionPushBanner", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AbsAntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
