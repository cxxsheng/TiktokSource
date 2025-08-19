package com.bytedance.android.gamecp.common.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveIntroduceCardItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetGameIntroduceCardResponse.Data")
/* loaded from: classes51.dex */
public final class GetGameIntroduceCardResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("item")
    public GameIntroduceCardItem a;

    @SerializedName("prop_item")
    public GamePropIntroduceCardItem b;

    @SerializedName("card_display_info")
    public IntroduceCardDisplayInfo c;
    public final transient ReflectiveFlexDataNode d;

    @SerializedName("introduce_type")
    public int e;

    @SerializedName("reserve_item")
    public ReserveIntroduceCardItem f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetGameIntroduceCardResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public GetGameIntroduceCardResponse() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("item", 2, new C21247617yh("webcast.gamecp.api.AnchorIntroduceItem"), AFLambdaS301S0000000_5.get$arr$(83));
        C21247917yk c21247917yk2 = new C21247917yk("prop_item", 3, new C21247617yh("webcast.gamecp.api.AnchorIntroducePropItem"), AFLambdaS301S0000000_5.get$arr$(84));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("introduce_type", 1, C260330A2a.LIZJ, null), c21247917yk, new C21247917yk("card_display_info", 5, new C21247617yh("webcast.gamecp.api.IntroduceCardDisplayInfo"), AFLambdaS301S0000000_5.get$arr$(82)), new C21247917yk("reserve_item", 4, new C21247617yh("webcast.gamecp.api.ReserveIntroduceItem"), AFLambdaS301S0000000_5.get$arr$(85)), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetGameIntroduceCardResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetGameIntroduceCardResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GetGameIntroduceCardResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
