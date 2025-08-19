package com.bytedance.android.livesdk.interactivity.api.quickcomment;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class FixedChatSyncData implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("hint")
    public String a;

    @SerializedName("fast_chat_info")
    public FastChatInfo b;

    @SerializedName("fixed_chat_info")
    public FixedChatInfo c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixedChatSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public FixedChatSyncData() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("fixed_chat_info", 3, new C21247617yh("webcast.im.FixedChatInfo"), AFLambdaS330S0000000_32.get$arr$(307)), new C21247917yk("hint", 1, C260390A2g.LIZJ, null), new C21247917yk("fast_chat_info", 2, new C21247617yh("webcast.im.FastChatInfo"), AFLambdaS330S0000000_32.get$arr$(306))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FixedChatSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FixedChatSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(FixedChatSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
