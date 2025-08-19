package com.bytedance.android.live.openplatform.impl.miniappcommon.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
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

@ProtoMessage("webcast.api.stamp.GetShelfInfoResponse.Data")
/* loaded from: classes25.dex */
public final class GetShelfInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("shelf_info")
    public final ShelfInfo a;

    @SerializedName("disable_entrance")
    public final boolean b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetShelfInfoResponse)) {
            return false;
        }
        GetShelfInfoResponse getShelfInfoResponse = (GetShelfInfoResponse) obj;
        return Intrinsics.areEqual(this.a, getShelfInfoResponse.a) && this.b == getShelfInfoResponse.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        ShelfInfo shelfInfo = this.a;
        return ((shelfInfo == null ? 0 : shelfInfo.hashCode()) * 31) + (this.b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetShelfInfoResponse(shelfInfo=");
        sb.append(this.a);
        sb.append(", disableEntrance=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GetShelfInfoResponse() {
        this(null, false);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("disable_entrance", 2, C260360A2d.LIZJ, null), new C21247917yk("shelf_info", 1, new C21247617yh("webcast.data.ShelfInfo"), AFLambdaS328S0000000_30.get$arr$(356))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetShelfInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GetShelfInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GetShelfInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetShelfInfoResponse(ProtoReader reader) {
        this(null, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public GetShelfInfoResponse(ShelfInfo shelfInfo, boolean z) {
        this.a = shelfInfo;
        this.b = z;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
