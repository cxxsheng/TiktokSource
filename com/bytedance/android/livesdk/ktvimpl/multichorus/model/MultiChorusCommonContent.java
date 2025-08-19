package com.bytedance.android.livesdk.ktvimpl.multichorus.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MultiChorusCommonContent implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_id")
    public long b;

    @SerializedName("user_open_id")
    public String c;

    @SerializedName("multi_chorus_info")
    public MultiChorusInfo d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final MultiChorusInfo getMultiChorusInfo() {
        return this.d;
    }

    public MultiChorusCommonContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("multi_chorus_info", 2, new C21247617yh("webcast.data.MultiChorusInfo"), AFLambdaS301S0000000_5.get$arr$(1161)), new C21247917yk("user_id", 1, C0A2Z.LIZJ, null), new C21247917yk("user_open_id", 5000, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChorusCommonContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChorusCommonContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(MultiChorusCommonContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChorusCommonContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
