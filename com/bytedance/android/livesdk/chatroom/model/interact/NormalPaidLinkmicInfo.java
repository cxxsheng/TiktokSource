package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2592309z4;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class NormalPaidLinkmicInfo extends FlexModelBase<INormalPaidLinkmicInfo> implements INormalPaidLinkmicInfo, InterfaceC2508409lX, C07WH {
    public static final C2592309z4 Companion = new Object() { // from class: X.09z4
    };
    public static final InterfaceC21248117ym<NormalPaidLinkmicInfo> META;
    public static final InterfaceC21252217zR meta_add_price_multiple;
    public static final InterfaceC21252217zR meta_add_price_strategy;
    public static final InterfaceC21252217zR meta_add_price_value;
    public static final InterfaceC21252217zR meta_limited_time;
    public static final InterfaceC21252217zR meta_paid_count;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("add_price_multiple")
    public long addPriceMultiple;

    @SerializedName("add_price_strategy")
    public int addPriceStrategy;

    @SerializedName("add_price_value")
    public long addPriceValue;

    @SerializedName("limited_time")
    public long limitedTime;

    @SerializedName("paid_count")
    public long paidCount;

    @SerializedName("status")
    public long status;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPaidLinkmicInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public long getAddPriceMultiple() {
        return ((Long) getDataNode().get(meta_add_price_multiple, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public long getAddPriceValue() {
        return ((Long) getDataNode().get(meta_add_price_value, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public long getLimitedTime() {
        return ((Long) getDataNode().get(meta_limited_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public long getPaidCount() {
        return ((Long) getDataNode().get(meta_paid_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public long getStatus() {
        Integer num = (Integer) getDataNode().get(meta_status, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    public void setAddPriceMultiple(long j) {
        getDataNode().set(meta_add_price_multiple, Long.valueOf(j));
    }

    public void setAddPriceStrategy(int i) {
        getDataNode().set(meta_add_price_strategy, Integer.valueOf(i));
    }

    public void setAddPriceValue(long j) {
        getDataNode().set(meta_add_price_value, Long.valueOf(j));
    }

    public void setLimitedTime(long j) {
        getDataNode().set(meta_limited_time, Long.valueOf(j));
    }

    public void setPaidCount(long j) {
        getDataNode().set(meta_paid_count, Long.valueOf(j));
    }

    public void setStatus(long j) {
        getDataNode().set(meta_status, Integer.valueOf((int) j));
    }

    public NormalPaidLinkmicInfo() {
        super(INormalPaidLinkmicInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo
    public int getAddPriceStrategy() {
        return ((Integer) getDataNode().get(meta_add_price_strategy, Integer.valueOf(NormalPaidLinkmicAddPriceStrategy.Unkown.ordinal()))).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09z4] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 3, c260330A2a, null);
        meta_status = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("paid_count", 1, c0a2z, null);
        meta_paid_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("limited_time", 2, c0a2z, null);
        meta_limited_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("add_price_strategy", 4, c260330A2a, null);
        meta_add_price_strategy = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("add_price_value", 5, c0a2z, null);
        meta_add_price_value = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("add_price_multiple", 6, c0a2z, null);
        meta_add_price_multiple = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NormalPaidLinkmicInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.NormalPaidLinkmicInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(NormalPaidLinkmicInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
