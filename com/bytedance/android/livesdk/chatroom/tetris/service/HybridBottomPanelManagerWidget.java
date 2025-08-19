package com.bytedance.android.livesdk.chatroom.tetris.service;

import X.AbstractC1443570nYm;
import X.C04YG;
import X.C06HI;
import X.C1140604Rl;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1712806gV;
import X.C1713406gb;
import X.C1715706gy;
import X.C1870507Ee;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class HybridBottomPanelManagerWidget extends LiveWidget implements OnMessageListener {
    public HybridDialog a;
    public IMessageManager b;
    public IRoomEventHub c;
    public final AObjectS143S0100000_3 d = new AObjectS143S0100000_3(this, 81);
    public final C1712806gV e = new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06gV
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
        public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
            String value;
            MutableLiveData<String> seiUpdate;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            IRoomEventHub iRoomEventHub = this.a.c;
            if (iRoomEventHub == null || (seiUpdate = iRoomEventHub.getSeiUpdate()) == null || (value = seiUpdate.getValue()) == null) {
                value = "";
            }
            jSONObject.put("data", value);
            return jSONObject;
        }
    };
    public final float f = 0.75f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int Ig() {
        Integer numValueOf;
        int contentViewHeight;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        int iIntValue = 0;
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLJJIJIIJIL()) {
            return (int) (UIUtils.getScreenHeight(this.context) * this.f);
        }
        if (!(this.context instanceof Activity)) {
            return 0;
        }
        if (PadConfigUtils.LIZLLL()) {
            WidgetInfo widgetInfo = getWidgetInfo(C06HI.class);
            if (widgetInfo != null) {
                contentViewHeight = widgetInfo.getContentViewHeight();
            } else {
                contentViewHeight = 0;
            }
            numValueOf = Integer.valueOf(contentViewHeight - C1621630sBy.LIZJ(38.0f));
        } else {
            WidgetInfo widgetInfo2 = getWidgetInfo(C1140604Rl.class);
            if (widgetInfo2 != null) {
                numValueOf = Integer.valueOf(widgetInfo2.getContentViewHeight());
            }
            return ((int) C1621630sBy.LJJIJ(iIntValue)) + 1;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        return ((int) C1621630sBy.LJJIJ(iIntValue)) + 1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<Unit> interfaceC1702406epBn1;
        Maybe<AbstractC1443570nYm<Unit>> maybeLIZIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        super.onCreate();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.Q.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[33])) != null) {
            interfaceC1162304Zu.setValue(Long.valueOf(Ig()));
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epBn1 = roomContextLIZLLL2.Bn1()) != null && (maybeLIZIZ = interfaceC1702406epBn1.LIZIZ()) != null) {
            maybeLIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 431), 233));
        }
        registerRxBus(C1713406gb.class, new AConsumerS91S0100000_3(this, 231));
        registerRxBus(C1715706gy.class, new AConsumerS91S0100000_3(this, 232));
        ALogger.i("VsBottomPanelManagerWidget", "onCreate");
    }

    public final void k11(long j) {
        ((InterfaceC1419010mvA) Single.just(new JSONObject()).observeOn(Schedulers.io()).map(new AFunctionS439S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 7), 17)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 430), 233));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        boolean zIsShowing;
        HybridDialog hybridDialog;
        Dialog dialog;
        Dialog dialog2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage-");
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",show=");
        HybridDialog hybridDialog2 = this.a;
        if (hybridDialog2 != null && (dialog2 = hybridDialog2.getDialog()) != null) {
            zIsShowing = dialog2.isShowing();
        } else {
            zIsShowing = false;
        }
        sb.append(zIsShowing);
        ALogger.i("VsBottomPanelManagerWidget", StringBuilderCache.release(sb));
        if (iMessage != null && (hybridDialog = this.a) != null && (dialog = hybridDialog.getDialog()) != null && dialog.isShowing() && (iMessage instanceof C1870507Ee)) {
            ((InterfaceC1419010mvA) Single.just(((C1870507Ee) iMessage).getExtra()).observeOn(Schedulers.io()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(232), 17)).map(new AFunctionS439S0100000_3(new Function1<String, JSONObject>() { // from class: com.bytedance.android.livesdk.chatroom.tetris.service.HybridBottomPanelManagerWidget$onVsPanelMessage$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ JSONObject invoke(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "refresh");
                    jSONObject.put("data", str);
                    return jSONObject;
                }
            }, 17)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 432), 233));
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
