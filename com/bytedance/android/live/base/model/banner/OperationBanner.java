package com.bytedance.android.live.base.model.banner;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C261410A6e;
import X.InterfaceC21248117ym;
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

@ProtoMessage("webcast.api.feed.OperationBanner")
/* loaded from: classes51.dex */
public final class OperationBanner implements InterfaceC2508409lX {
    public static final C261410A6e Companion = new C261410A6e();
    public static final InterfaceC21248117ym<OperationBanner> META;
    public static final InterfaceC21252217zR meta_cards;
    public static final InterfaceC21252217zR meta_total;
    public transient FlexDataNode dataNode;

    @SerializedName("cards")
    public List<OperationCard> operationCards;

    @SerializedName("total")
    public Integer total;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationBanner(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.operationCards == null) {
            this.operationCards = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public OperationBanner() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("cards", 1, new C1607280rop(new C21247617yh("webcast.api.feed.OperationCard")), AFLambdaS301S0000000_5.get$arr$(170));
        meta_cards = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("total", 2, C260330A2a.LIZJ, null);
        meta_total = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperationBanner.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.OperationBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(OperationBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
