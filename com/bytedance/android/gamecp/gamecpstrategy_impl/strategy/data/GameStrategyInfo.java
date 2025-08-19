package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data;

import X.C1607280rop;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameStrategyInfo")
/* loaded from: classes51.dex */
public final class GameStrategyInfo implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("feed_items")
    public List<GameFeedItem> a;

    @SerializedName("tabs")
    public List<GameFeedTabInfo> b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameStrategyInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public GameStrategyInfo() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("tabs", 2, new C1607280rop(new C21247617yh("webcast.data.GameFeedTabInfo")), AFLambdaS301S0000000_5.get$arr$(91)), new C21247917yk("feed_items", 1, new C1607280rop(new C21247617yh("webcast.data.GameFeedItem")), AFLambdaS301S0000000_5.get$arr$(90))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameStrategyInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameStrategyInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GameStrategyInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
