package com.bytedance.android.livesdk.interactivity.publicscreen.panel.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2582509xU;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChatOptionResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_id")
    public Long b;

    @SerializedName("option_success")
    public Integer c;

    @SerializedName("version")
    public Long d;

    @SerializedName("status")
    public C2582509xU e;

    @SerializedName("toast")
    public String f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChatOptionResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 0L;
        this.c = 0;
        this.d = 0L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 5, C260390A2g.LIZJ, null), new C21247917yk("option_success", 2, C260330A2a.LIZJ, null), new C21247917yk("msg_id", 1, c0a2z, null), new C21247917yk("version", 4, c0a2z, null), new C21247917yk("status", 3, new C21247617yh("webcast.data.ChatOptionPanelStatus"), AFLambdaS301S0000000_5.get$arr$(1119))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChatOptionResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.ChatOptionResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(ChatOptionResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatOptionResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 0L;
        this.c = 0;
        this.d = 0L;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
