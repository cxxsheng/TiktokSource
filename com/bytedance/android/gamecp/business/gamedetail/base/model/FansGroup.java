package com.bytedance.android.gamecp.business.gamedetail.base.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.FansGroup")
/* loaded from: classes51.dex */
public final class FansGroup implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("name")
    public String a;

    @SerializedName("avatar_uri")
    public String b;

    @SerializedName("notice")
    public String c;

    @SerializedName("member_count")
    public long d;

    @SerializedName("group_id")
    public String e;

    @SerializedName("owner_uid")
    public long f;

    @SerializedName("apply_status")
    public int g;

    @SerializedName("entry_limit")
    public EntryLimit h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public FansGroup() {
        this.b = "";
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("avatar_uri", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("notice", 3, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_id", 5, c260390A2g, null), new C21247917yk("owner_uid", 8, c0a2z, null), c21247917yk, new C21247917yk("apply_status", 6, C260330A2a.LIZJ, null), c21247917yk2, new C21247917yk("member_count", 4, c0a2z, null), new C21247917yk("entry_limit", 7, new C21247617yh("webcast.gamecp.api.EntryLimit"), AFLambdaS301S0000000_5.get$arr$(64)), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FansGroup.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.FansGroup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(FansGroup.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FansGroup(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
