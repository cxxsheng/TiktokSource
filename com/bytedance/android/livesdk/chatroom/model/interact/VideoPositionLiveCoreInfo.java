package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2480509h2;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IVideoPositionLiveCoreInfoBridge;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VideoPositionLiveCoreInfo extends FlexModelBase<IVideoPositionLiveCoreInfoBridge> implements IVideoPositionLiveCoreInfoBridge, InterfaceC2508409lX, C07WH {
    public static final C2480509h2 Companion = new C2480509h2();
    public static final InterfaceC21248117ym<VideoPositionLiveCoreInfo> META;
    public static final InterfaceC21252217zR meta_live_core_info_map;

    @SerializedName("live_core_info_map")
    public Map<Long, String> liveCoreInfoMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoPositionLiveCoreInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IVideoPositionLiveCoreInfoBridge
    public Map<Long, String> getLiveCoreInfoMap() {
        return (Map) getDataNode().get(meta_live_core_info_map, new LinkedHashMap());
    }

    public void setLiveCoreInfoMap(Map<Long, String> map) {
        getDataNode().set(meta_live_core_info_map, map);
    }

    public VideoPositionLiveCoreInfo() {
        super(IVideoPositionLiveCoreInfoBridge.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPositionLiveCoreInfo(liveCoreInfoMap=");
        sb.append(getLiveCoreInfoMap());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("live_core_info_map", 1, new C1607300ror(C0A2Z.LIZJ, C260390A2g.LIZJ), null);
        meta_live_core_info_map = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VideoPositionLiveCoreInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoPositionLiveCoreInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(VideoPositionLiveCoreInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
