package com.bytedance.android.live.ktv.common.model.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetDressPageListResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("tag_list")
    public final TagList a;

    @SerializedName("midi_skin_list")
    public final MidiSkinList b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetDressPageListResponse)) {
            return false;
        }
        GetDressPageListResponse getDressPageListResponse = (GetDressPageListResponse) obj;
        return Intrinsics.areEqual(this.a, getDressPageListResponse.a) && Intrinsics.areEqual(this.b, getDressPageListResponse.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        TagList tagList = this.a;
        int iHashCode = (tagList == null ? 0 : tagList.hashCode()) * 31;
        MidiSkinList midiSkinList = this.b;
        return iHashCode + (midiSkinList != null ? midiSkinList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetDressPageListResponse(tagList=");
        sb.append(this.a);
        sb.append(", midiSkinList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MidiSkinList getMidiSkinList() {
        return this.b;
    }

    public final TagList getTagList() {
        return this.a;
    }

    public GetDressPageListResponse() {
        this(null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("tag_list", 1, new C21247617yh("webcast.api.ktv_profit.GetDressPageListResponse.TagList"), AFLambdaS301S0000000_5.get$arr$(490)), new C21247917yk("midi_skin_list", 2, new C21247617yh("webcast.api.ktv_profit.GetDressPageListResponse.MidiSkinList"), AFLambdaS301S0000000_5.get$arr$(489))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetDressPageListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetDressPageListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GetDressPageListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetDressPageListResponse(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public GetDressPageListResponse(TagList tagList, MidiSkinList midiSkinList) {
        this.a = tagList;
        this.b = midiSkinList;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
