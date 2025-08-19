package X;

import Y.ACListenerS25S0300000_24;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033100csj {
    public static final void LIZLLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !TextUtils.isEmpty(awemeRawAdLIZIZ.getLandingPageOpenUrl()) && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null && interfaceC1549190qJ8LIZ.LJII(awemeRawAdLIZIZ.getLandingPageOpenUrl())) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("landing_ad", awemeRawAdLIZIZ, "applink_show", null);
            c19818112ZcLJ.LIZLLL("landing_button_nonclosed_loop", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public static final void LIZ(ViewGroup viewGroup, Aweme aweme) {
        String string;
        String landingPageOpenUrl;
        long jLongValue;
        Long creativeId;
        String schemaName;
        String schemaName2;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        if (context == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String logExtra = null;
        if (awemeRawAdLIZIZ != null && (schemaName = awemeRawAdLIZIZ.getSchemaName()) != null && schemaName.length() != 0) {
            Resources resources = context.getResources();
            Object[] objArr = new Object[1];
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                schemaName2 = awemeRawAdLIZIZ2.getSchemaName();
            } else {
                schemaName2 = null;
            }
            objArr[0] = schemaName2;
            string = resources.getString(R.string.__res_0x7f110267, objArr);
        } else {
            string = context.getResources().getString(R.string.__res_0x7f110268);
        }
        Intrinsics.checkNotNull(string);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            landingPageOpenUrl = awemeRawAdLIZIZ3.getLandingPageOpenUrl();
        } else {
            landingPageOpenUrl = null;
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null && (creativeId = awemeRawAdLIZIZ4.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            logExtra = awemeRawAdLIZIZ5.getLogExtra();
        }
        LIZIZ(viewGroup, landingPageOpenUrl, string, jLongValue, logExtra);
    }

    public static final void LIZJ(FrameLayout frameLayout, Aweme aweme, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        Context context;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        String string;
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (context = frameLayout.getContext()) == null) {
            return;
        }
        int tipsType = awemeRawAdLIZIZ.getTipsType();
        if ((2 == tipsType || 3 == tipsType) && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null && interfaceC1549190qJ8LIZ.LJII(awemeRawAdLIZIZ.getOpenUrl()) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.n64) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01bc, frameLayout, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            String schemaName = awemeRawAdLIZIZ.getSchemaName();
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (schemaName != null && schemaName.length() != 0) {
                string = context.getResources().getString(R.string.__res_0x7f11028d, schemaName);
            } else {
                string = context.getResources().getString(R.string.__res_0x7f11028e);
            }
            textView.setText(string);
            if (2 == tipsType) {
                layoutParams2.gravity = 53;
                layoutParams2.topMargin = ((int) UIUtils.dip2Px(context, 112.0f)) + i;
            } else {
                layoutParams2.gravity = 85;
                layoutParams2.bottomMargin = (int) UIUtils.dip2Px(context, 188.0f);
            }
            frameLayout.addView(textView, layoutParams2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS25S0300000_24(awemeRawAdLIZIZ, frameLayout, aweme, 12));
        }
    }

    public static final void LIZIZ(ViewGroup viewGroup, final String str, String str2, final long j, final String str3) {
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        final Context context;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (TextUtils.isEmpty(str) || (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) == null || !interfaceC1549190qJ8LIZ.LJII(str) || (context = viewGroup.getContext()) == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.z_) != null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01bb, viewGroup, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._133_res_0x7f0ab67a)).setText(str2);
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.0qYM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1558630qYM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1558630qYM viewOnClickListenerC1558630qYM, View view) {
                String simpleName;
                viewOnClickListenerC1558630qYM.getClass();
                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("landing_ad", "otherclick", String.valueOf(j), str3, null, null);
                c19818112ZcLIZ.LIZLLL("landing_button_nonclosed_loop", "refer");
                c19818112ZcLIZ.LJIIIZ();
                C1554270qRK c1554270qRK = new C1554270qRK();
                c1554270qRK.LJI(j);
                c1554270qRK.LJIILL(str3);
                c1554270qRK.LJIJ(str);
                c1554270qRK.LJIL("landing_ad");
                c1554270qRK.LJIJJLI("landing_button_nonclosed_loop");
                C1554520qRj c1554520qRj = c1554270qRK.LIZ;
                C1564850qiO c1564850qiO = new C1564850qiO();
                c1564850qiO.LIZIZ(context);
                c1564850qiO.LIZ(AdRouterHandlerDepend.INSTANCE.LIZJ());
                c1564850qiO.LIZJ(c1554520qRj);
                c1564850qiO.LIZ.execute();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1558630qYM.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.LandPageOpenUrlUtilsKt$addBottomDeepLinkBar$1", "com_ss_android_ugc_aweme_commercialize_views_LandPageOpenUrlUtilsKt$addBottomDeepLinkBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
