package Y;

import X.AbstractC955140aqz;
import X.C0XNL;
import X.C19818112Zc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileDressPreviewComponent;
import com.bytedance.android.live.profit.dress.config.IButtonConfig;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public class ACListenerS15S0400000_22 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS15S0400000_22 aCListenerS15S0400000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0400000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0400000_22.class.getName());
            LIZ$0(aCListenerS15S0400000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0400000_22 aCListenerS15S0400000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0400000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0400000_22.class.getName());
            LIZ$1(aCListenerS15S0400000_22, view);
        }
    }

    public static void LIZ$0(ACListenerS15S0400000_22 aCListenerS15S0400000_22, View view) {
        String simpleName = null;
        ((ProfileDressPreviewComponent) aCListenerS15S0400000_22.l0).LIZIZ.jb1("get_same_dress_button", null);
        String schema = ((IButtonConfig) aCListenerS15S0400000_22.l1).getSchema();
        if (schema != null && !StringsKt__StringsKt.isBlank(schema)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(((ViewGroup) aCListenerS15S0400000_22.l2).getContext(), schema);
            ((ProfileDressPreviewComponent) aCListenerS15S0400000_22.l0).LJIIL("livesdk_package_center_get_same_click", (AbstractC955140aqz) aCListenerS15S0400000_22.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0400000_22.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileDressPreviewComponent$initButton$3", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_ProfileDressPreviewComponent$initButton$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS15S0400000_22 aCListenerS15S0400000_22, View view) {
        AwemeRawAd awemeRawAdLIZIZ;
        ConvertPopupInfo convertPopupInfo;
        ((DuxBasicPanel) aCListenerS15S0400000_22.l0).dismiss();
        String jumpUrl = ((ConvertPopupInfo) aCListenerS15S0400000_22.l1).getJumpUrl();
        if (jumpUrl != null) {
            SmartRouter.buildRoute((Context) aCListenerS15S0400000_22.l3, jumpUrl).open();
        }
        Aweme aweme = ((FeedConvertFeedbackSheetComponent) aCListenerS15S0400000_22.l2).a.getAweme();
        String simpleName = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (convertPopupInfo = awemeRawAdLIZIZ.getConvertPopupInfo()) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("ad_order_guide_pop", awemeRawAdLIZIZ, "otherclick", null);
            c19818112ZcLJ.LIZJ(Integer.valueOf(convertPopupInfo.getConvertType()), "type");
            c19818112ZcLJ.LJIIIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0400000_22.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showDialog$2$3$1", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showDialog$2$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS15S0400000_22(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj4;
        this.l2 = obj3;
        this.l3 = obj;
    }
}
