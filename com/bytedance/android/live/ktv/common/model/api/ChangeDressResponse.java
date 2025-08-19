package com.bytedance.android.live.ktv.common.model.api;

import X.C0A54;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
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
public final class ChangeDressResponse implements InterfaceC2508409lX {
    public static final C0A54 Companion = new Object() { // from class: X.0A54
    };
    public static final InterfaceC21248117ym<ChangeDressResponse> META;
    public static final InterfaceC21252217zR meta_midi_skin_info;
    public transient FlexDataNode dataNode;

    @SerializedName("midi_skin_info")
    public final MidiSkinDressInfo midiSkinInfo;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final ChangeDressResponse copy(MidiSkinDressInfo midiSkinDressInfo) {
        return new ChangeDressResponse(midiSkinDressInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChangeDressResponse) && Intrinsics.areEqual(this.midiSkinInfo, ((ChangeDressResponse) obj).midiSkinInfo);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        MidiSkinDressInfo midiSkinDressInfo = this.midiSkinInfo;
        if (midiSkinDressInfo == null) {
            return 0;
        }
        return midiSkinDressInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeDressResponse(midiSkinInfo=");
        sb.append(this.midiSkinInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MidiSkinDressInfo getMidiSkinInfo() {
        return this.midiSkinInfo;
    }

    public ChangeDressResponse() {
        this((MidiSkinDressInfo) null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A54] */
    static {
        C21247917yk c21247917yk = new C21247917yk("midi_skin_info", 1, new C21247617yh("webcast.data.MidiSkinDressInfo"), AFLambdaS301S0000000_5.get$arr$(485));
        meta_midi_skin_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChangeDressResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.ChangeDressResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ChangeDressResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public ChangeDressResponse(MidiSkinDressInfo midiSkinDressInfo) {
        this.midiSkinInfo = midiSkinDressInfo;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChangeDressResponse(ProtoReader reader) {
        this((MidiSkinDressInfo) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
