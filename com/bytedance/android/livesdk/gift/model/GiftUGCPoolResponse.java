package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GiftUGCPoolResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("gifts")
    public List<? extends IGift> b;

    @SerializedName("pool")
    public List<? extends IGift> c;

    @SerializedName("top_gift_ids")
    public List<Long> d;

    @SerializedName("dislike_gift_ids")
    public List<Long> e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftUGCPoolResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public GiftUGCPoolResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("gifts", 1, new C1607280rop(new C21247617yh("webcast.data.GiftStruct")), AFLambdaS301S0000000_5.get$arr$(1034));
        C21247917yk c21247917yk2 = new C21247917yk("pool", 2, new C1607280rop(new C21247617yh("webcast.data.GiftStruct")), AFLambdaS301S0000000_5.get$arr$(1035));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("top_gift_ids", 3, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk4 = new C21247917yk("dislike_gift_ids", 4, new C1607280rop(c0a2z), null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftUGCPoolResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftUGCPoolResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(GiftUGCPoolResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
