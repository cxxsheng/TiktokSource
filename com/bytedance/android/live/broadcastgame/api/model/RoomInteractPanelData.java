package com.bytedance.android.live.broadcastgame.api.model;

import X.C09YZ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.api.room.RoomInteractPanelData")
/* loaded from: classes51.dex */
public final class RoomInteractPanelData implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("broadcast_info")
    public C09YZ a;

    @SerializedName("top_area")
    public InteractArea b;

    @SerializedName("game_area")
    public InteractArea c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public RoomInteractPanelData() {
        this(null, null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("top_area", 2, new C21247617yh("webcast.api.room.InteractArea"), AFLambdaS301S0000000_5.get$arr$(462)), new C21247917yk("game_area", 3, new C21247617yh("webcast.api.room.InteractArea"), AFLambdaS301S0000000_5.get$arr$(461)), new C21247917yk("broadcast_info", 1, new C21247617yh("webcast.api.room.BroadcastInfo"), AFLambdaS301S0000000_5.get$arr$(460))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomInteractPanelData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RoomInteractPanelData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(RoomInteractPanelData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomInteractPanelData(ProtoReader reader) {
        this(null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public RoomInteractPanelData(C09YZ c09yz, InteractArea interactArea, InteractArea interactArea2) {
        this.a = c09yz;
        this.b = interactArea;
        this.c = interactArea2;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
