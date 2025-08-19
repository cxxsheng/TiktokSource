package com.bytedance.android.live.base.model.banner;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261390A6c;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.feed.OperationCard")
/* loaded from: classes51.dex */
public final class OperationCard implements InterfaceC2508409lX {
    public static final C261390A6c Companion = new C261390A6c();
    public static final InterfaceC21248117ym<OperationCard> META;
    public static final InterfaceC21252217zR meta_activity_banner;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_multiple_room;
    public static final InterfaceC21252217zR meta_pos;
    public static final InterfaceC21252217zR meta_single_room;
    public static final InterfaceC21252217zR meta_type;
    public transient FlexDataNode dataNode;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("activity_banner")
    public OperationActivityBanner operationActivityBanner;

    @SerializedName("multiple_room")
    public OperationMultipleRoom operationMultipleRoom;

    @IgnoreProtoFieldCheck
    @SerializedName("single_room")
    public OperationSingleRoom operationSingleRoom;

    @SerializedName("pos")
    public Integer pos;

    @SerializedName("type")
    public Integer type;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public OperationCard() {
        this.type = 0;
        this.idStr = "";
        this.pos = 0;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 2, C260390A2g.LIZJ, null);
        meta_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("activity_banner", 3, new C21247617yh("webcast.api.feed.OperationCard.OperationActivityBanner"), AFLambdaS301S0000000_5.get$arr$(171));
        meta_activity_banner = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("single_room", 4, new C21247617yh("webcast.api.feed.OperationCard.OperationSingleRoom"), AFLambdaS301S0000000_5.get$arr$(173));
        meta_single_room = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("multiple_room", 5, new C21247617yh("webcast.api.feed.OperationCard.OperationMultipleRoom"), AFLambdaS301S0000000_5.get$arr$(172));
        meta_multiple_room = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pos", 6, c260330A2a, null);
        meta_pos = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperationCard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.OperationCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(OperationCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationCard(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = 0;
        this.idStr = "";
        this.pos = 0;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
