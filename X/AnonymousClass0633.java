package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0633, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0633 extends MiddlewareRoomWidget implements OnMessageListener {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public IMessageManager c;
    public TransmitHandler d;
    public AnonymousClass0635 e;
    public boolean f;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        IReplayMessageManager iReplayMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        AnonymousClass0635 anonymousClass0635 = this.e;
        if (anonymousClass0635 != null) {
            IMessageManager iMessageManager2 = this.c;
            if ((iMessageManager2 instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager2) != null) {
                iReplayMessageManager.removeReplayMessageListener(anonymousClass0635);
            }
            this.e = null;
        }
        IMessageManager iMessageManager3 = this.c;
        if (iMessageManager3 != null) {
            iMessageManager3.removeMessageListener(this);
        }
        TransmitHandler transmitHandler = this.d;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.d = null;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0635, X.0638] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IReplayMessageManager iReplayMessageManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveScheduleMessageWidget_onCreate_handler");
        this.d = transmitHandler;
        this.c = (IMessageManager) this.dataCenter.get("data_message_manager");
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            IMessageManager iMessageManager = this.c;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.ROOM.getIntType(), this);
                return;
            }
            return;
        }
        final HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(MessageType.ROOM.getIntType()));
        final HashSet hashSet2 = new HashSet();
        final C1916907Wa c1916907Wa = new C1916907Wa(0);
        ?? r2 = new AnonymousClass0638(hashSet, hashSet2, c1916907Wa) { // from class: X.0635
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.Ig();
            }
        };
        this.e = r2;
        IMessageManager iMessageManager2 = this.c;
        if (!(iMessageManager2 instanceof IReplayMessageManager) || (iReplayMessageManager = (IReplayMessageManager) iMessageManager2) == 0) {
            return;
        }
        iReplayMessageManager.LJI(r2);
    }

    public final void Ig() {
        boolean z;
        Room room;
        Room room2;
        FragmentActivity fragmentActivityIi;
        FragmentActivity fragmentActivityIi2;
        if (!this.f && isViewValid()) {
            InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
            if (interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.LP0()) {
                z = true;
            } else {
                z = false;
            }
            final ChatMessage chatMessageLIZ = null;
            String scheduledTimeText = "";
            if (z) {
                IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
                if (iAnnouncementService != null && iAnnouncementService.enable()) {
                    InterfaceC1540405tn interfaceC1540405tn = this.a;
                    if (interfaceC1540405tn != null) {
                        fragmentActivityIi = interfaceC1540405tn.ii();
                    } else {
                        fragmentActivityIi = null;
                    }
                    if (iAnnouncementService.announcementIsOpen(fragmentActivityIi)) {
                        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
                        if (interfaceC1540405tn2 != null) {
                            fragmentActivityIi2 = interfaceC1540405tn2.ii();
                        } else {
                            fragmentActivityIi2 = null;
                        }
                        AnnouncementInfo announcementInfo = iAnnouncementService.getAnnouncementInfo(fragmentActivityIi2, null);
                        if (announcementInfo != null) {
                            scheduledTimeText = announcementInfo.scheduledTimeText;
                            Intrinsics.checkNotNullExpressionValue(scheduledTimeText, "scheduledTimeText");
                        }
                    }
                } else {
                    ScheduledSettingInfo scheduledSettingInfo = (ScheduledSettingInfo) this.dataCenter.get("data_live_scheduled_info", (String) null);
                    if (scheduledSettingInfo != null && !TextUtils.isEmpty(scheduledSettingInfo.getScheduledTimeWords()) && scheduledSettingInfo.getMasterSwitch()) {
                        String scheduledTimeWords = scheduledSettingInfo.getScheduledTimeWords();
                        if (scheduledTimeWords != null) {
                            scheduledTimeText = scheduledTimeWords;
                        }
                    } else {
                        return;
                    }
                }
                if (TextUtils.isEmpty(scheduledTimeText) || (scheduledTimeText = C1621630sBy.LJJIIJ(R.string.__res_0x7f119746, scheduledTimeText)) == null) {
                    return;
                }
            } else {
                InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
                if (interfaceC1540405tnLIZIZ2 != null && (room = interfaceC1540405tnLIZIZ2.getRoom()) != null && !TextUtils.isEmpty(room.anchorScheduledTimeText)) {
                    String str = room.anchorScheduledTimeText;
                    if (str != null) {
                        scheduledTimeText = str;
                    }
                } else {
                    return;
                }
            }
            if (scheduledTimeText.length() != 0) {
                InterfaceC1540405tn interfaceC1540405tnLIZIZ3 = C1572805z1.LIZIZ(getComponentContext());
                if (interfaceC1540405tnLIZIZ3 != null && (room2 = interfaceC1540405tnLIZIZ3.getRoom()) != null && (chatMessageLIZ = C0A21.LIZ(room2.getId(), room2.getOwner(), scheduledTimeText)) != null) {
                    C1588460rKT.LIZLLL(chatMessageLIZ, PSMessageAction.CHAT);
                }
                TransmitHandler transmitHandler = this.d;
                if (transmitHandler != null) {
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0634
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.a.dataCenter);
                            if (iMessageManagerLJ != null) {
                                iMessageManagerLJ.insertMessage(chatMessageLIZ, true);
                            }
                        }
                    }, 2000L);
                }
                this.f = true;
                HashMap map = new HashMap();
                map.put("enter_from_merge", "live_message");
                C2359291HGy.LIZLLL().sendLog("live_timetable_show", map, new Object[0]);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && Intrinsics.areEqual(iMessage.getMessageMethod(), MessageType.ROOM.getWsMethod())) {
            Ig();
        }
    }
}
