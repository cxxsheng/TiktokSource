package Y;

import X.C0XNL;
import X.C0YUB;
import X.C19592211eH;
import X.C19766412Ff;
import X.C1EWE;
import X.C21400218iD;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.UserAvatarImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerComplianceView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ACListenerS15S1200000_39 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S1200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S1200000_39.class.getName());
            LIZ$0(aCListenerS15S1200000_39, view);
        }
    }

    public static final void onClick$1(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S1200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S1200000_39.class.getName());
            LIZ$1(aCListenerS15S1200000_39, view);
        }
    }

    public static final void onClick$2(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS15S1200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S1200000_39.class.getName());
            LIZ$2(aCListenerS15S1200000_39, view);
        }
    }

    public static void LIZ$1(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) throws JSONException {
        String simpleName;
        aCListenerS15S1200000_39.getClass();
        C0YUB c0yubLJII = C21400218iD.LJII();
        String str = aCListenerS15S1200000_39.s0;
        C19766412Ff c19766412Ff = (C19766412Ff) aCListenerS15S1200000_39.l1;
        ((C19592211eH) c0yubLJII).LJFF(str, c19766412Ff.LIZJ, c19766412Ff.LJFF);
        ((AdXPlayerComplianceView) aCListenerS15S1200000_39.l2).LIZ(aCListenerS15S1200000_39.s0, "lp_app_dialog_click_permission");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S1200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerComplianceView$setComplianceInfo$1$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerComplianceView$setComplianceInfo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) throws JSONException {
        String simpleName;
        aCListenerS15S1200000_39.getClass();
        C0YUB c0yubLJII = C21400218iD.LJII();
        String str = aCListenerS15S1200000_39.s0;
        C19766412Ff c19766412Ff = (C19766412Ff) aCListenerS15S1200000_39.l1;
        ((C19592211eH) c0yubLJII).LJII(str, c19766412Ff.LIZJ, c19766412Ff.LJFF);
        ((AdXPlayerComplianceView) aCListenerS15S1200000_39.l2).LIZ(aCListenerS15S1200000_39.s0, "lp_app_dialog_click_privacy");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S1200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerComplianceView$setComplianceInfo$2$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerComplianceView$setComplianceInfo$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS15S1200000_39 aCListenerS15S1200000_39, View view) {
        String simpleName;
        aCListenerS15S1200000_39.getClass();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        UserAvatarImageView userAvatarImageView = (UserAvatarImageView) aCListenerS15S1200000_39.l1;
        GPTrackAction gPTrackAction = GPTrackAction.CLICK;
        Map<String, ? extends Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UserAvatarImageView userAvatarImageView2 = (UserAvatarImageView) aCListenerS15S1200000_39.l1;
        linkedHashMap.put("place", userAvatarImageView2.a.LIZ);
        linkedHashMap.put("evaluation_id", userAvatarImageView2.a.LIZIZ);
        String str = userAvatarImageView2.a.LIZJ;
        if (str != null) {
            linkedHashMap.put("reply_id", str);
        }
        GamecpTracker.LIZ.LJIIL(userAvatarImageView, gPTrackAction, mapEmptyMap, linkedHashMap, false, 0.0f);
        UserAvatarImageView userAvatarImageView3 = (UserAvatarImageView) aCListenerS15S1200000_39.l1;
        Context baseContext = (Context) aCListenerS15S1200000_39.l2;
        String str2 = aCListenerS15S1200000_39.s0;
        userAvatarImageView3.getClass();
        if (!(baseContext instanceof Activity) && (baseContext instanceof ContextThemeWrapper)) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(str2);
        UrlBuilder urlBuilder = new UrlBuilder(StringBuilderCache.release(sb));
        urlBuilder.addParam("mb_wl", "follow,follow_cancel");
        urlBuilder.addParam("mxb_promote_game_id", userAvatarImageView3.a.LIZLLL);
        urlBuilder.addParam("mxb_promote_scene", userAvatarImageView3.a.LJ);
        urlBuilder.addParam("mxb_game_evaluation_id", userAvatarImageView3.a.LIZIZ);
        String str3 = userAvatarImageView3.a.LIZJ;
        if (str3 != null) {
            urlBuilder.addParam("mxb_reply_id", str3);
        }
        C1EWE.LIZIZ(3, userAvatarImageView3.b, urlBuilder.toString());
        HostProxy.getHostService().getActionHandleService().handle(baseContext, urlBuilder.toString());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS15S1200000_39.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.UserAvatarImageView$bindImage$1", "com_bytedance_android_gamecp_common_ui_UserAvatarImageView$bindImage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS15S1200000_39(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
