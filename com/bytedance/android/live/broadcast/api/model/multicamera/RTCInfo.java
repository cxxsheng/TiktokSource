package com.bytedance.android.live.broadcast.api.model.multicamera;

import X.C1463860o5V;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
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

@ProtoMessage("webcast.api.room.RTCInfo")
/* loaded from: classes25.dex */
public final class RTCInfo implements InterfaceC2508409lX {
    public static final C1463860o5V Companion = new Object() { // from class: X.0o5V
    };
    public static final InterfaceC21248117ym<RTCInfo> META;
    public static final InterfaceC21252217zR meta_live_core_extra_info;
    public static final InterfaceC21252217zR meta_rtc_extra_info;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("live_core_extra_info")
    public String _liveCoreExtraInfo;

    @SerializedName("rtc_extra_info")
    public String _rtcExtraInfo;

    @SerializedName("user_id")
    public String _userId;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RTCInfo(ProtoReader reader) {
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

    public final String getLiveCoreExtraInfo() {
        return this._liveCoreExtraInfo;
    }

    public final String getRtcExtraInfo() {
        return this._rtcExtraInfo;
    }

    public final String getUserId() {
        return this._userId;
    }

    public final String get_liveCoreExtraInfo() {
        return this._liveCoreExtraInfo;
    }

    public final String get_rtcExtraInfo() {
        return this._rtcExtraInfo;
    }

    public final String get_userId() {
        return this._userId;
    }

    public final void setLiveCoreExtraInfo(String str) {
        this._liveCoreExtraInfo = str;
    }

    public final void setRtcExtraInfo(String str) {
        this._rtcExtraInfo = str;
    }

    public final void setUserId(String str) {
        this._userId = str;
    }

    public final void set_liveCoreExtraInfo(String str) {
        this._liveCoreExtraInfo = str;
    }

    public final void set_rtcExtraInfo(String str) {
        this._rtcExtraInfo = str;
    }

    public final void set_userId(String str) {
        this._userId = str;
    }

    public RTCInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5V] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c260390A2g, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_extra_info", 2, c260390A2g, null);
        meta_rtc_extra_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_core_extra_info", 3, c260390A2g, null);
        meta_live_core_extra_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RTCInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RTCInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RTCInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
