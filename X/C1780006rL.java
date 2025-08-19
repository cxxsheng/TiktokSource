package X;

import O.O;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS183S0200000_3;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.room.discovery.DiscoveryContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;

/* renamed from: X.06rL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1780006rL extends RowRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public TextView a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public ViewGroup f;
    public Room g;
    public boolean h;
    public IMessageManager j;
    public Dialog k;
    public String i = "";
    public String l = "";

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c4e;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a145";
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Jg() {
        C1127804Mn c1127804Mn;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (c1127804Mn = (C1127804Mn) dataCenter.get("data_hot_spot_room_info", (String) null)) == null || !c1127804Mn.LIZ || !c1127804Mn.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.j;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.dismiss();
            this.k = null;
        }
        this.i = "";
    }

    public final void Ig() {
        HashMap map = new HashMap();
        map.put("trending_topic", String.valueOf(this.i));
        C2359291HGy.LIZLLL().sendLog("livesdk_topic_show", map, new C274780Aj3(), Room.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (C1780506rQ.LIZ.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 0.0f).setDuration(500L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(200L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(duration, duration2);
            animatorSet.start();
            return animatorSet;
        }
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (!Jg() && "data_keyboard_status_douyin".equals(kVData.getKey()) && kVData.getData() != null) {
            if (((Boolean) kVData.getData()).booleanValue()) {
                UIUtils.setViewVisibility(this.containerView, 8);
                notifyWidgetEnableState(false);
            } else {
                Kg(this.i);
            }
        }
    }

    public final void Kg(String str) {
        this.i = str;
        if (!TextUtils.isEmpty(str)) {
            this.containerView.setVisibility(0);
            notifyWidgetEnableState(true);
            this.a.setText(this.i);
            this.dataCenter.lambda$put$1("cmd_update_live_hotspot_show", Boolean.TRUE);
            Lg(true);
            if (this.g.isMergeVSRoom()) {
                this.a.setText("热点");
                return;
            } else {
                this.a.setText(this.i);
                return;
            }
        }
        this.containerView.setVisibility(8);
        notifyWidgetEnableState(false);
    }

    public final void Lg(boolean z) {
        InterfaceC390510FCs<DiscoveryContext> interfaceC390510FCsYk1;
        InterfaceC390510FCs<DiscoveryContext> interfaceC390510FCsYk12;
        DiscoveryContext value;
        InterfaceC969610bEK interfaceC969610bEK;
        long id = this.g.getId();
        C970950bGU c970950bGU = RoomBaseContext.g;
        String strValueOf = String.valueOf(id);
        c970950bGU.getClass();
        RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
        if (roomBaseContextLIZ != null && (interfaceC390510FCsYk1 = roomBaseContextLIZ.Yk1()) != null && interfaceC390510FCsYk1.getValue() != null && (interfaceC390510FCsYk12 = roomBaseContextLIZ.Yk1()) != null && (value = interfaceC390510FCsYk12.getValue()) != null && (interfaceC969610bEK = (InterfaceC969610bEK) value.c.LIZ(value, DiscoveryContext.e[0])) != null) {
            interfaceC969610bEK.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) findViewById(R.id.ktt);
        this.b = (ImageView) findViewById(R.id.ja_);
        this.f = (ViewGroup) findViewById(R.id.ktr);
        this.c = (ImageView) findViewById(R.id.k0k);
        this.d = (ImageView) findViewById(R.id.k0j);
        this.e = (ImageView) findViewById(R.id.k0l);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (!Jg() && (iMessage instanceof C1930907aa)) {
            C1930907aa c1930907aa = (C1930907aa) iMessage;
            try {
                C1779206rD c1779206rD = (C1779206rD) GsonHelper.get().fromJson(c1930907aa.a, C1779206rD.class);
                if (c1779206rD != null && !TextUtils.isEmpty(c1779206rD.LIZ)) {
                    if (!TextUtils.equals(c1779206rD.LIZ, this.i)) {
                        Ig();
                    }
                    Kg(c1779206rD.LIZ);
                    this.g.setLiveHotSpotInfo(c1930907aa.a);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.roo46", "glivhotspoi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("hot_spot_info", O.C("gson hot spot failure, json: ", c1930907aa.a, ", error: ", e.toString()));
            }
            this.dataCenter.lambda$put$1("cmd_update_live_hotspot_show", Boolean.FALSE);
            Lg(false);
            Kg("");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.g = (Room) this.dataCenter.get("data_room", (String) null);
        this.h = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        this.b.setRotation(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS41S0100000_3(this, 82));
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.j = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ROOM_HOTSPOT_MESSAGE.getIntType(), this);
        }
        this.dataCenter.observe("data_keyboard_status_douyin", this);
        C1GQ6 c1gq6 = new C1GQ6() { // from class: X.06rI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1780006rL c1780006rL = this.c;
                C1779206rD liveHotSpotInfo = c1780006rL.g.getLiveHotSpotInfo();
                if (!c1780006rL.Jg() && liveHotSpotInfo != null && !TextUtils.isEmpty(liveHotSpotInfo.LIZ)) {
                    c1780006rL.Kg(liveHotSpotInfo.LIZ);
                    c1780006rL.Ig();
                } else {
                    c1780006rL.containerView.setVisibility(8);
                    c1780006rL.notifyWidgetEnableState(false);
                }
                ViewGroup.LayoutParams layoutParams = c1780006rL.f.getLayoutParams();
                Room room = c1780006rL.g;
                if (room != null && room.isMediaRoom()) {
                    if (((ILiveRoomService) ServiceManager.getService(IRoomService.class)).isDrawerEnable(null)) {
                        c1780006rL.a.setMaxWidth((int) UIUtils.dip2Px(c1780006rL.getContext(), 34.0f));
                    } else {
                        c1780006rL.a.setMaxWidth((int) UIUtils.dip2Px(c1780006rL.getContext(), 60.0f));
                    }
                    if (layoutParams != null) {
                        layoutParams.height = (int) UIUtils.dip2Px(c1780006rL.getContext(), 22.0f);
                    }
                } else {
                    c1780006rL.a.setMaxWidth((int) UIUtils.dip2Px(c1780006rL.getContext(), 60.0f));
                    if (layoutParams != null) {
                        layoutParams.height = (int) UIUtils.dip2Px(c1780006rL.getContext(), 20.0f);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1780006rL.f, layoutParams);
                LIZIZ(true);
            }

            {
                super("hot_spot_widget_load");
            }
        };
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long id = this.g.getId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter);
        if (roomContextLIZ != null) {
            roomContextLIZ.qn1().LIZ(new AObjectS183S0200000_3(this, c1gq6, 0));
        }
        if (!C1780206rN.LIZ.getValue().booleanValue() && !this.g.isMergeVSRoom()) {
            UIUtils.setViewVisibility(this.c, 0);
            UIUtils.setViewVisibility(this.d, 0);
            UIUtils.setViewVisibility(this.b, 0);
            UIUtils.setViewVisibility(this.e, 8);
            return;
        }
        UIUtils.setViewVisibility(this.c, 8);
        UIUtils.setViewVisibility(this.d, 8);
        UIUtils.setViewVisibility(this.b, 8);
        UIUtils.setViewVisibility(this.e, 0);
        this.contentView.setPadding(0, 0, C1621630sBy.LIZJ(8.0f), 0);
    }
}
