package com.bytedance.android.live.broadcast.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2538409qN;
import X.C260360A2d;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.ShowFastMatchEntryResponse.ResponseData")
/* loaded from: classes51.dex */
public final class ShowFastMatchEntryResult implements InterfaceC2508409lX {
    public static final C2538409qN Companion = new Object() { // from class: X.09qN
    };
    public static final InterfaceC21248117ym<ShowFastMatchEntryResult> META;
    public static final InterfaceC21252217zR meta_show_entry;
    public transient FlexDataNode dataNode;

    @SerializedName("show_entry")
    public boolean showEntry;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowFastMatchEntryResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ShowFastMatchEntryResult() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09qN] */
    static {
        C21247917yk c21247917yk = new C21247917yk("show_entry", 1, C260360A2d.LIZJ, null);
        meta_show_entry = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShowFastMatchEntryResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ShowFastMatchEntryResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ShowFastMatchEntryResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
