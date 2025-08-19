package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressPageItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MidiSkinList implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("midi_skins")
    public final List<MidiSkinDressPageItem> a;
    public final transient ReflectiveFlexDataNode b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MidiSkinList) && Intrinsics.areEqual(this.a, ((MidiSkinList) obj).a);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        List<MidiSkinDressPageItem> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidiSkinList(midiSkins=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MidiSkinDressPageItem> getMidiSkins() {
        return this.a;
    }

    public MidiSkinList() {
        this((List<MidiSkinDressPageItem>) null);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("midi_skins", 1, new C1607280rop(new C21247617yh("webcast.data.MidiSkinDressPageItem")), AFLambdaS301S0000000_5.get$arr$(519))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MidiSkinList.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetDressPageListResponse.MidiSkinList");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(MidiSkinList.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public MidiSkinList(List<MidiSkinDressPageItem> list) {
        this.a = list;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MidiSkinList(ProtoReader reader) {
        this((List<MidiSkinDressPageItem>) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
