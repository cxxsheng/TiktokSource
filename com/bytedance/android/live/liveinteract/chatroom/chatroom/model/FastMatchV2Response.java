package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2558809tf;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class FastMatchV2Response implements InterfaceC2508409lX {
    public static final C2558809tf Companion = new Object() { // from class: X.09tf
    };
    public static final InterfaceC21248117ym<FastMatchV2Response> META;
    public static final InterfaceC21252217zR meta_req_id;
    public static final InterfaceC21252217zR meta_result_item;
    public transient FlexDataNode dataNode;

    @SerializedName("req_id")
    public String requestId;

    @SerializedName("result_item")
    public List<FastMatchV2ResultItem> resultItem;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastMatchV2Response(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.resultItem == null) {
            this.resultItem = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public FastMatchV2Response() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tf] */
    static {
        C21247917yk c21247917yk = new C21247917yk("result_item", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.FastMatchV2ResultItem")), AFLambdaS301S0000000_5.get$arr$(572));
        meta_result_item = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("req_id", 2, C260390A2g.LIZJ, null);
        meta_req_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FastMatchV2Response.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.FastMatchV2Response.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(FastMatchV2Response.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
