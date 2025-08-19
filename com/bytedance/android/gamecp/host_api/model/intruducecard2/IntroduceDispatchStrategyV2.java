package com.bytedance.android.gamecp.host_api.model.intruducecard2;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.IntroduceDispatchStrategy")
/* loaded from: classes51.dex */
public final class IntroduceDispatchStrategyV2 implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("max_retry_times")
    public final Integer a;

    @SerializedName("min_random_ms")
    public final Integer b;

    @SerializedName("strategy_type")
    public final Integer c;

    @SerializedName("max_random_ms")
    public final Integer d;
    public final transient ReflectiveFlexDataNode e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntroduceDispatchStrategyV2)) {
            return false;
        }
        IntroduceDispatchStrategyV2 introduceDispatchStrategyV2 = (IntroduceDispatchStrategyV2) obj;
        return Intrinsics.areEqual(this.a, introduceDispatchStrategyV2.a) && Intrinsics.areEqual(this.b, introduceDispatchStrategyV2.b) && Intrinsics.areEqual(this.c, introduceDispatchStrategyV2.c) && Intrinsics.areEqual(this.d, introduceDispatchStrategyV2.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntroduceDispatchStrategyV2(maxRetryTimes=");
        sb.append(this.a);
        sb.append(", minRandom=");
        sb.append(this.b);
        sb.append(", strategyType=");
        sb.append(this.c);
        sb.append(", maxRandom=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.d;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public final Integer LIZJ() {
        return this.b;
    }

    public final Integer LIZLLL() {
        return this.c;
    }

    public IntroduceDispatchStrategyV2() {
        this(0, 0, 0, 0);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("strategy_type", 1, c260330A2a, null), new C21247917yk("max_retry_times", 2, c260330A2a, null), new C21247917yk("min_random_ms", 3, c260330A2a, null), new C21247917yk("max_random_ms", 4, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IntroduceDispatchStrategyV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.IntroduceDispatchStrategy");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(IntroduceDispatchStrategyV2.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntroduceDispatchStrategyV2(ProtoReader reader) {
        this(0, 0, 0, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public IntroduceDispatchStrategyV2(Integer num, Integer num2, Integer num3, Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
