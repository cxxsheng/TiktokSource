package com.bytedance.android.live.broadcastgame.api.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C261090A4y;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.GroupProperty")
/* loaded from: classes51.dex */
public final class GroupProperty implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("name")
    public String a;

    @SerializedName("capacity")
    public long b;

    @SerializedName("after_live_desc_link_url")
    public String c;

    @SerializedName("before_live_desc")
    public String d;

    @SerializedName("group_id")
    public long e;

    @SerializedName("selector")
    public C261090A4y f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GroupProperty() {
        this("", 0L, "", "", 0L, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("capacity", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("after_live_desc_link_url", 4, c260390A2g, null), new C21247917yk("group_id", 3, c0a2z, null), c21247917yk, new C21247917yk("selector", 6, new C21247617yh("webcast.api.stamp.GroupProperty.Selector"), AFLambdaS301S0000000_5.get$arr$(450)), new C21247917yk("before_live_desc", 5, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupProperty.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GroupProperty");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GroupProperty.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupProperty(ProtoReader reader) {
        this("", 0L, "", "", 0L, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public GroupProperty(String name, long j, String afterLiveDescLinkUrl, String beforeLiveDesc, long j2, C261090A4y c261090A4y) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(afterLiveDescLinkUrl, "afterLiveDescLinkUrl");
        Intrinsics.checkNotNullParameter(beforeLiveDesc, "beforeLiveDesc");
        this.a = name;
        this.b = j;
        this.c = afterLiveDescLinkUrl;
        this.d = beforeLiveDesc;
        this.e = j2;
        this.f = c261090A4y;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
