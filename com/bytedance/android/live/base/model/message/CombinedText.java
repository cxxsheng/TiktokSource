package com.bytedance.android.live.base.model.message;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CombinedText implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("display_items")
    public List<DisplayItem> b;

    @SerializedName("schema_info")
    public SchemaInfo c;

    @SerializedName("combo_info")
    public ComboInfo d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CombinedText(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    public final ComboInfo getComboInfo() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final List<DisplayItem> getDisplayItems() {
        return this.b;
    }

    public final SchemaInfo getSchemaInfo() {
        return this.c;
    }

    public final void setDisplayItems(List<DisplayItem> list) {
        this.b = list;
    }

    public final void setSchemaInfo(SchemaInfo schemaInfo) {
        this.c = schemaInfo;
    }

    public CombinedText() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("combo_info", 11, new C21247617yh("webcast.data.ComboInfo"), AFLambdaS301S0000000_5.get$arr$(ReportExperiment.MASK_REPORT)), new C21247917yk("display_items", 1, new C1607280rop(new C21247617yh("webcast.data.DisplayItem")), AFLambdaS301S0000000_5.get$arr$(241)), new C21247917yk("schema_info", 10, new C21247617yh("webcast.data.SchemaInfo"), AFLambdaS301S0000000_5.get$arr$(242))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CombinedText.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CombinedText");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(CombinedText.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
