package com.bytedance.android.live.broadcastgame.api.model;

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

@ProtoMessage("webcast.api.stamp.SearchEntranceResponse.Data")
/* loaded from: classes51.dex */
public final class SearchEntranceResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("cells")
    public List<InteractEntranceCell> a;
    public final transient ReflectiveFlexDataNode b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public SearchEntranceResponse() {
        this(new ArrayList());
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cells", 1, new C1607280rop(new C21247617yh("webcast.api.stamp.InteractEntranceCell")), AFLambdaS301S0000000_5.get$arr$(463))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SearchEntranceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.SearchEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(SearchEntranceResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public SearchEntranceResponse(List<InteractEntranceCell> cells) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        this.a = cells;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchEntranceResponse(ProtoReader reader) {
        this(new ArrayList());
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
