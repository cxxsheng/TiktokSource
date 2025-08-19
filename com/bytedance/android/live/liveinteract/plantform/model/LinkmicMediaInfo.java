package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0AAN;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicMediaInfo extends FlexModelBase<ILinkmicMediaInfoBridge> implements ILinkmicMediaInfoBridge, InterfaceC2508409lX, C07WH {
    public static final C0AAN Companion = new C0AAN();
    public static final InterfaceC21248117ym<LinkmicMediaInfo> META;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;

    @SerializedName("linkmic_id_str")
    public final String linkMicIdStr;

    @SerializedName("live_core_ext_info")
    public final String liveCoreExtInfo;

    @SerializedName("multi_live_core_info")
    public final IMultiLiveCoreInfoBridge multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfoBridge> multiLiveCoreInfoDelegate;

    @SerializedName("multi_rtc_info")
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;

    @SerializedName("rtc_ext_info")
    public final String rtcExtInfo;

    public static final Type meta_multi_live_core_info$_anonymous_$0() {
        return C21247217yd.LIZJ(IMultiLiveCoreInfoBridge.class);
    }

    public static final Type meta_multi_rtc_info$_anonymous_() {
        return C21247217yd.LIZJ(IMultiRtcInfoBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public String getLinkMicIdStr() {
        return (String) getDataNode().get(meta_linkmic_id_str, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public String getLiveCoreExtInfo() {
        return (String) getDataNode().get(meta_live_core_ext_info, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    public String getRtcExtInfo() {
        return (String) getDataNode().get(meta_rtc_ext_info, "");
    }

    public LinkmicMediaInfo() {
        super(ILinkmicMediaInfoBridge.class);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_rtc_info, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_live_core_info, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtc_ext_info ");
        sb.append(getRtcExtInfo());
        sb.append(" live_core_ext_info ");
        sb.append(getLiveCoreExtInfo());
        return StringBuilderCache.release(sb);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id_str", 2, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_rtc_info", 4, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(90));
        meta_multi_rtc_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("multi_live_core_info", 5, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(92));
        meta_multi_live_core_info = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicMediaInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicMediaInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkmicMediaInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicMediaInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_rtc_info, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_live_core_info, null);
        getDataNode().initWith(reader, META);
    }
}
