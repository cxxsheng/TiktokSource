package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2533709pc;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MCUContent extends FlexModelBase<IMCUContent> implements IMCUContent, InterfaceC2508409lX, C07WH {
    public static final C2533709pc Companion = new C2533709pc();
    public static final InterfaceC21248117ym<MCUContent> META;
    public static final InterfaceC21252217zR meta_current_stream_id;
    public static final InterfaceC21252217zR meta_rivals_stream_id;

    @SerializedName("current_stream_id")
    public String currentStreamId;

    @SerializedName("rivals_stream_id")
    public String rivalsStreamId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MCUContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMCUContent
    public String getCurrentStreamId() {
        return (String) getDataNode().get(meta_current_stream_id, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMCUContent
    public String getRivalsStreamId() {
        return (String) getDataNode().get(meta_rivals_stream_id, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMCUContent
    public void setCurrentStreamId(String str) {
        getDataNode().set(meta_current_stream_id, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMCUContent
    public void setRivalsStreamId(String str) {
        getDataNode().set(meta_rivals_stream_id, str);
    }

    public MCUContent() {
        super(IMCUContent.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MCUContent(currentStreamId=");
        sb.append(getCurrentStreamId());
        sb.append(", rivalsStreamId=");
        sb.append(getRivalsStreamId());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("current_stream_id", 1, c260390A2g, null);
        meta_current_stream_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rivals_stream_id", 2, c260390A2g, null);
        meta_rivals_stream_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MCUContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MCUContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MCUContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
