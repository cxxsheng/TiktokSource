package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261030A4s;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicMediaInfoForEnterRoom extends FlexModelBase<ILinkMediaInfoForEnterRoom> implements ILinkMediaInfoForEnterRoom, InterfaceC2508409lX, C07WH {
    public static final C261030A4s Companion = new C261030A4s();
    public static final InterfaceC21248117ym<LinkmicMediaInfoForEnterRoom> META;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;

    @SerializedName("linkmic_id_str")
    public String linkMicIdStr;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicMediaInfoForEnterRoom(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public String getLinkMicIdStr() {
        return (String) getDataNode().get(meta_linkmic_id_str, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public String getLiveCoreExtInfo() {
        return (String) getDataNode().get(meta_live_core_ext_info, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public String getRtcExtInfo() {
        return (String) getDataNode().get(meta_rtc_ext_info, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public void setLinkMicIdStr(String str) {
        getDataNode().set(meta_linkmic_id_str, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public void setLiveCoreExtInfo(String str) {
        getDataNode().set(meta_live_core_ext_info, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom
    public void setRtcExtInfo(String str) {
        getDataNode().set(meta_rtc_ext_info, str);
    }

    public LinkmicMediaInfoForEnterRoom() {
        super(ILinkMediaInfoForEnterRoom.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("linkmic_id_str", 1, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicMediaInfoForEnterRoom.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicMediaInfoForEnterRoom");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicMediaInfoForEnterRoom.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
