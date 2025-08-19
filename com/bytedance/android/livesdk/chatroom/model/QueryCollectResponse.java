package com.bytedance.android.livesdk.chatroom.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2554109su;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.api.QueryCollectResponse")
/* loaded from: classes51.dex */
public final class QueryCollectResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("data")
    public Data a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueryCollectResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    @ProtoMessage("webcast.gameplay.api.QueryCollectResponse.Data")
    public static final class Data implements InterfaceC2508409lX {
        public static final C21247717yi c;

        @SerializedName("items")
        public List<C2554109su> a;
        public final transient ReflectiveFlexDataNode b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.b = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
            if (this.a == null) {
                this.a = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.b;
        }

        public Data() {
            this.b = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("items", 1, new C1607280rop(new C21247617yh("webcast.gameplay.api.QueryCollectResponse.EntranceItem")), AFLambdaS301S0000000_5.get$arr$(850))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Data.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.QueryCollectResponse.Data");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(Data.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public QueryCollectResponse() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("data", 1, new C21247617yh("webcast.gameplay.api.QueryCollectResponse.Data"), AFLambdaS301S0000000_5.get$arr$(849))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(QueryCollectResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.QueryCollectResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(QueryCollectResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
