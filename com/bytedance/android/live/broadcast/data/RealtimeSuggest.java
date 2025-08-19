package com.bytedance.android.live.broadcast.data;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RealtimeSuggest")
/* loaded from: classes51.dex */
public final class RealtimeSuggest implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public String b;

    @SerializedName("text")
    public String c;

    @SerializedName("schema_url")
    public String d;

    @SerializedName("duration")
    public Long e;

    @SerializedName("icon")
    public ImageModel f;

    @SerializedName("panel_icon")
    public ImageModel g;

    @SerializedName("params")
    public Map<String, String> h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealtimeSuggest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public RealtimeSuggest() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id-");
        sb.append(this.b);
        sb.append("     text");
        sb.append(this.c);
        sb.append("     schemaUrl-");
        sb.append(this.d);
        sb.append("     icon-");
        sb.append(this.f);
        sb.append("     ");
        return StringBuilderCache.release(sb);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("duration", 6, C260330A2a.LIZJ, null), new C21247917yk("icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(435)), new C21247917yk("schema_url", 3, c260390A2g, null), new C21247917yk("panel_icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(436)), c21247917yk, c21247917yk2, new C21247917yk("params", 9, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RealtimeSuggest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RealtimeSuggest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(RealtimeSuggest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
