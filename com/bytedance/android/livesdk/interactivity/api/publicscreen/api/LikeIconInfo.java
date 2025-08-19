package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LikeIconInfo implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("icons")
    public List<IImageModel> a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("component_related_icons")
    public Map<Long, LikeIconList> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LikeIconInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public LikeIconInfo() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("component_related_icons", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.LikeIconInfo.IconList")), AFLambdaS301S0000000_5.get$arr$(1094)), new C21247917yk("icons", 1, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(1095))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LikeIconInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LikeIconInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(LikeIconInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
