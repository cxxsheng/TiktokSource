package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2H;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IAddPriceSteps;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AddPriceSteps extends FlexModelBase<IAddPriceSteps> implements IAddPriceSteps, InterfaceC2508409lX {
    public static final C0A2H Companion = new Object() { // from class: X.0A2H
    };
    public static final InterfaceC21248117ym<AddPriceSteps> META;
    public static final InterfaceC21252217zR meta_left_closed_interval;
    public static final InterfaceC21252217zR meta_right_closed_interval;
    public static final InterfaceC21252217zR meta_step;

    @SerializedName("left_closed_interval")
    public final long leftClosedInterval;

    @SerializedName("right_closed_interval")
    public final long rightClosedInterval;

    @SerializedName("step")
    public final long step;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.leftClosedInterval), Long.valueOf(this.rightClosedInterval), Long.valueOf(this.step)};
    }

    public final AddPriceSteps copy(long j, long j2, long j3) {
        return new AddPriceSteps(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AddPriceSteps) {
            return CheckNpe.checkEqual(((AddPriceSteps) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AddPriceSteps:%s,%s,%s", getObjects());
    }

    public final long getLeftClosedInterval() {
        return this.leftClosedInterval;
    }

    public final long getRightClosedInterval() {
        return this.rightClosedInterval;
    }

    public final long getStep() {
        return this.step;
    }

    public AddPriceSteps() {
        this(0L, 0L, 0L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2H] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("left_closed_interval", 1, c0a2z, null);
        meta_left_closed_interval = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("right_closed_interval", 2, c0a2z, null);
        meta_right_closed_interval = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("step", 3, c0a2z, null);
        meta_step = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AddPriceSteps.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLinkmicOptionalStep");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AddPriceSteps.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddPriceSteps(ProtoReader reader) {
        this(0L, 0L, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public AddPriceSteps(long j, long j2, long j3) {
        super(IAddPriceSteps.class);
        this.leftClosedInterval = j;
        this.rightClosedInterval = j2;
        this.step = j3;
    }
}
