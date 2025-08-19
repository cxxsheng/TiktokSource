package com.bytedance.android.livesdk.castscreen.castscreenapi.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2516309mo;
import X.C2517009mv;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RelatedPcDevicesResponse")
/* loaded from: classes51.dex */
public final class RelatedPcDevicesData implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("data")
    public Data b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RelatedPcDevicesData(ProtoReader reader) {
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

    public RelatedPcDevicesData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    @ProtoMessage("webcast.api.room.RelatedPcDevicesResponse.Data")
    public static final class Data implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("is_only_one_pushed")
        public Long b;

        @SerializedName("push_res")
        public C2516309mo c;

        @SerializedName("device_list")
        public List<C2517009mv> d;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public Data() {
            this.a = new ReflectiveFlexDataNode(this);
            this.b = 0L;
            this.d = CollectionsKt__CollectionsKt.emptyList();
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("device_list", 3, new C1607280rop(new C21247617yh("webcast.api.room.PcDeviceInfo")), AFLambdaS301S0000000_5.get$arr$(705)), new C21247917yk("push_res", 2, new C21247617yh("webcast.api.room.PushResInfo"), AFLambdaS301S0000000_5.get$arr$(706)), new C21247917yk("is_only_one_pushed", 1, C0A2Z.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Data.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RelatedPcDevicesResponse.Data");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(Data.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            this.b = 0L;
            this.d = CollectionsKt__CollectionsKt.emptyList();
            reflectiveFlexDataNode.initWith(reader, e);
            if (this.d == null) {
                this.d = new ArrayList();
            }
        }
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("data", 1, new C21247617yh("webcast.api.room.RelatedPcDevicesResponse.Data"), AFLambdaS301S0000000_5.get$arr$(704))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RelatedPcDevicesData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RelatedPcDevicesResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(RelatedPcDevicesData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
