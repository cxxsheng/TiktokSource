package X;

import android.app.Activity;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.official.feed.OfficialActivityDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* renamed from: X.06Mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnClickListenerC1637606Mp extends LiveRecyclableWidget implements Observer<KVData>, View.OnClickListener, WeakHandler.IHandler, OnMessageListener {
    public final WeakHandler a;
    public Activity b;
    public OfficialActivityDialog c;
    public OfficialActivityDialog d;
    public C2488309iI e;
    public IMessageManager f;
    public boolean g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4376;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
    }

    public ViewOnClickListenerC1637606Mp() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "OfficialBroadcastEntranceWidget_<init>_mHandler");
        this.a = weakHandler;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1637606Mp.class.getName());
            Ig(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (Activity) getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.oz6), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0A1K c0a1kLJIILJJIL;
        if (iMessage.getIntType() != MessageType.OFFICIAL_ROOM_MESSAGE.getIntType() || !(iMessage instanceof C07G9) || (c0a1kLJIILJJIL = ((C07G9) iMessage).LJIILJJIL()) == null) {
            return;
        }
        if (c0a1kLJIILJJIL.LIZ) {
            this.contentView.setVisibility(0);
        } else {
            this.contentView.setVisibility(4);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C2488309iI c2488309iI;
        if (message != null && 1000 == message.what && (c2488309iI = this.e) != null && !Lists.isEmpty(c2488309iI.h) && this.b != null) {
            OfficialActivityDialog officialActivityDialog = this.d;
            if (officialActivityDialog != null && officialActivityDialog.isShowing()) {
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_official_hide", Boolean.TRUE);
            }
            boolean z = true;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.b) != 1) {
                z = false;
            }
            this.d = OfficialActivityDialog.createRecommendUserDialog(z, this.e, this.dataCenter);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_official_hide", Boolean.TRUE);
            }
            this.d.show(((FragmentActivity) this.b).getSupportFragmentManager(), "recommend_live");
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            if (!key.equals("data_keyboard_status_douyin")) {
                if (key.equals("data_d_live_message") && (kVData.getData() instanceof C2488309iI)) {
                    C2488309iI c2488309iI = (C2488309iI) kVData.getData();
                    if (!this.g && c2488309iI != null) {
                        this.e = c2488309iI;
                        int i2 = (int) c2488309iI.i;
                        if (i2 < 0) {
                            i2 = 20;
                        }
                        this.a.sendEmptyMessageDelayed(1000, TimeUnit.SECONDS.toMillis(new Random().nextInt(i2)));
                        return;
                    }
                    return;
                }
                return;
            }
            boolean zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
            ViewGroup viewGroup = this.containerView;
            if (zBooleanValue) {
                i = 8;
            } else {
                i = 0;
            }
            UIUtils.setViewVisibility(viewGroup, i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C0A1K c0a1k;
        int i;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.observe("data_d_live_message", this);
        this.dataCenter.observeForever("data_keyboard_status_douyin", this);
        this.f = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null && (c0a1k = room.officialRoomInfo) != null) {
            C0A1K c0a1k2 = (C0A1K) this.dataCenter.get("data_official_room_info", (String) c0a1k);
            View view = this.contentView;
            if (c0a1k2.LIZ) {
                i = 0;
            } else {
                i = 4;
            }
            UIUtils.setViewVisibility(view, i);
        }
        this.g = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OFFICIAL_ROOM_MESSAGE.getIntType(), this);
        }
        HashMap map = new HashMap();
        map.put("user_id", String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()));
        C2359291HGy.LIZLLL().sendLog("more_anchor_drawer_show", map, C274780Aj3.class, Room.class);
    }

    public static void Ig(ViewOnClickListenerC1637606Mp viewOnClickListenerC1637606Mp, View view) {
        String simpleName;
        OfficialActivityDialog officialActivityDialog;
        boolean z;
        if (viewOnClickListenerC1637606Mp.b != null && ((officialActivityDialog = viewOnClickListenerC1637606Mp.c) == null || !officialActivityDialog.isShowing())) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(viewOnClickListenerC1637606Mp.b) == 1) {
                z = true;
            } else {
                z = false;
            }
            OfficialActivityDialog officialActivityDialogCreateActivityDialog = OfficialActivityDialog.createActivityDialog(z);
            viewOnClickListenerC1637606Mp.c = officialActivityDialogCreateActivityDialog;
            officialActivityDialogCreateActivityDialog.show(((FragmentActivity) viewOnClickListenerC1637606Mp.b).getSupportFragmentManager(), "activity_feed");
            HashMap map = new HashMap();
            map.put("user_id", String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()));
            C2359291HGy.LIZLLL().sendLog("more_anchor_drawer_click", map, C274780Aj3.class, Room.class);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1637606Mp.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.off4.OfficialBroadcastEntranceWidget", "com_bytedance_android_livesdk_official_OfficialBroadcastEntranceWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
