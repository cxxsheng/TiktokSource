package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C09YB;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.OrderSingItemV2")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class OrderSingItemV2 extends FlexModelBase<IOrderSingItemV2> implements IOrderSingItemV2, InterfaceC2508409lX, C07WH {
    public static final C09YB Companion = new C09YB();
    public static final InterfaceC21248117ym<OrderSingItemV2> META;
    public static final InterfaceC21252217zR meta_gift_diamond_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_sender;
    public static final InterfaceC21252217zR meta_gift_type;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_microphone_type;
    public static final InterfaceC21252217zR meta_order_sing_gift_icon;
    public static final InterfaceC21252217zR meta_order_user;

    @SerializedName("gift_diamond_count")
    public long giftDiamondCount;

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("gift_sender")
    public User giftSender;
    public NullableCachedModelProperty<User> giftSenderDelegate;

    @SerializedName("gift_type")
    public Integer giftType;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("microphone_type")
    public int microphoneType;

    @SerializedName("order_sing_gift_icon")
    public final ImageModel orderSingGiftIcon;
    public NullableCachedModelProperty<ImageModel> orderSingGiftIconDelegate;

    @SerializedName("order_user")
    public User orderUser;
    public NullableCachedModelProperty<User> orderUserDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public long getGiftDiamondCount() {
        return ((Long) getDataNode().get(meta_gift_diamond_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public long getGiftId() {
        return ((Long) getDataNode().get(meta_gift_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public User getGiftSender() {
        return this.giftSenderDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public Integer getGiftType() {
        return (Integer) getDataNode().get(meta_gift_type, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public String getItemId() {
        return (String) getDataNode().get(meta_item_id, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public int getMicrophoneType() {
        return ((Integer) getDataNode().get(meta_microphone_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public ImageModel getOrderSingGiftIcon() {
        return this.orderSingGiftIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public User getOrderUser() {
        return this.orderUserDelegate.getValue();
    }

    public void setGiftDiamondCount(long j) {
        getDataNode().set(meta_gift_diamond_count, Long.valueOf(j));
    }

    public void setGiftId(long j) {
        getDataNode().set(meta_gift_id, Long.valueOf(j));
    }

    public void setGiftSender(User user) {
        this.giftSenderDelegate.setValue(user);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingItemV2
    public void setGiftType(Integer num) {
        getDataNode().set(meta_gift_type, num);
    }

    public void setItemId(String str) {
        getDataNode().set(meta_item_id, str);
    }

    public void setMicrophoneType(int i) {
        getDataNode().set(meta_microphone_type, Integer.valueOf(i));
    }

    public void setOrderUser(User user) {
        this.orderUserDelegate.setValue(user);
    }

    public OrderSingItemV2() {
        super(IOrderSingItemV2.class);
        this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
        this.giftSenderDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_gift_sender, null);
        this.orderSingGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_sing_gift_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("order_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(949));
        meta_order_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_sender", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(947));
        meta_gift_sender = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("item_id", 3, C260390A2g.LIZJ, null);
        meta_item_id = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("microphone_type", 4, c260330A2a, null);
        meta_microphone_type = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("gift_id", 5, c0a2z, null);
        meta_gift_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gift_diamond_count", 6, c0a2z, null);
        meta_gift_diamond_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("order_sing_gift_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(948));
        meta_order_sing_gift_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gift_type", 8, c260330A2a, null);
        meta_gift_type = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk8, c21247917yk2, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSingItemV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OrderSingItemV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(OrderSingItemV2.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSingItemV2(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
        this.giftSenderDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_gift_sender, null);
        this.orderSingGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_sing_gift_icon, null);
        getDataNode().initWith(reader, META);
    }
}
