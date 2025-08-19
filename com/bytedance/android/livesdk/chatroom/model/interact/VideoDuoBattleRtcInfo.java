package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2479809gv;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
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

@ProtoMessage("webcast.data.VideoDUOBattleRtcInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VideoDuoBattleRtcInfo extends FlexModelBase<IVideoDuoBattleRtcInfo> implements IVideoDuoBattleRtcInfo, InterfaceC2508409lX, C07WH {
    public static final C2479809gv Companion = new C2479809gv();
    public static final InterfaceC21248117ym<VideoDuoBattleRtcInfo> META;
    public static final InterfaceC21252217zR meta_rtc_info_map;

    @SerializedName("rtc_info_map")
    public Map<Long, String> rtcInfoMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDuoBattleRtcInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoDuoBattleRtcInfo
    public Map<Long, String> getRtcInfoMap() {
        return (Map) getDataNode().get(meta_rtc_info_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoDuoBattleRtcInfo
    public void setRtcInfoMap(Map<Long, String> map) {
        getDataNode().set(meta_rtc_info_map, map);
    }

    public VideoDuoBattleRtcInfo() {
        super(IVideoDuoBattleRtcInfo.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDuoBattleRtcInfo(rtcInfoMap=");
        sb.append(getRtcInfoMap());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("rtc_info_map", 1, new C1607300ror(C0A2Z.LIZJ, C260390A2g.LIZJ), null);
        meta_rtc_info_map = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VideoDuoBattleRtcInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoDUOBattleRtcInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(VideoDuoBattleRtcInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
