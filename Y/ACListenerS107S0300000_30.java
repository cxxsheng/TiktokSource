package Y;

import X.AbstractC1451370nlM;
import X.C1418560muR;
import X.C1445880ncV;
import X.C1445950ncc;
import X.C1448580ngr;
import X.C1448770nhA;
import X.C1451360nlL;
import X.C1463530o4y;
import X.C21063217Nz;
import X.C2359291HGy;
import X.C289910BHu;
import X.C963120b3r;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastStartLiveMonitor;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACListenerS107S0300000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS107S0300000_30 aCListenerS107S0300000_30, DialogInterface dialogInterface, int i) {
        C1418560muR c1418560muR = (C1418560muR) aCListenerS107S0300000_30.l0;
        PublishSubject publishSubject = (PublishSubject) aCListenerS107S0300000_30.l1;
        Throwable th = (Throwable) aCListenerS107S0300000_30.l2;
        c1418560muR.getClass();
        publishSubject.onError(th);
        HashMap map = new HashMap();
        map.put("user_id", c1418560muR.e);
        map.put("click_position", "talk_later");
        C21063217Nz.LIZ("livesdk_recharge_security_verification_popup_click", map);
        ALogger.i("DiamondBuyVerifyTransformer", "diamond buy verify, click cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS107S0300000_30 aCListenerS107S0300000_30, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit by error: ");
        sb.append((Throwable) aCListenerS107S0300000_30.l0);
        sb.append(' ');
        sb.append((C1463530o4y) aCListenerS107S0300000_30.l1);
        ALogger.i("AAM.InteractGameService", StringBuilderCache.release(sb));
        ((DataCenter) aCListenerS107S0300000_30.l2).lambda$put$1("cmd_broadcast_game_finish", 1000);
        ((DataCenter) aCListenerS107S0300000_30.l2).lambda$put$1("cmd_interact_game_exception_exit", (C1463530o4y) aCListenerS107S0300000_30.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS107S0300000_30 aCListenerS107S0300000_30, DialogInterface dialogInterface, int i) throws Throwable {
        boolean z;
        if (C1445950ncc.LIZ.getValue().LIZ() && ((StartLiveWidget) aCListenerS107S0300000_30.l0).Oh().lm1().getValue().booleanValue()) {
            ToastUtil.centerToast(R.string.__res_0x7f11afcf);
            return;
        }
        LiveBroadcastBaseMonitor.LIZIZ(((StartLiveWidget) aCListenerS107S0300000_30.l0).Jg().gl1().getValue(), "continue_button_click", false);
        LiveBroadcastStartLiveMonitor.LIZJ("VIDEO");
        C1448770nhA.LIZLLL((Room) aCListenerS107S0300000_30.l1);
        C1448580ngr.LIZJ((Room) aCListenerS107S0300000_30.l1);
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        String idStr = null;
        if (liveMode == ((StartLiveWidget) aCListenerS107S0300000_30.l0).Jg().gl1().getValue()) {
            C1445880ncV.LIZIZ = true;
            C1445880ncV.LJFF = SystemClock.elapsedRealtime();
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", MapsKt__MapsKt.mapOf(TuplesKt.to("action_name", "start_live_click"), TuplesKt.to("time_stamp", String.valueOf(SystemClock.elapsedRealtime())), TuplesKt.to("is_resume_live", "true")), new Object[0]);
            C963120b3r c963120b3r = AbstractC1451370nlM.LIZ;
            C1451360nlL.LIZ(2);
            Room room = (Room) aCListenerS107S0300000_30.l1;
            if (room != null) {
                idStr = room.getIdStr();
            }
            C1451360nlL.LIZIZ(idStr);
            CoreLinkTrace.LJIIIIZZ(liveMode, "game_broadcast_core_trace_click_continue");
        }
        dialogInterface.dismiss();
        StartLiveWidget startLiveWidget = (StartLiveWidget) aCListenerS107S0300000_30.l0;
        Map map = (Map) ((Ref.ObjectRef) aCListenerS107S0300000_30.l2).element;
        startLiveWidget.getClass();
        StartLiveWidget.Gi("restart_live_alert_click", map);
        StartLiveWidget startLiveWidget2 = (StartLiveWidget) aCListenerS107S0300000_30.l0;
        EffectLivePreviewActivityProxy effectLivePreviewActivityProxy = startLiveWidget2.q;
        if (effectLivePreviewActivityProxy != null) {
            if (startLiveWidget2.Jg().gl1().getValue() == LiveMode.VIDEO) {
                z = true;
            } else {
                z = false;
            }
            effectLivePreviewActivityProxy.LIZJ(z);
        }
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        broadcastFullLink.biz(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("business_api_name", "click_resume_live")), Integer.MIN_VALUE));
        ((ILiveUxTracer) ServiceManager.LJIIJ(ILiveUxTracer.class)).recordTimeStamp("start_live", "start");
        Integer numLIZ = LivePluginProperties.KEY_LIVE_CAMERA_TYPE.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_MIRROR;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        ((StartLiveWidget) aCListenerS107S0300000_30.l0).Oh().el1().setValue("confirm");
        StartLiveWidget startLiveWidget3 = (StartLiveWidget) aCListenerS107S0300000_30.l0;
        Room room2 = (Room) aCListenerS107S0300000_30.l1;
        Intrinsics.checkNotNull(room2);
        startLiveWidget3.Xh(room2, true);
    }

    public ACListenerS107S0300000_30(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
