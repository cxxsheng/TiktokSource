package com.bytedance.android.live.broadcastgame.opengame.network.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2554509sy;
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

@ProtoMessage("webcast.gameplay.api.QueryUserStatusResponse")
/* loaded from: classes51.dex */
public final class QueryUserStatusResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("data")
    public Data a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueryUserStatusResponse(ProtoReader reader) {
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

    @ProtoMessage("webcast.gameplay.api.QueryUserStatusResponse.Data")
    public static final class Data implements InterfaceC2508409lX {
        public static final C21247717yi c;

        @SerializedName("info")
        public C2554509sy a;
        public final transient ReflectiveFlexDataNode b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(ProtoReader reader) {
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

        public Data() {
            this.b = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("info", 1, new C21247617yh("webcast.gameplay.api.AppletUserInfo"), AFLambdaS301S0000000_5.get$arr$(474))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Data.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.QueryUserStatusResponse.Data");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(Data.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public QueryUserStatusResponse() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("data", 1, new C21247617yh("webcast.gameplay.api.QueryUserStatusResponse.Data"), AFLambdaS301S0000000_5.get$arr$(473))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(QueryUserStatusResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.QueryUserStatusResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(QueryUserStatusResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
