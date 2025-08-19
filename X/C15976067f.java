package X;

import Y.AActionS50S0201000_3;
import Y.ACListenerS239S0200000_3;
import Y.ACListenerS532S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S1101000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15976067f extends LiveRecyclableWidget implements Observer<KVData>, OnMessageListener {
    public Disposable a;
    public RoomCenterDialog b;
    public RoomCenterDialog c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        RoomCenterDialog roomCenterDialog = this.b;
        if (roomCenterDialog != null) {
            roomCenterDialog.dismiss();
        }
        this.b = null;
        RoomCenterDialog roomCenterDialog2 = this.c;
        if (roomCenterDialog2 != null) {
            roomCenterDialog2.dismiss();
        }
        this.c = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.REMIND.getIntType(), this);
        }
        this.dataCenter.removeObserver(this);
        Ig();
    }

    public static String Lg(Text text) {
        return C1596160rWt.LJII(text, "", false).toString();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -774172322 && key.equals("cmd_dismiss_dialog_end")) {
                Ig();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        this.dataCenter.observe("cmd_dismiss_dialog_end", this);
    }

    public static void Kg(C1481430oXq c1481430oXq) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        HashMap<String, String> map = new HashMap<>();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            map.put("room_id", String.valueOf(value.getId()));
            map.put("anchor_id", value.getOwnerUserIdString());
            map.put("live_type", C0C7G.LIZ(value.getStreamType()));
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        LiveEvent liveEvent = new LiveEvent(49);
        liveEvent.setMessage(c1481430oXq);
        liveEvent.setExtra(map);
        rxBusLIZJ.LIZ(liveEvent);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String strLg;
        String strLg2;
        String strLg3;
        if (iMessage != null && (iMessage instanceof C1481430oXq)) {
            final C1481430oXq c1481430oXq = (C1481430oXq) iMessage;
            final int i = c1481430oXq.b;
            switch (i) {
                case 12:
                    Ig();
                    C1456850nuC c1456850nuC = new C1456850nuC(this.context, 2);
                    c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a9f;
                    Text noticeTitle = c1481430oXq.f3393m;
                    Intrinsics.checkNotNullExpressionValue(noticeTitle, "noticeTitle");
                    c1456850nuC.LIZ.LJFF = Lg(noticeTitle);
                    Text noticeContent = c1481430oXq.n;
                    Intrinsics.checkNotNullExpressionValue(noticeContent, "noticeContent");
                    String strLg4 = Lg(noticeContent);
                    C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                    c1456860nuD.LJI = strLg4;
                    c1456860nuD.LJII = 17;
                    c1456860nuD.LJIJI = true;
                    c1456860nuD.LJIJJ = true;
                    Text text = c1481430oXq.r;
                    if (text != null) {
                        strLg2 = Lg(text);
                    } else {
                        strLg2 = null;
                    }
                    c1456850nuC.LIZLLL(strLg2, new ACListenerS532S0100000_3(this, 9));
                    Text text2 = c1481430oXq.q;
                    if (text2 != null) {
                        strLg3 = Lg(text2);
                    } else {
                        strLg3 = null;
                    }
                    c1456850nuC.LJFF(strLg3, new ACListenerS239S0200000_3(this, c1481430oXq, 5));
                    RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
                    this.b = roomCenterDialogLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ);
                    Jg("livesdk_anchor_elderly_midnight1_popup_show", null);
                    break;
                case 13:
                case 14:
                    Ig();
                    int i2 = c1481430oXq.o;
                    Text text3 = c1481430oXq.q;
                    if (text3 != null) {
                        strLg = Lg(text3);
                    } else {
                        strLg = null;
                    }
                    C1456850nuC c1456850nuC2 = new C1456850nuC(this.context, 1);
                    c1456850nuC2.LIZ.LIZJ = R.layout.__res_0x7f0d3a9e;
                    c1456850nuC2.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
                    C1456860nuD c1456860nuD2 = c1456850nuC2.LIZ;
                    c1456860nuD2.LJIJI = false;
                    c1456860nuD2.LJIJJ = false;
                    Text noticeTitle2 = c1481430oXq.f3393m;
                    Intrinsics.checkNotNullExpressionValue(noticeTitle2, "noticeTitle");
                    c1456850nuC2.LIZ.LJFF = Lg(noticeTitle2);
                    Text noticeContent2 = c1481430oXq.n;
                    Intrinsics.checkNotNullExpressionValue(noticeContent2, "noticeContent");
                    String strLg5 = Lg(noticeContent2);
                    C1456860nuD c1456860nuD3 = c1456850nuC2.LIZ;
                    c1456860nuD3.LJI = strLg5;
                    c1456860nuD3.LJII = 17;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLg);
                    sb.append('(');
                    sb.append(i2);
                    sb.append(")s");
                    c1456850nuC2.LJIIIIZZ(StringBuilderCache.release(sb), new DialogInterface.OnClickListener() { // from class: X.067g
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            if (13 == i) {
                                this.getClass();
                                C15976067f.Jg("livesdk_anchor_elderly_midnight2_popup_click", null);
                            }
                            dialogInterface.dismiss();
                            C15976067f c15976067f = this;
                            C1481430oXq c1481430oXq2 = c1481430oXq;
                            c15976067f.getClass();
                            C15976067f.Kg(c1481430oXq2);
                        }
                    });
                    RoomCenterDialog roomCenterDialogLIZ2 = c1456850nuC2.LIZ();
                    this.c = roomCenterDialogLIZ2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ2);
                    if (13 == i) {
                        Jg("livesdk_anchor_elderly_midnight2_popup_show", null);
                    } else {
                        String str = c1481430oXq.s;
                        if (str != null) {
                            Jg(str, null);
                        }
                    }
                    Observable<Long> observableLJ = C1631590sS2.LJ(0L, i2, 1000L, 1000L, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.a = observableLJ.compose(new C945080aal()).doOnComplete(new AActionS50S0201000_3(i, this, c1481430oXq, 0)).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS13S1101000_3(this, strLg, i2, 1), 356));
                    break;
            }
        }
    }

    public static void Jg(String str, String str2) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            HashMap map = new HashMap();
            map.put("anchor_id", value.getOwnerUserIdString());
            map.put("room_id", String.valueOf(value.getRoomId()));
            map.put("live_type", C0C7G.LIZ(value.getStreamType()));
            if (str2 != null) {
                map.put("action_type", str2);
            }
            C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
        }
    }
}
