package com.bytedance.android.livesdk.castscreen.castscreenapi.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2516309mo;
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

@ProtoMessage("webcast.api.room.PushPcOpenLiveMessageResponse")
/* loaded from: classes51.dex */
public final class PushPcOpenLiveMessageResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("data")
    public Data b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PushPcOpenLiveMessageResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @ProtoMessage("webcast.api.room.PushPcOpenLiveMessageResponse.Data")
    public static final class Data implements InterfaceC2508409lX {
        public static final C21247717yi c;

        @SerializedName("push_res")
        public C2516309mo a;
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
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("push_res", 1, new C21247617yh("webcast.api.room.PushResInfo"), AFLambdaS301S0000000_5.get$arr$(703))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Data.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PushPcOpenLiveMessageResponse.Data");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(Data.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public PushPcOpenLiveMessageResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("data", 1, new C21247617yh("webcast.api.room.PushPcOpenLiveMessageResponse.Data"), AFLambdaS301S0000000_5.get$arr$(702))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PushPcOpenLiveMessageResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PushPcOpenLiveMessageResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(PushPcOpenLiveMessageResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
