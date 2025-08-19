package com.bytedance.android.gamecp.live_impl.message;

import X.AbstractC2572609vt;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2440809ad;
import X.C2440909ae;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractionPlayRealNameAuthMessage")
/* loaded from: classes51.dex */
public final class InteractionPlayRealNameAuthMessage extends AbstractC2572609vt implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName(Scene.SCENE_SERVICE)
    public long a;

    @SerializedName("client_key")
    public String b;

    @SerializedName("two_element_agreement")
    public C2440909ae c;

    @SerializedName("event_param")
    public C2440809ad d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 6008;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_GAME_PROMOTE;
    }

    public InteractionPlayRealNameAuthMessage() {
        this.b = "";
        this.c = new C2440909ae("", "");
        this.d = new C2440809ad("", "");
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("client_key", 3, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("two_element_agreement", 4, new C21247617yh("webcast.im.TwoElementAgreement"), AFLambdaS301S0000000_5.get$arr$(146));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(144)), new C21247917yk("event_param", 5, new C21247617yh("webcast.im.InteractionPlayAuthEventParam"), AFLambdaS301S0000000_5.get$arr$(145)), c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionPlayRealNameAuthMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractionPlayRealNameAuthMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        f = new C21247717yi(InteractionPlayRealNameAuthMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractionPlayRealNameAuthMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = new C2440909ae("", "");
        this.d = new C2440809ad("", "");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
