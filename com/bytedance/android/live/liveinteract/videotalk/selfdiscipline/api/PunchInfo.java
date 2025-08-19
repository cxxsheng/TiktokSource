package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2449809c5;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IPunchInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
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
public final class PunchInfo extends FlexModelBase<IPunchInfo> implements IPunchInfo, InterfaceC2508409lX, C07WH {
    public static final C2449809c5 Companion = new Object() { // from class: X.09c5
    };
    public static final InterfaceC21248117ym<PunchInfo> META;
    public static final InterfaceC21252217zR meta_punch_duration;
    public static final InterfaceC21252217zR meta_punch_status;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_user_id;

    @IgnoreProtoFieldCheck
    @SerializedName("punch_duration")
    public long punchDurationTarget;

    @IgnoreProtoFieldCheck
    @SerializedName("punch_status")
    public int punchStatus;

    @IgnoreProtoFieldCheck
    @SerializedName("start_time")
    public long startTime;

    @IgnoreProtoFieldCheck
    @SerializedName("user_id")
    public long userId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PunchInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPunchInfo
    public long getPunchDurationTarget() {
        return ((Long) getDataNode().get(meta_punch_duration, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPunchInfo
    public int getPunchStatus() {
        return ((Integer) getDataNode().get(meta_punch_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPunchInfo
    public long getStartTime() {
        return ((Long) getDataNode().get(meta_start_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPunchInfo
    public long getUserId() {
        return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
    }

    public void setPunchDurationTarget(long j) {
        getDataNode().set(meta_punch_duration, Long.valueOf(j));
    }

    public void setPunchStatus(int i) {
        getDataNode().set(meta_punch_status, Integer.valueOf(i));
    }

    public void setStartTime(long j) {
        getDataNode().set(meta_start_time, Long.valueOf(j));
    }

    public void setUserId(long j) {
        getDataNode().set(meta_user_id, Long.valueOf(j));
    }

    public PunchInfo() {
        super(IPunchInfo.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09c5] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 2, c0a2z, null);
        meta_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("punch_status", 3, C260330A2a.LIZJ, null);
        meta_punch_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("punch_duration", 4, c0a2z, null);
        meta_punch_duration = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PunchInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.PunchInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(PunchInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
