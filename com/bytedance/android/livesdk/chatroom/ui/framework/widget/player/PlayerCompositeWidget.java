package com.bytedance.android.livesdk.chatroom.ui.framework.widget.player;

import X.C062L;
import X.C06HF;
import X.C079R;
import X.C1531405sL;
import X.C1532905sa;
import X.C1551105vW;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1640606Nt;
import X.C1713006gX;
import X.C1871207El;
import X.C941030aUE;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1540405tn;
import X.InterfaceC1558805wl;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdk.message.model.PullStreamUpdateMessage;
import com.bytedance.android.livesdk.player.listen.ListenLiveOnlyView;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public class PlayerCompositeWidget extends MiddlewareRoomWidget implements OnMessageListener, Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public int c;
    public final CompositeDisposable d = new CompositeDisposable();

    public void Ig(PullStreamChangeMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public boolean Kg(String messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        return false;
    }

    public void Lg(String controlMessage, C062L controlParams) {
        Intrinsics.checkNotNullParameter(controlMessage, "controlMessage");
        Intrinsics.checkNotNullParameter(controlParams, "controlParams");
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        IVisibilityControlService iVisibilityControlServiceLJII = C06HF.LJII(this.dataCenter);
        if (iVisibilityControlServiceLJII != null) {
            iVisibilityControlServiceLJII.onUnload();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        this.d.dispose();
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNm1;
        Disposable disposableLIZ;
        IMessageManager iMessageManager;
        Room room;
        DataCenter dataCenter;
        ListenLiveOnlyView listenLiveOnlyView;
        View viewUa1;
        ViewGroup viewGroup;
        InterfaceC1540405tn interfaceC1540405tn;
        boolean z;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        if (C1551105vW.LIZ.getValue().LIZIZ() && (dataCenter = this.dataCenter) != null) {
            ListenLiveStatus listenLiveStatus = (ListenLiveStatus) dataCenter.get("cmd_change_listen_live_status", (String) new ListenLiveStatus());
            View listenLiveView = listenLiveStatus.getListenLiveView();
            View view = listenLiveView;
            if (listenLiveView == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                ListenLiveOnlyView listenLiveOnlyView2 = new ListenLiveOnlyView(context, dataCenter2);
                listenLiveStatus.setListenLiveView(listenLiveOnlyView2);
                listenLiveStatus.setEventHandler(listenLiveOnlyView2);
                this.dataCenter.lambda$put$1("cmd_change_listen_live_status", listenLiveStatus);
                view = listenLiveOnlyView2;
            }
            if ((view instanceof ListenLiveOnlyView) && (listenLiveOnlyView = (ListenLiveOnlyView) view) != null) {
                InterfaceC1558805wl interfaceC1558805wl = this.b;
                if (interfaceC1558805wl != null) {
                    viewUa1 = interfaceC1558805wl.Ua1();
                } else {
                    viewUa1 = null;
                }
                if (viewUa1 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewUa1;
                } else {
                    viewGroup = null;
                }
                InterfaceC1540405tn interfaceC1540405tn2 = this.a;
                if ((interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) || ((interfaceC1540405tn = this.a) != null && interfaceC1540405tn.LP0())) {
                    z = true;
                } else {
                    z = false;
                }
                listenLiveOnlyView.LIZ(viewGroup, z);
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (room = DataCenterExtensionsKt.room(dataCenter3)) != null) {
            iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(room.getId(), false);
        } else {
            iLivePlayerClientCurPlayer = null;
        }
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (!(middlewareRoomContext instanceof RoomContext)) {
            middlewareRoomContext = null;
        }
        if (iLivePlayerClientCurPlayer != null && middlewareRoomContext != null) {
            middlewareRoomContext.Sn1().setValue(AFLambdaS298S0000000_2.get$arr$(64));
            C951570alE c951570alE = middlewareRoomContext.y4;
            KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
            ((InterfaceC1162304Zu) c951570alE.LIZ(middlewareRoomContext, kPropertyArr[93])).setValue(new ALambdaS834S0100000_3(this, 244));
            ((InterfaceC1162304Zu) middlewareRoomContext.x4.LIZ(middlewareRoomContext, kPropertyArr[92])).setValue(AFLambdaS298S0000000_2.get$arr$(65));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (iMessageManager = (IMessageManager) dataCenter4.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.STREAM_CONTROL_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.PULL_STREAM_UPDATE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.PULL_STREAM_CHANGE.getIntType(), this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observe("cmd_video_orientation_changed", this, true);
        }
        MiddlewareRoomContext middlewareRoomContext2 = getMiddlewareRoomContext();
        if ((middlewareRoomContext2 instanceof RoomContext) && middlewareRoomContext2 != null && (interfaceC1702406epNm1 = middlewareRoomContext2.nm1()) != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epNm1, new ALambdaS887S0100000_3(this, 529))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.d);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        String key;
        C079R c079r;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1631824572 && key.equals("cmd_video_orientation_changed") && (c079r = (C079R) kVData.getData(null)) != null) {
            uh(c079r);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof C1871207El) {
            Jg(((C1871207El) iMessage).LJIILJJIL());
        } else if (iMessage instanceof PullStreamUpdateMessage) {
            AudienceVideoResolutionManager.LJII((BaseLiveMessage) iMessage, getContext());
        } else {
            if (!(iMessage instanceof PullStreamChangeMessage)) {
                return;
            }
            Ig((PullStreamChangeMessage) iMessage);
        }
    }

    public void uh(C079R event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.c = event.LIZIZ;
        C1640606Nt.e.getClass();
        C1640606Nt c1640606NtLIZ = C1532905sa.LIZ();
        if (c1640606NtLIZ != null) {
            c1640606NtLIZ.al1().setValue(Integer.valueOf(this.c));
        }
    }

    public void Jg(String str) {
        Room room;
        boolean zQj0;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            zQj0 = interfaceC1540405tn.Qj0();
        } else {
            zQj0 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStreamControlMessage controlMessage: ");
        sb.append(str);
        sb.append(", mRoom: ");
        sb.append(room);
        sb.append(", mIsViewValid: ");
        sb.append(zQj0);
        ALogger.d("PlayerCompositeWidget", StringBuilderCache.release(sb));
        if (zQj0 && room != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                C062L c062l = (C062L) GsonHelper.get().fromJson(str, C062L.class);
                String str2 = c062l.LIZ;
                if (str2 != null && Kg(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleStreamControlMessage filterRequired: ");
                    sb2.append(c062l.LIZLLL);
                    sb2.append(", random: ");
                    sb2.append(c062l.LJI);
                    ALogger.d("PlayerCompositeWidget", StringBuilderCache.release(sb2));
                    if (c062l.LIZLLL) {
                        long j = c062l.LJI;
                        if (j > 0) {
                            ((InterfaceC1419010mvA) Single.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(this, str, 9), 312), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(370), 312));
                            return;
                        } else {
                            th(str);
                            return;
                        }
                    }
                    Lg(str, c062l);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleStreamControlMessage no need handle controlParams: ");
                sb3.append(c062l);
                ALogger.e("PlayerCompositeWidget", StringBuilderCache.release(sb3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.pl.PlayerCompositeWidget", "hstr1con10me", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("handleStreamControlMessage e: ");
                sb4.append(e);
                ALogger.e("PlayerCompositeWidget", StringBuilderCache.release(sb4));
            }
        }
    }

    public final void th(String str) {
        Room room;
        boolean zQj0;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            zQj0 = interfaceC1540405tn.Qj0();
        } else {
            zQj0 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestStreamControl mRoom : ");
        sb.append(room);
        sb.append(", controlParams: ");
        sb.append(str);
        sb.append(", mIsViewValid: ");
        sb.append(zQj0);
        ALogger.d("PlayerCompositeWidget", StringBuilderCache.release(sb));
        if (zQj0 && room != null && !TextUtils.isEmpty(str)) {
            C1713006gX.LIZLLL().getClass();
            Observable<C941030aUE<C1531405sL>> observableRequestStreamControl = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).requestStreamControl(Long.valueOf(room.getId()), Long.valueOf(room.getStreamId()), str);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableRequestStreamControl.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 530), 312), RxUtil.LIZIZ);
        }
    }
}
