package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AbstractC212611182c;
import X.AnonymousClass0761;
import X.C06E2;
import X.C09Z1;
import X.C1461740o25;
import X.C1536305t8;
import X.C1572805z1;
import X.C1611380rvR;
import X.C1633706Lc;
import X.C1756906nc;
import X.C1870607Ef;
import X.C2442509au;
import X.C2488309iI;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import Y.AConsumerS91S0100000_3;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_START_DISPATCH_STAGE;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MessageCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData>, OnMessageListener {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.c.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PropertyOwner loadState;
        Disposable disposableLIZ;
        IMessageManager iMessageManager;
        PropertyOwner propertyOwnerRz;
        Disposable disposableSubscribe;
        PropertyOwner propertyOwnerEs;
        Disposable disposableSubscribe2;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.05uz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Ig("anchor_start_fetch_message");
                }
            });
        } else {
            Integer value = LiveInfraSettingKeys.LIVE_MESSAGE_WIDGET_AUDIENCE_START_FETCH_TYPE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            int iIntValue = value.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.05v0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.Ig("anchor_start_fetch_message");
                            }
                        });
                    }
                } else {
                    InterfaceC1554905w8 interfaceC1554905w8 = this.b;
                    if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLIZ = IComponentAbilityKt.LIZ(loadState, new ALambdaS834S0100000_3(this, 229))) != null) {
                        RxUtilKt.LIZIZ(disposableLIZ, this.c);
                    }
                }
            } else {
                runWithRoomEntered(new ALambdaS887S0100000_3(this, LivePhotoEditExperiments.DEFAULT));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_text_message_widget_loaded", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_restart_message", this);
        }
        InterfaceC1554905w8 interfaceC1554905w82 = this.b;
        if (interfaceC1554905w82 != null && (propertyOwnerEs = interfaceC1554905w82.es()) != null && (disposableSubscribe2 = propertyOwnerEs.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 501), 270))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.c);
        }
        InterfaceC1554905w8 interfaceC1554905w83 = this.b;
        if (interfaceC1554905w83 != null && (propertyOwnerRz = interfaceC1554905w83.rz()) != null && (disposableSubscribe = propertyOwnerRz.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 502), 270))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (iMessageManager = (IMessageManager) dataCenter4.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.DOU_PLUS_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.FRATERNITY_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.RECOMMEND_USER_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.CEREMONY_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof C2442509au) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_dou_plus_promote_message", iMessage);
                return;
            }
            return;
        }
        if (iMessage instanceof C1870607Ef) {
            this.dataCenter.lambda$put$1("data_hs_fraternity_bubble", iMessage);
        } else if (iMessage instanceof C2488309iI) {
            this.dataCenter.lambda$put$1("data_d_live_message", iMessage);
        } else {
            if (!(iMessage instanceof C09Z1)) {
                return;
            }
            this.dataCenter.lambda$put$1("data_d_live_message", iMessage);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1540405tn interfaceC1540405tn;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.Qj0() && kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1836833765) {
                if (iHashCode != -1446414526) {
                    if (iHashCode == 1267773627 && key.equals("cmd_text_message_widget_loaded") && (interfaceC1540405tn = this.a) != null && interfaceC1540405tn.LP0()) {
                        C1611380rvR.LJIIJJI(C1461740o25.LJ(this.dataCenter));
                        return;
                    }
                    return;
                }
                if (!key.equals("data_restart_message")) {
                    return;
                }
                IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.dataCenter);
                if (iMessageManagerLJ != null) {
                    iMessageManagerLJ.stopMessage(false);
                }
                Ig("restart_event_fetch_message");
                return;
            }
            if (!key.equals("cmd_widget_loaded") || !C1536305t8.LIZ(kVData)) {
                return;
            }
            Ig("widget_loaded_fetch_message");
            InterfaceC1540405tn interfaceC1540405tn3 = this.a;
            if (interfaceC1540405tn3 == null || !interfaceC1540405tn3.LP0()) {
                return;
            }
            C1611380rvR.LJIIJJI(C1461740o25.LJ(this.dataCenter));
        }
    }

    public final void Ig(String str) {
        Room room;
        EpisodeMod episodeMod;
        String string;
        C06E2 c06e2LJIIZILJ;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.dataCenter);
            if (iMessageManagerLJ == null) {
                PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), str.concat(":startMessage fail, messageManager is not null"));
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                C1633706Lc.LIZIZ("MessageCompositeWidget, fetch message for ".concat(str));
                try {
                    HashMap map = new HashMap();
                    if (C1756906nc.LJIIZILJ() != null && (c06e2LJIIZILJ = C1756906nc.LJIIZILJ()) != null) {
                        c06e2LJIIZILJ.LIZJ();
                        AnonymousClass0761.LIZ.LIZ(iMessageManagerLJ, this.dataCenter);
                    }
                    EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                    if (episodeExtraInfo != null) {
                        String str2 = episodeExtraInfo.episodeIdStr;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        map.put("episode_id", str2);
                        EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
                        if (episodeExtraInfo2 != null && (episodeMod = episodeExtraInfo2.mod) != null && (string = Integer.valueOf(episodeMod.episodeStage).toString()) != null) {
                            str3 = string;
                        }
                        map.put("episode_stage", str3);
                    }
                    iMessageManagerLJ.startMessage();
                    PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), str.concat(":startMessage"));
                    Integer value = LIVE_MESSAGE_START_DISPATCH_STAGE.INSTANCE.getValue();
                    if (value != null && value.intValue() == 0) {
                        C1611380rvR.LJIIJJI(C1461740o25.LJ(this.dataCenter));
                    }
                    boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    String name = ThreadMethodProxy.currentThread().getName();
                    LiveTraceLogger.inst().getClass();
                    AbstractC212611182c.LIZ("ttlive_msg", "start query message, isMain=" + zAreEqual + ", name=" + name);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.MessageCompositeWidget", "stfetme", "java/lang/Exception", ProfileManager.VERSION);
                    PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), str + ":startMessage error," + e);
                    IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                    if (iHostContext != null && iHostContext.isLocalTest()) {
                        throw e;
                    }
                    return;
                }
            }
            PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), str.concat(":startMessage fail, room is not null"));
            return;
        }
        PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), str.concat(":startMessage fail, container is not valid"));
    }
}
