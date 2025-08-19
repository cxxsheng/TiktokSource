package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS117S0100000_30;
import Y.ARunnableS342S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.05zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1574305zG extends LiveWidget {
    public boolean a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4388;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a247";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        DataCenter dataCenter;
        super.onResume();
        if (isViewValid() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_widget_loaded_v2", new C04OP(this.a));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (isViewValid()) {
            this.dataCenter.lambda$put$1("cmd_widget_loaded", new C04OP(this.a));
            this.dataCenter.lambda$put$1("cmd_all_widget_loaded", Boolean.TRUE);
            TimonTransmit.android_view_View_post(this.containerView, new Runnable() { // from class: X.04Re
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PostRunnable EndWidgetTime = ");
                    sb.append(System.currentTimeMillis());
                    ALogger.d("EndWidget", StringBuilderCache.release(sb));
                }
            });
        }
        if (this.a) {
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.05zH
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().setVcdAdversaryAuthorizeState(false, false);
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom().getOwner().setVcdAdversaryAuthorizeState(true, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS41S0100000_3(this, 151));
        }
        if (new SSettingKey<Integer>() { // from class: X.04Tm
        }.getValue().intValue() == 1) {
            Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 479));
        }
        if (RoomContext.vo1() != null && RoomContext.vo1().isAnchor().getValue().booleanValue()) {
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(System.currentTimeMillis() - LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME.LIZ().longValue()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_room_ui_loading_duration", map, new Object[0]);
            map.put(Scene.SCENE_SERVICE, RoomContext.vo1().Yl1().getValue().getSceneName());
            map.put("stage", "anchor_component_all_load_time");
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                map.put("start_live_page_mode", dataCenter.get("cmd_anchor_start_live_page_mode", "take_page"));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", map, new Object[0]);
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("broadcast_load_end");
            GlobalHandler.LIZIZ().postDelayed(new ARunnableS342S0100000_3(this, 30), 2000L);
        }
        Iterator<C063W> it = C063V.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }
}
