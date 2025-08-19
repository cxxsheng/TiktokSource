package X;

import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.room.api.ISoundCardService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.0njg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450330njg extends AbstractC304870BqU implements Observer<KVData> {
    public final InterfaceC304790BqM b;
    public final C1450390njm c;
    public final C0QK2 d;
    public boolean e;
    public String f;
    public CharSequence g;
    public CharSequence h;
    public CharSequence i;
    public final Queue<KVData> j = new LinkedList();
    public final CompositeDisposable k = new CompositeDisposable();

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        this.k.clear();
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.k.clear();
        this.k.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30(this, 141)));
        while (!this.j.isEmpty()) {
            onChanged((KVData) ((LinkedList) this.j).poll());
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        if (this.b.isViewValid() && kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            if (!this.a) {
                ((LinkedList) this.j).offer(kVData);
                return;
            }
            String key = kVData.getKey();
            key.getClass();
            if (key.equals("cmd_stop_live_broadcast")) {
                Jg(((Integer) kVData.getData()).intValue());
            }
        }
    }

    public void onEvent(LiveEvent liveEvent) {
        int action = liveEvent.getAction();
        if (action != 5) {
            if (action != 7) {
                if (action != 17) {
                    return;
                }
            } else {
                IBaseLiveMessage message = liveEvent.getMessage();
                if (message instanceof ControlMessage) {
                    ControlMessage controlMessage = (ControlMessage) message;
                    if (controlMessage.getAction() == 4) {
                        if (controlMessage.getExtraInfo() == null) {
                            return;
                        }
                        this.f = controlMessage.getExtraInfo().getBanInfoUrl();
                        this.g = C1596160rWt.LJII(controlMessage.getExtraInfo().getTitle(), "", false);
                        this.h = C1596160rWt.LJII(controlMessage.getExtraInfo().getViolationReason(), "", false);
                        this.i = C1596160rWt.LJII(controlMessage.getExtraInfo().getIllegalText(), "", false);
                        Ig(103, true);
                        return;
                    }
                    if (controlMessage.getAction() == 3) {
                        Ig(102, false);
                        return;
                    } else {
                        Ig(1, false);
                        return;
                    }
                }
                Ig(1, false);
                return;
            }
        }
        Fragment fragment = (Fragment) this.b;
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 == null || !roomContextXo1.Kn1().getValue().booleanValue() || !activity.isTaskRoot()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, C0HJN.LIZ(activity, activity.getPackageName()));
    }

    public final void Jg(int i) {
        IMessageManager iMessageManager;
        String str;
        if (LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE.INSTANCE.getValue().LIZ() && ServiceManager.getService(ISoundCardService.class) != null) {
            ((ISoundCardService) ServiceManager.getService(ISoundCardService.class)).closeSoundCardMode();
        }
        C0QK2 c0qk2 = this.d;
        if (c0qk2 != null) {
            c0qk2.stopLive();
        }
        if (i != 112 || !C1433410nIO.LIZ.getValue().booleanValue()) {
            InterfaceC1450130njM interfaceC1450130njM = this.c.f3343m;
            if (interfaceC1450130njM != null) {
                interfaceC1450130njM.onStop(i);
            } else {
                this.c.f3343m = this.b.gm(i);
            }
        }
        C1450070njG c1450070njG = (C1450070njG) this.b;
        QmiHandler.removeCallbacksAndMessages2(c1450070njG.f3341m, null);
        C1461640o1v c1461640o1v = c1450070njG.E.f;
        if (c1461640o1v != null) {
            c1461640o1v.LJJJJZ();
        }
        C1450660nkD c1450660nkD = c1450070njG.C;
        if (c1450660nkD.i > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c1450660nkD.i;
            long j = c1450660nkD.d;
            c1450660nkD.d = 0L;
            c1450660nkD.i = 0L;
            if (j > 0) {
                HashMap map = new HashMap();
                map.put("duration_room", String.valueOf(jCurrentTimeMillis));
                map.put("duration_gift_effect", String.valueOf(j));
                map.put("gift_effect_live_ratio", String.valueOf((j * 1.0d) / jCurrentTimeMillis));
                if (((Boolean) c1450660nkD.h.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_anchor", str);
                map.put("room_type", UGCMonitor.TYPE_VIDEO);
                C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show_summary", map, Room.class, C274780Aj3.class);
            }
        }
        C442650HHg.LIZ().unregisterComponentCallbacks(ComponentCallbacks2C1450350nji.a);
        C1448120ng7.LIZJ();
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && (iMessageManager = (IMessageManager) c1450070njG.n.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(MessageType.ANCHOR_UPDATE_CAMPAIGN_STICKER_MESSAGE.getIntType(), c1450070njG.P);
        }
        this.c.y8();
        this.e = true;
        this.c.vh();
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.CreateLive;
        C1450180njR.a.onBroadcastStopped();
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        c1132004Od.getClass();
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null && roomContextXo1.Tl1().getValue() != null) {
            roomContextXo1.Tl1().getValue().LIZ(System.currentTimeMillis());
        }
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onExitRoom();
        ((IRoomStateService) ServiceManager.getService(IRoomStateService.class)).onExitRoom();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.clear();
        }
    }

    public final void Ig(int i, boolean z) {
        String str;
        if (!this.e) {
            Jg(i);
        } else if (C672360QIt.LIZ.getValue().booleanValue()) {
            this.c.y8();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room close onLiveEnd endByBanned:");
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        sb.append(str);
        ALogger.d("LiveBroadcastFragment", StringBuilderCache.release(sb));
        ((C1450070njG) this.b).vV(i);
        if (z) {
            LiveBroadcastBaseMonitor.LJ(103, "room banned", false);
        } else {
            LiveBroadcastBaseMonitor.LJ(0, null, true);
        }
        LiveBroadcastBaseMonitor.LJFF(null, i, 6);
        C1450620nk9.LIZ(this.dataCenter);
    }

    public C1450330njg(InterfaceC304790BqM interfaceC304790BqM, DataCenter dataCenter, C0QK2 c0qk2, C1450390njm c1450390njm) {
        this.b = interfaceC304790BqM;
        this.c = c1450390njm;
        this.dataCenter = dataCenter;
        this.d = c0qk2;
        dataCenter.observeForever("cmd_stop_live_broadcast", this);
    }
}
