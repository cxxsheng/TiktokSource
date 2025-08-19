package com.bytedance.android.livesdk.interactivity.api.barrage.data;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CarnivalDanmakuItem implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("content_color")
    public String b;

    @SerializedName("font_size")
    public long c;

    @SerializedName("background")
    public IFlexImageStruct d;

    @SerializedName("background_hight")
    public long e;

    @SerializedName("background_width")
    public long f;

    @SerializedName("use_rate")
    public long g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarnivalDanmakuItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public CarnivalDanmakuItem() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("content_color", 1, C260390A2g.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("font_size", 6, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("background", 2, new C21247617yh("webcast.im.FlexImageStruct"), AFLambdaS301S0000000_5.get$arr$(1068));
        C21247917yk c21247917yk4 = new C21247917yk("background_hight", 3, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("background_width", 4, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("use_rate", 5, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CarnivalDanmakuItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GeneralCarnivalMessage.CarnivalDanmakuItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(CarnivalDanmakuItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
