package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1607300ror;
import X.C1619360s8J;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.NFAPattern")
/* loaded from: classes27.dex */
public final class NfaPattern implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("name")
    public String b;

    @SerializedName("key_word_type")
    public int c;

    @SerializedName("condition")
    public C1619360s8J d;

    @SerializedName("within_time")
    public int e;

    @SerializedName("within_type")
    public String f;

    @SerializedName("times")
    public int g;

    @SerializedName("event_names")
    public List<String> h;

    @SerializedName("param_infos")
    public Map<String, EventParamInfoList> i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public NfaPattern() {
        this.a = new ReflectiveFlexDataNode(this);
        this.f = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("key_word_type", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("condition", 3, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(105));
        C21247917yk c21247917yk4 = new C21247917yk("within_time", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("within_type", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("times", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("event_names", 7, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk8 = new C21247917yk("param_infos", 8, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.EventParamInfoList")), AFLambdaS330S0000000_32.get$arr$(106));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NfaPattern.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.NFAPattern");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(NfaPattern.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NfaPattern(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.f = "";
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.h == null) {
            this.h = new ArrayList();
        }
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
    }
}
