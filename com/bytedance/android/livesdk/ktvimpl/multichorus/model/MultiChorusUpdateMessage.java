package com.bytedance.android.livesdk.ktvimpl.multichorus.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class MultiChorusUpdateMessage implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("start_sing_multi_chorus_content")
    public StartSingMultiChorusContent c;

    @SerializedName("join_multi_chorus_content")
    public JoinMultiChorusContent d;

    @SerializedName("leave_multi_chorus_content")
    public LeaveMultiChorusContent e;

    @SerializedName("finish_multi_chorus_content")
    public FinishMultiChorusContent f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChorusUpdateMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final FinishMultiChorusContent getFinishMultiChorusContent() {
        return this.f;
    }

    public final JoinMultiChorusContent getJoinMultiChorusContent() {
        return this.d;
    }

    public final LeaveMultiChorusContent getLeaveMultiChorusContent() {
        return this.e;
    }

    public final StartSingMultiChorusContent getStartSingMultiChorusContent() {
        return this.c;
    }

    public final int getUpdateType() {
        return this.b;
    }

    public MultiChorusUpdateMessage() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("start_sing_multi_chorus_content", 2, new C21247617yh("webcast.data.StartSingMultiChorusContent"), AFLambdaS301S0000000_5.get$arr$(1165));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("finish_multi_chorus_content", 5, new C21247617yh("webcast.data.FinishMultiChorusContent"), AFLambdaS301S0000000_5.get$arr$(1162)), new C21247917yk("join_multi_chorus_content", 3, new C21247617yh("webcast.data.JoinMultiChorusContent"), AFLambdaS301S0000000_5.get$arr$(1163)), c21247917yk2, c21247917yk, new C21247917yk("leave_multi_chorus_content", 4, new C21247617yh("webcast.data.LeaveMultiChorusContent"), AFLambdaS301S0000000_5.get$arr$(1164))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChorusUpdateMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChorusUpdateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(MultiChorusUpdateMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
