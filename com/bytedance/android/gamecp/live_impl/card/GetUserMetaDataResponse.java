package com.bytedance.android.gamecp.live_impl.card;

import X.C09WB;
import X.C09YQ;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetUserRoomMetaResponse.Data")
/* loaded from: classes51.dex */
public final class GetUserMetaDataResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("user_introduce_card_status")
    public final C09WB a;

    @SerializedName("user_gift_status")
    public final List<C09YQ> b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public GetUserMetaDataResponse() {
        this.a = new C09WB();
        this.b = new ArrayList();
        this.c = new ReflectiveFlexDataNode(this);
    }

    public final Map<String, C09YQ> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int size = this.b.size() - 1; -1 < size; size--) {
            C09YQ c09yq = this.b.get(size);
            String str = c09yq.b;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put(str, c09yq);
        }
        return linkedHashMap;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_gift_status", 2, new C1607280rop(new C21247617yh("webcast.gamecp.api.UserGiftStatus")), AFLambdaS301S0000000_5.get$arr$(131)), new C21247917yk("user_introduce_card_status", 1, new C21247617yh("webcast.gamecp.api.UserIntroduceCardStatus"), AFLambdaS301S0000000_5.get$arr$(132))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetUserMetaDataResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetUserRoomMetaResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GetUserMetaDataResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetUserMetaDataResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new C09WB();
        this.b = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
