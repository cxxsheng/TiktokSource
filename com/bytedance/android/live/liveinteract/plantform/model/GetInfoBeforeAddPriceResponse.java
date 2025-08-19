package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2K;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicAddPriceStrategy;
import com.bytedance.android.livesdk.multilink.base.model.IGetInfoBeforeAddPriceResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetInfoBeforeAddPriceResponse extends FlexModelBase<IGetInfoBeforeAddPriceResponse> implements IGetInfoBeforeAddPriceResponse, InterfaceC2508409lX {
    public static final C0A2K Companion = new Object() { // from class: X.0A2K
    };
    public static final InterfaceC21248117ym<GetInfoBeforeAddPriceResponse> META;
    public static final InterfaceC21252217zR meta_add_price_multiple;
    public static final InterfaceC21252217zR meta_add_price_steps;
    public static final InterfaceC21252217zR meta_add_price_strategy;
    public static final InterfaceC21252217zR meta_add_price_value;
    public static final InterfaceC21252217zR meta_max_add_price_value;
    public static final InterfaceC21252217zR meta_rank_after_add_price;

    @SerializedName("add_price_multiple")
    public final long addPriceMultiple;

    @SerializedName("add_price_steps")
    public final List<AddPriceSteps> addPriceSteps;

    @SerializedName("add_price_strategy")
    public final int addPriceStrategy;

    @SerializedName("add_price_value")
    public final long addPriceValue;

    @SerializedName("max_add_price_value")
    public final long maxAddPriceValue;

    @SerializedName("rank_after_add_price")
    public final long rankAfterAddPrice;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.addPriceValue), Integer.valueOf(this.addPriceStrategy), Long.valueOf(this.addPriceMultiple), Long.valueOf(this.rankAfterAddPrice), this.addPriceSteps, Long.valueOf(this.maxAddPriceValue)};
    }

    public final GetInfoBeforeAddPriceResponse copy(long j, int i, long j2, long j3, List<AddPriceSteps> addPriceSteps, long j4) {
        Intrinsics.checkNotNullParameter(addPriceSteps, "addPriceSteps");
        return new GetInfoBeforeAddPriceResponse(j, i, j2, j3, addPriceSteps, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetInfoBeforeAddPriceResponse) {
            return CheckNpe.checkEqual(((GetInfoBeforeAddPriceResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GetInfoBeforeAddPriceResponse:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAddPriceMultiple() {
        return this.addPriceMultiple;
    }

    public final List<AddPriceSteps> getAddPriceSteps() {
        return this.addPriceSteps;
    }

    public final int getAddPriceStrategy() {
        return this.addPriceStrategy;
    }

    public final long getAddPriceValue() {
        return this.addPriceValue;
    }

    public final long getMaxAddPriceValue() {
        return this.maxAddPriceValue;
    }

    public final long getRankAfterAddPrice() {
        return this.rankAfterAddPrice;
    }

    public GetInfoBeforeAddPriceResponse() {
        this(0L, NormalPaidLinkmicAddPriceStrategy.Unkown.ordinal(), 0L, 0L, CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2K] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("add_price_value", 1, c0a2z, null);
        meta_add_price_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("add_price_strategy", 2, C260330A2a.LIZJ, null);
        meta_add_price_strategy = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("add_price_multiple", 3, c0a2z, null);
        meta_add_price_multiple = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank_after_add_price", 4, c0a2z, null);
        meta_rank_after_add_price = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("add_price_steps", 5, new C1607280rop(new C21247617yh("webcast.data.PaidLinkmicOptionalStep")), AFLambdaS301S0000000_5.get$arr$(615));
        meta_add_price_steps = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("max_add_price_value", 6, c0a2z, null);
        meta_max_add_price_value = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetInfoBeforeAddPriceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetInfoBeforeAddPriceResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(GetInfoBeforeAddPriceResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetInfoBeforeAddPriceResponse(ProtoReader reader) {
        this(0L, NormalPaidLinkmicAddPriceStrategy.Unkown.ordinal(), 0L, 0L, CollectionsKt__CollectionsKt.emptyList(), 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetInfoBeforeAddPriceResponse(long j, int i, long j2, long j3, List<AddPriceSteps> addPriceSteps, long j4) {
        super(IGetInfoBeforeAddPriceResponse.class);
        Intrinsics.checkNotNullParameter(addPriceSteps, "addPriceSteps");
        this.addPriceValue = j;
        this.addPriceStrategy = i;
        this.addPriceMultiple = j2;
        this.rankAfterAddPrice = j3;
        this.addPriceSteps = addPriceSteps;
        this.maxAddPriceValue = j4;
    }
}
