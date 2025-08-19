package com.bytedance.android.goldboxentrance.api;

import X.C09W3;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.growth.taskcenter.EntranceResponse.TreasureTouchItem")
/* loaded from: classes51.dex */
public final class TreasureTouchItem implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName(MetaBox.TYPE)
    public TouchPositionMeta a;

    @SerializedName("detail")
    public C09W3 b;

    @SerializedName("biz_extra")
    public Map<String, String> c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TreasureTouchItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public TreasureTouchItem() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(MetaBox.TYPE, 1, new C21247617yh("webcast.data.TouchPositionMeta"), AFLambdaS301S0000000_5.get$arr$(BalanceExecutionNormalLow.ID));
        C21247917yk c21247917yk2 = new C21247917yk("detail", 2, new C21247617yh("webcast.data.TreasureDetail"), AFLambdaS301S0000000_5.get$arr$(159));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk("biz_extra", 3, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TreasureTouchItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.growth.taskcenter.EntranceResponse.TreasureTouchItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(TreasureTouchItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
