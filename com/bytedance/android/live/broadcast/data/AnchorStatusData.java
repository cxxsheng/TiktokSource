package com.bytedance.android.live.broadcast.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2430309Xm;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RealtimeStatusCenterResp.Data")
/* loaded from: classes51.dex */
public final class AnchorStatusData implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("tab_list")
    public List<C2430309Xm> b;

    @SerializedName("suggest_list")
    public List<RealtimeSuggest> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorStatusData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public AnchorStatusData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("suggest_list", 2, new C1607280rop(new C21247617yh("webcast.api.room.RealtimeSuggest")), AFLambdaS301S0000000_5.get$arr$(434)), new C21247917yk("tab_list", 1, new C1607280rop(new C21247617yh("webcast.api.room.RealtimeStatusCenterResp.Tab")), AFLambdaS299S0000000_3.get$arr$(5))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorStatusData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RealtimeStatusCenterResp.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(AnchorStatusData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("展示的是 AnchorStatusData 的原始数据 \n");
        List<C2430309Xm> list = this.b;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            for (C2430309Xm c2430309Xm : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tab 内容是 ");
                sb.append(c2430309Xm);
                stringBuffer.append(StringBuilderCache.release(sb));
            }
        }
        List<RealtimeSuggest> list2 = this.c;
        if (list2 != null && !list2.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("建议是 ");
            List<RealtimeSuggest> list3 = this.c;
            Intrinsics.checkNotNull(list3);
            sb2.append(list3.get(0));
            stringBuffer.append(StringBuilderCache.release(sb2));
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
