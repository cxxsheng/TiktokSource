package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.GetMicroAppOpenInfoResponse.Data")
/* loaded from: classes25.dex */
public final class GetMicroAppOpenInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("preset_card_list")
    public final PresetCardList a;
    public final transient ReflectiveFlexDataNode b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetMicroAppOpenInfoResponse) && Intrinsics.areEqual(this.a, ((GetMicroAppOpenInfoResponse) obj).a);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        PresetCardList presetCardList = this.a;
        if (presetCardList == null) {
            return 0;
        }
        return presetCardList.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetMicroAppOpenInfoResponse(presetCardList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PresetCardList LIZ() {
        return this.a;
    }

    public GetMicroAppOpenInfoResponse() {
        this((PresetCardList) null);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("preset_card_list", 1, new C21247617yh("webcast.api.stamp.PresetCardList"), AFLambdaS328S0000000_30.get$arr$(326))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetMicroAppOpenInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GetMicroAppOpenInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(GetMicroAppOpenInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public GetMicroAppOpenInfoResponse(PresetCardList presetCardList) {
        this.a = presetCardList;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetMicroAppOpenInfoResponse(ProtoReader reader) {
        this((PresetCardList) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
