package com.bytedance.android.livesdk.chatroom.appointment;

import X.C04SI;
import X.C04YG;
import X.C09V0;
import X.C1430760nE7;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.AppointmentInfoMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AppointmentAnchorWidget extends LiveWidget implements OnMessageListener {
    public final CompositeDisposable a = new CompositeDisposable();
    public TextView b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37c8;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onDestroy();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS887S0100000_3(this, 192));
        }
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String ownerUserIdString;
        long createTime;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        super.onCreate();
        this.b = (TextView) findViewById(R.id._11e_res_0x7f0ab611);
        AppointmentApi appointmentApi = (AppointmentApi) LiveClient.get().getService(AppointmentApi.class);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            createTime = value.getCreateTime();
        } else {
            createTime = 0;
        }
        Observable<C1430760nE7<SubscribeCountData, Extra>> observableQuerySubscribeCount = appointmentApi.querySubscribeCount(ownerUserIdString, createTime);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableQuerySubscribeCount.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 193), 94), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 194), 94)), this.a);
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL3.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS887S0100000_3(this, 191));
        }
        C04SI.LIZ(true, true);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Long lValueOf;
        if (iMessage instanceof AppointmentInfoMessage) {
            C09V0 c09v0 = ((AppointmentInfoMessage) iMessage).a;
            if (c09v0 != null) {
                lValueOf = Long.valueOf(c09v0.b);
            } else {
                lValueOf = null;
            }
            Ig(lValueOf);
        }
    }

    public final void Ig(Long l) {
        String strValueOf;
        if (l != null) {
            long jLongValue = l.longValue();
            TextView textView = this.b;
            if (textView != null) {
                if (jLongValue > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    long j = 10000;
                    if (jLongValue % j == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(jLongValue / j);
                        sb.append((char) 19975);
                        strValueOf = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jLongValue / 10000)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb2.append(str);
                        sb2.append((char) 19975);
                        strValueOf = StringBuilderCache.release(sb2);
                    }
                } else {
                    strValueOf = String.valueOf(jLongValue);
                }
                textView.setText(strValueOf);
            }
        }
    }
}
