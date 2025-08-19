package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C09XL;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.CurrentOrderSingItemV2")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CurrentOrderSingItemV2 extends FlexModelBase<ICurrentOrderSingItemV2> implements ICurrentOrderSingItemV2, InterfaceC2508409lX, C07WH {
    public static final C09XL Companion = new C09XL();
    public static final InterfaceC21248117ym<CurrentOrderSingItemV2> META;
    public static final InterfaceC21252217zR meta_current_sing_item;
    public static final InterfaceC21252217zR meta_microphone_task_data;

    @SerializedName("current_sing_item")
    public OrderSingItemV2 currentSingItem;
    public NullableCachedModelProperty<OrderSingItemV2> currentSingItemDelegate;

    @SerializedName("microphone_task_data")
    public MicrophoneTaskDataV2 microphoneTaskData;
    public NullableCachedModelProperty<MicrophoneTaskDataV2> microphoneTaskDataDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ICurrentOrderSingItemV2
    public OrderSingItemV2 getCurrentSingItem() {
        return this.currentSingItemDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ICurrentOrderSingItemV2
    public MicrophoneTaskDataV2 getMicrophoneTaskData() {
        return this.microphoneTaskDataDelegate.getValue();
    }

    public void setCurrentSingItem(OrderSingItemV2 orderSingItemV2) {
        this.currentSingItemDelegate.setValue(orderSingItemV2);
    }

    public void setMicrophoneTaskData(MicrophoneTaskDataV2 microphoneTaskDataV2) {
        this.microphoneTaskDataDelegate.setValue(microphoneTaskDataV2);
    }

    public CurrentOrderSingItemV2() {
        super(ICurrentOrderSingItemV2.class);
        this.currentSingItemDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_current_sing_item, null);
        this.microphoneTaskDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_microphone_task_data, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("current_sing_item", 1, new C21247617yh("webcast.data.OrderSingItemV2"), AFLambdaS301S0000000_5.get$arr$(881));
        meta_current_sing_item = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("microphone_task_data", 2, new C21247617yh("webcast.data.MicrophoneTaskDataV2"), AFLambdaS301S0000000_5.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        meta_microphone_task_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CurrentOrderSingItemV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CurrentOrderSingItemV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(CurrentOrderSingItemV2.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CurrentOrderSingItemV2(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.currentSingItemDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_current_sing_item, null);
        this.microphoneTaskDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_microphone_task_data, null);
        getDataNode().initWith(reader, META);
    }
}
