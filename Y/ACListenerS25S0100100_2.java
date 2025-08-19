package Y;

import X.C05XX;
import X.C0XNL;
import X.C1481805kL;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.game.LiveOpenPlatformLinkActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ACListenerS25S0100100_2 implements View.OnClickListener {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public ACListenerS25S0100100_2(LiveOpenPlatformLinkActivity liveOpenPlatformLinkActivity, int i) {
        this.$t = i;
        this.l0 = liveOpenPlatformLinkActivity;
    }

    public static final void onClick$0(ACListenerS25S0100100_2 aCListenerS25S0100100_2, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS25S0100100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0100100_2.class.getName());
            LIZ$0(aCListenerS25S0100100_2, view);
        }
    }

    public static final void onClick$1(ACListenerS25S0100100_2 aCListenerS25S0100100_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS25S0100100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0100100_2.class.getName());
            LIZ$1(aCListenerS25S0100100_2, view);
        }
    }

    public static void LIZ$1(ACListenerS25S0100100_2 aCListenerS25S0100100_2, View view) {
        String simpleName;
        ((C05XX) aCListenerS25S0100100_2.l0).a.invoke(Long.valueOf(aCListenerS25S0100100_2.j1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0100100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.v.InfiniTitleViewCreator$BGColorAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_tools_infini_text_view_InfiniTitleViewCreator$BGColorAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS25S0100100_2 aCListenerS25S0100100_2, View view) throws JSONException {
        String simpleName;
        Context context;
        aCListenerS25S0100100_2.getClass();
        if (SystemClock.uptimeMillis() - aCListenerS25S0100100_2.j1 > 500) {
            aCListenerS25S0100100_2.j1 = SystemClock.uptimeMillis();
            LiveOpenPlatformLinkActivity liveOpenPlatformLinkActivity = (LiveOpenPlatformLinkActivity) aCListenerS25S0100100_2.l0;
            if (view != null && (context = view.getContext()) != null) {
                C1481805kL c1481805kL = liveOpenPlatformLinkActivity.e;
                if (c1481805kL != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, "0");
                    jSONObject.put("live_type", "video_live");
                    jSONObject.put("enter_from", c1481805kL.g);
                    jSONObject.put("timor_schema", c1481805kL.f);
                    jSONObject.put("open_type", c1481805kL.h);
                    String string = Uri.parse("aweme://webcast_fast_live").buildUpon().appendQueryParameter("source_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    SmartRouter.buildRoute(context, string).open();
                }
                ((LiveOpenPlatformLinkActivity) aCListenerS25S0100100_2.l0).onBackPressed();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0100100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.gam.LiveOpenPlatformLinkActivity$showHint$1", "com_ss_android_ugc_aweme_live_game_LiveOpenPlatformLinkActivity$showHint$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS25S0100100_2(C05XX c05xx, long j, int i) {
        this.$t = i;
        this.l0 = c05xx;
        this.j1 = j;
    }
}
