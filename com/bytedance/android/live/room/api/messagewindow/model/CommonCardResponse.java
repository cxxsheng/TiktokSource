package com.bytedance.android.live.room.api.messagewindow.model;

import X.C0AE7;
import X.C0AE9;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BizPinArea;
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
public final class CommonCardResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("data")
    public Data a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonCardResponse(ProtoReader reader) {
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

    public static final class Data implements InterfaceC2508409lX {
        public static final C21247717yi e;

        @SerializedName("bottom_right_card_area")
        public List<C0AE9> a;

        @SerializedName("biz_pin_area")
        public List<BizPinArea> b;

        @SerializedName("common_card_area")
        public List<C0AE7> c;
        public final transient ReflectiveFlexDataNode d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.d = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
            if (this.a == null) {
                this.a = new ArrayList();
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (this.c == null) {
                this.c = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.d;
        }

        public Data() {
            this.d = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("biz_pin_area", 2, new C1607280rop(new C21247617yh("webcast.data.BizPinArea")), AFLambdaS301S0000000_5.get$arr$(679)), new C21247917yk("bottom_right_card_area", 1, new C1607280rop(new C21247617yh("webcast.data.BottomRightCardArea")), AFLambdaS301S0000000_5.get$arr$(680)), new C21247917yk("common_card_area", 3, new C1607280rop(new C21247617yh("webcast.data.CommonCardArea")), AFLambdaS301S0000000_5.get$arr$(681))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Data.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CommonCardResponseData");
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
    }

    public CommonCardResponse() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("data", 1, new C21247617yh("webcast.api.room.CommonCardResponseData"), AFLambdaS301S0000000_5.get$arr$(678))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommonCardResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CommonCardResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(CommonCardResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
