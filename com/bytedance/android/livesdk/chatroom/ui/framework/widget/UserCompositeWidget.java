package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C061U;
import X.C07A5;
import X.C1486070ofK;
import X.C1539905ti;
import X.C1557705wa;
import X.C1572805z1;
import X.C1606010rmm;
import X.C1621690sC4;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1781206rX;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveProfileDialogDismissEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class UserCompositeWidget extends MiddlewareRoomWidget implements OnMessageListener {
    public User a;
    public InterfaceC1540405tn b;
    public InterfaceC1554905w8 c;
    public boolean d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.e.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b = null;
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PropertyOwner loadState;
        Disposable disposableLJFF;
        IMessageManager iMessageManager;
        InterfaceC1702406ep<C07A5> interfaceC1702406epEn1;
        Disposable disposableLIZ;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.b = C1572805z1.LIZIZ(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        this.d = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext != null && (interfaceC1702406epEn1 = middlewareRoomContext.en1()) != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epEn1, new ALambdaS887S0100000_3(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.e);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.MEMBER.getIntType(), this);
        }
        registerRxBus(LiveLoginEvent.class, new AConsumerS91S0100000_3(this, 279));
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 237))) != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.e);
        }
    }

    public final void Ig(String str) {
        InterfaceC1540405tn interfaceC1540405tn;
        C061U c061uLIZ;
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.LP0() && (interfaceC1540405tn = this.b) != null && (c061uLIZ = C1539905ti.LIZ(interfaceC1540405tn)) != null) {
            c061uLIZ.reportLiveEndMonitor(str, 0, "");
        }
    }

    public final void onEvent(LiveProfileDialogDismissEvent liveProfileDialogDismissEvent) {
        FragmentActivity fragmentActivityIi;
        String userId = liveProfileDialogDismissEvent.getUserId();
        if (!UserIdCompat.Companion.isValidUid(userId)) {
            return;
        }
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null) {
            fragmentActivityIi = interfaceC1540405tn.ii();
        } else {
            fragmentActivityIi = null;
        }
        C1781206rX.LIZ(fragmentActivityIi, userId);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        Room room;
        User user;
        if (iMessage instanceof C1621690sC4) {
            C1621690sC4 c1621690sC4 = (C1621690sC4) iMessage;
            if (c1621690sC4.getAction() == 6 && (dataCenter = this.dataCenter) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && c1621690sC4.isCurrentRoom(room.getId()) && (user = c1621690sC4.getUser()) != null && UserIdCompat.Companion.compareEqual(user.getIdStr(), ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr())) {
                this.dataCenter.lambda$put$1("data_interact_number_dot_show", "");
                this.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
                this.dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
            }
        }
    }

    public final void onEvent(LiveLoginEvent liveLoginEvent) {
        boolean z;
        String str;
        Bundle bundleD70;
        if (liveLoginEvent != null && liveLoginEvent.success) {
            z = true;
        } else {
            z = false;
        }
        Room room = null;
        if (z && !this.d && C1557705wa.LIZ.getValue().booleanValue()) {
            InterfaceC1540405tn interfaceC1540405tn = this.b;
            if (interfaceC1540405tn != null) {
                bundleD70 = interfaceC1540405tn.D70();
            } else {
                bundleD70 = null;
            }
            InterfaceC1540405tn interfaceC1540405tn2 = this.b;
            if (interfaceC1540405tn2 != null) {
                room = interfaceC1540405tn2.getRoom();
            }
            if (bundleD70 != null && room != null) {
                bundleD70.putBoolean("live_reenter_room", true);
                bundleD70.putBoolean("finish_current_activity", true);
                C1606010rmm.LIZIZ.action().startLive(getContext(), room.getId(), bundleD70);
                return;
            }
            return;
        }
        this.dataCenter.lambda$put$1("data_login_event", liveLoginEvent);
        if (liveLoginEvent != null && liveLoginEvent.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loginInRoom, ");
            String strRelease = "succ: ";
            if (liveLoginEvent.success) {
                str = "succ: ";
            } else {
                str = "fail: ";
            }
            sb.append(str);
            sb.append(liveLoginEvent.LIZ.getIdString());
            ALogger.d("UserCompositeWidget", StringBuilderCache.release(sb));
            RxBus rxBusLIZJ = RxBus.LIZJ();
            if (!liveLoginEvent.success) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fail: ");
                sb2.append(liveLoginEvent.LIZ.getIdString());
                strRelease = StringBuilderCache.release(sb2);
            }
            rxBusLIZJ.LIZ(new ApmTraceEvent("login", strRelease));
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
