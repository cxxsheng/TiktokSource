package com.bytedance.android.goldboxentrance.api;

import X.C0AHL;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2467809ez;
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
public final class EntranceResult implements InterfaceC2508409lX {
    public static final C0AHL Companion = new Object() { // from class: X.0AHL
    };
    public static final InterfaceC21248117ym<EntranceResult> META;
    public static final InterfaceC21252217zR meta_alien_rules;
    public static final InterfaceC21252217zR meta_items;
    public static final InterfaceC21252217zR meta_url;

    @SerializedName("alien_rules")
    public List<C2467809ez> alienRules;
    public transient FlexDataNode dataNode;

    @SerializedName("items")
    public List<TreasureTouchItem> items;

    @SerializedName("url")
    public String url;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EntranceResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.items == null) {
            this.items = new ArrayList();
        }
        if (this.alienRules == null) {
            this.alienRules = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public EntranceResult() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AHL] */
    static {
        C21247917yk c21247917yk = new C21247917yk("url", 3, C260390A2g.LIZJ, null);
        meta_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("items", 2, new C1607280rop(new C21247617yh("webcast.api.growth.taskcenter.EntranceResponse.TreasureTouchItem")), AFLambdaS301S0000000_5.get$arr$(158));
        meta_items = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("alien_rules", 4, new C1607280rop(new C21247617yh("webcast.api.growth.taskcenter.TreasureAlienRule")), AFLambdaS301S0000000_5.get$arr$(157));
        meta_alien_rules = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EntranceResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.growth.taskcenter.EntranceResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(EntranceResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
