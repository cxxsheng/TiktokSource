package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1579700r6L;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class ChannelInfo implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("channel_info")
    public C1579700r6L b;

    @SerializedName("create_tips")
    public IText c;

    @SerializedName("guide_toast")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChannelInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("guide_toast", 3, C260390A2g.LIZJ, null), new C21247917yk("channel_info", 1, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS330S0000000_32.get$arr$(235)), new C21247917yk("create_tips", 2, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(236))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.SecretChatResponse.ChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ChannelInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
