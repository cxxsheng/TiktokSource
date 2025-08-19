package com.bytedance.android.livesdk.interactivity.api.comment.data;

import X.C1579850r6a;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class InputPanelComponentSyncData implements InterfaceC2508409lX {
    public static final C1579850r6a Companion = new Object() { // from class: X.0r6a
    };
    public static final InterfaceC21248117ym<InputPanelComponentSyncData> META;
    public static final InterfaceC21252217zR meta_data;

    @SerializedName("data")
    public List<PanelComponentItem> data;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputPanelComponentSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.data == null) {
            this.data = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public InputPanelComponentSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0r6a] */
    static {
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C1607280rop(new C21247617yh("webcast.im.PanelComponentItem")), AFLambdaS330S0000000_32.get$arr$(241));
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InputPanelComponentSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InputPanelComponentSyncData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(InputPanelComponentSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
