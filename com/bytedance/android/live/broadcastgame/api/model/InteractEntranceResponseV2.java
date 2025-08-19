package com.bytedance.android.live.broadcastgame.api.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.InteractEntranceResponse.Data")
/* loaded from: classes51.dex */
public final class InteractEntranceResponseV2 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("entrance_list")
    public List<InteractEntranceCell> a;

    @SerializedName("group_properties")
    public Map<Long, GroupProperty> b;

    @SerializedName("group_order")
    public List<Long> c;

    @SerializedName("tab_order")
    public List<Long> d;

    @SerializedName("no_update")
    public boolean e;

    @SerializedName("hash")
    public String f;

    @SerializedName("selected_group")
    public long g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public InteractEntranceResponseV2() {
        this(new ArrayList(), new LinkedHashMap(), new ArrayList(), new ArrayList(), false, "", 0L);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("entrance_list", 1, new C1607280rop(new C21247617yh("webcast.api.stamp.InteractEntranceCell")), AFLambdaS301S0000000_5.get$arr$(456));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("group_properties", 2, new C1607300ror(c0a2z, new C21247617yh("webcast.api.stamp.GroupProperty")), AFLambdaS301S0000000_5.get$arr$(457));
        C21247917yk c21247917yk3 = new C21247917yk("group_order", 3, new C1607280rop(c0a2z), null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("tab_order", 4, new C1607280rop(c0a2z), null), new C21247917yk("selected_group", 8, c0a2z, null), c21247917yk2, c21247917yk3, c21247917yk, new C21247917yk("no_update", 5, C260360A2d.LIZJ, null), new C21247917yk("hash", 6, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractEntranceResponseV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.InteractEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(InteractEntranceResponseV2.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractEntranceResponseV2(ProtoReader reader) {
        this(new ArrayList(), new LinkedHashMap(), new ArrayList(), new ArrayList(), false, "", 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    public InteractEntranceResponseV2(List<InteractEntranceCell> entranceList, Map<Long, GroupProperty> groupProperty, List<Long> groupOrder, List<Long> tabOrder, boolean z, String hash, long j) {
        Intrinsics.checkNotNullParameter(entranceList, "entranceList");
        Intrinsics.checkNotNullParameter(groupProperty, "groupProperty");
        Intrinsics.checkNotNullParameter(groupOrder, "groupOrder");
        Intrinsics.checkNotNullParameter(tabOrder, "tabOrder");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.a = entranceList;
        this.b = groupProperty;
        this.c = groupOrder;
        this.d = tabOrder;
        this.e = z;
        this.f = hash;
        this.g = j;
        this.h = new ReflectiveFlexDataNode(this);
    }
}
