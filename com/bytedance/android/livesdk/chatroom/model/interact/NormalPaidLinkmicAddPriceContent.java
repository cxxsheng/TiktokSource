package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596209zh;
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
public final class NormalPaidLinkmicAddPriceContent extends FlexModelBase<INormalPaidLinkmicAddPriceContent> implements INormalPaidLinkmicAddPriceContent, InterfaceC2508409lX, C07WH {
    public static final C2596209zh Companion = new C2596209zh();
    public static final InterfaceC21248117ym<NormalPaidLinkmicAddPriceContent> META;
    public static final InterfaceC21252217zR meta_add_price_strategy;
    public static final InterfaceC21252217zR meta_custom_add_price_value;

    @SerializedName("add_price_strategy")
    public int addPriceStrategy;

    @SerializedName("custom_add_price_value")
    public long customAddPriceValue;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPaidLinkmicAddPriceContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicAddPriceContent
    public long getCustomAddPriceValue() {
        return ((Long) getDataNode().get(meta_custom_add_price_value, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicAddPriceContent
    public void setAddPriceStrategy(int i) {
        getDataNode().set(meta_add_price_strategy, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicAddPriceContent
    public void setCustomAddPriceValue(long j) {
        getDataNode().set(meta_custom_add_price_value, Long.valueOf(j));
    }

    public NormalPaidLinkmicAddPriceContent() {
        super(INormalPaidLinkmicAddPriceContent.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicAddPriceContent
    public int getAddPriceStrategy() {
        return ((Integer) getDataNode().get(meta_add_price_strategy, Integer.valueOf(NormalPaidLinkmicAddPriceStrategy.Unkown.ordinal()))).intValue();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("add_price_strategy", 1, C260330A2a.LIZJ, null);
        meta_add_price_strategy = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("custom_add_price_value", 2, C0A2Z.LIZJ, null);
        meta_custom_add_price_value = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NormalPaidLinkmicAddPriceContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.NormalPaidLinkmicAddPriceContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(NormalPaidLinkmicAddPriceContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
