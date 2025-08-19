package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameFeedTabInfo")
/* loaded from: classes51.dex */
public final class GameFeedTabInfo implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("id")
    public String a;

    @SerializedName("name")
    public String b;

    @SerializedName("selected")
    public Boolean c;

    @SerializedName("channel_id")
    public String d;

    @SerializedName("child_tabs")
    public List<GameFeedTabInfo> e;

    @SerializedName("hide_child_tab")
    public Boolean f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GameFeedTabInfo() {
        this.a = "";
        this.b = "";
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = "";
        this.f = bool;
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("selected", 3, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("channel_id", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("child_tabs", 5, new C1607280rop(new C21247617yh("webcast.data.GameFeedTabInfo")), AFLambdaS301S0000000_5.get$arr$(89));
        C21247917yk c21247917yk6 = new C21247917yk("hide_child_tab", 6, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameFeedTabInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameFeedTabInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GameFeedTabInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameFeedTabInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = "";
        this.f = bool;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }
}
