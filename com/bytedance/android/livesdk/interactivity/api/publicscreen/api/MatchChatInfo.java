package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class MatchChatInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("main_group_icon")
    public IImageModel a;

    @SerializedName("main_group_background")
    public IImageModel b;

    @SerializedName("guest_group_icon")
    public IImageModel c;

    @SerializedName("guest_group_background")
    public IImageModel d;

    @SerializedName("aggregate_icon")
    public List<? extends IImageModel> e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchChatInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public MatchChatInfo() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("main_group_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(278));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("aggregate_icon", 5, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS330S0000000_32.get$arr$(274)), new C21247917yk("main_group_background", 2, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(277)), new C21247917yk("guest_group_background", 4, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(275)), c21247917yk, new C21247917yk("guest_group_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(276))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchChatInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchChatInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(MatchChatInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
