package com.bytedance.android.live.liveinteract.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578009wl;
import X.C2592109z2;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ChorusInfo extends FlexModelBase<IChorusInfo> implements IChorusInfo, InterfaceC2508409lX, C07WH {
    public static final C2592109z2 Companion = new C2592109z2();
    public static final InterfaceC21248117ym<ChorusInfo> META;
    public static final InterfaceC21252217zR meta_chorus_id;
    public static final InterfaceC21252217zR meta_finish_time;
    public static final InterfaceC21252217zR meta_lead_singer_id;
    public static final InterfaceC21252217zR meta_lead_singer_open_id;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("chorus_id")
    public long chorusId;

    @SerializedName("finish_time")
    public long finishTime;

    @IgnoreProtoFieldCheck
    @SerializedName("lead_singer_id")
    public long leadSingerId;

    @IgnoreProtoFieldCheck
    @SerializedName("lead_singer_open_id")
    public String leadSingerOpenId;

    @SerializedName("start_time")
    public long startTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.model.IChorusInfo
    public long getChorusId() {
        return ((Long) getDataNode().get(meta_chorus_id, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.model.IChorusInfo
    public long getFinishTime() {
        return ((Long) getDataNode().get(meta_finish_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.model.IChorusInfo
    public long getLeadSingerId() {
        return ((Long) getDataNode().get(meta_lead_singer_id, 0L)).longValue();
    }

    public final String getLeadSingerOpenId() {
        return (String) getDataNode().get(meta_lead_singer_open_id, "");
    }

    @Override // com.bytedance.android.live.liveinteract.model.IChorusInfo
    public long getStartTime() {
        return ((Long) getDataNode().get(meta_start_time, 0L)).longValue();
    }

    public void setChorusId(long j) {
        getDataNode().set(meta_chorus_id, Long.valueOf(j));
    }

    public void setFinishTime(long j) {
        getDataNode().set(meta_finish_time, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.model.IChorusInfo
    public void setLeadSingerId(long j) {
        getDataNode().set(meta_lead_singer_id, Long.valueOf(j));
    }

    public final void setLeadSingerOpenId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_lead_singer_open_id, str);
    }

    public void setStartTime(long j) {
        getDataNode().set(meta_start_time, Long.valueOf(j));
    }

    public ChorusInfo() {
        super(IChorusInfo.class);
    }

    public final String getLeadSingerIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(getLeadSingerId()), getLeadSingerOpenId());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("chorus_id", 1, c0a2z, null);
        meta_chorus_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("lead_singer_id", 2, c0a2z, null);
        meta_lead_singer_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("lead_singer_open_id", 5000, C260390A2g.LIZJ, null);
        meta_lead_singer_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 3, c0a2z, null);
        meta_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("finish_time", 4, c0a2z, null);
        meta_finish_time = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(ChorusInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLeadSingerIdString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C2578009wl.LIZIZ(value, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.live.liveinteract.model.ChorusInfo$leadSingerIdString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((ChorusInfo) this.receiver).getLeadSingerId());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ChorusInfo) this.receiver).setLeadSingerId(((Number) obj).longValue());
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.live.liveinteract.model.ChorusInfo$leadSingerIdString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ChorusInfo) this.receiver).getLeadSingerOpenId();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ChorusInfo) this.receiver).setLeadSingerOpenId((String) obj);
            }
        });
    }
}
