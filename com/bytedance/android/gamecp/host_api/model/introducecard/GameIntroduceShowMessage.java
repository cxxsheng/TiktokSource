package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2492409ix;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.intruducecard2.IntroduceDispatchStrategyV2;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GameIntroduceShowMessage")
/* loaded from: classes51.dex */
public final class GameIntroduceShowMessage implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("atmosphere_content")
    public C2492409ix a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("introduce_type")
    public long c;

    @SerializedName("type")
    public Integer mIntroduceMessageType;

    @SerializedName("msg_type")
    public Integer msgType;

    @SerializedName("dispatch_strategy")
    public IntroduceDispatchStrategyV2 strategy;

    @SerializedName("updated_data")
    public String updatedIntroduce;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public GameIntroduceShowMessage() {
        this.mIntroduceMessageType = -1;
        this.msgType = 0;
        this.updatedIntroduce = "";
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("introduce_type", 5, C0A2Z.LIZJ, null), new C21247917yk("updated_data", 4, C260390A2g.LIZJ, null), new C21247917yk("msg_type", 2, c260330A2a, null), c21247917yk, new C21247917yk("atmosphere_content", 11, new C21247617yh("webcast.im.AtmosphereContent"), AFLambdaS301S0000000_5.get$arr$(112)), new C21247917yk("dispatch_strategy", 3, new C21247617yh("webcast.im.IntroduceDispatchStrategy"), AFLambdaS301S0000000_5.get$arr$(113))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameIntroduceShowMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameIntroduceShowMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        d = new C21247717yi(GameIntroduceShowMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameIntroduceShowMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.mIntroduceMessageType = -1;
        this.msgType = 0;
        this.updatedIntroduce = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
