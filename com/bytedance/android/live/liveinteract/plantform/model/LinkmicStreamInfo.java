package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AAQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class LinkmicStreamInfo extends FlexModelBase<ILinkmicStreamInfo> implements ILinkmicStreamInfo, InterfaceC2508409lX {
    public static final C0AAQ Companion = new C0AAQ();
    public static final InterfaceC21248117ym<LinkmicStreamInfo> META;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    public final LinkmicStreamInfo copy(String str, String str2) {
        return new LinkmicStreamInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkmicStreamInfo)) {
            return false;
        }
        LinkmicStreamInfo linkmicStreamInfo = (LinkmicStreamInfo) obj;
        return Intrinsics.areEqual(this.liveCoreExtInfo, linkmicStreamInfo.liveCoreExtInfo) && Intrinsics.areEqual(this.rtcExtInfo, linkmicStreamInfo.rtcExtInfo);
    }

    public int hashCode() {
        String str = this.liveCoreExtInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rtcExtInfo;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicStreamInfo(liveCoreExtInfo=");
        sb.append(this.liveCoreExtInfo);
        sb.append(", rtcExtInfo=");
        sb.append(this.rtcExtInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    public LinkmicStreamInfo() {
        this("", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_core_ext_info", 1, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicStreamInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicStreamInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicStreamInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo
    public void setLiveCoreExtInfo(String str) {
        this.liveCoreExtInfo = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo
    public void setRtcExtInfo(String str) {
        this.rtcExtInfo = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicStreamInfo(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public LinkmicStreamInfo(String str, String str2) {
        super(ILinkmicStreamInfo.class);
        this.liveCoreExtInfo = str;
        this.rtcExtInfo = str2;
    }
}
