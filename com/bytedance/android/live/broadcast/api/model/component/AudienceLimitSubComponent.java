package com.bytedance.android.live.broadcast.api.model.component;

import X.C0A2Z;
import X.C1463740o5J;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.TopAreaComponent.AudienceLimitSubComponent")
/* loaded from: classes25.dex */
public final class AudienceLimitSubComponent implements InterfaceC2508409lX {
    public static final C1463740o5J Companion = new Object() { // from class: X.0o5J
    };
    public static final InterfaceC21248117ym<AudienceLimitSubComponent> META;
    public static final InterfaceC21252217zR meta_base;
    public static final InterfaceC21252217zR meta_duration_days;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_end_time_text;
    public static final InterfaceC21252217zR meta_max_audience_cnt;
    public static final InterfaceC21252217zR meta_max_audience_cnt_text;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_success;
    public static final InterfaceC21252217zR meta_switch_on;

    @SerializedName("base")
    public BaseComponentModel base;
    public transient FlexDataNode dataNode;

    @SerializedName("duration_days")
    public Integer durationDays;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("end_time_text")
    public String endTimeText;

    @SerializedName("max_audience_cnt")
    public Integer maxAudienceCnt;

    @SerializedName("max_audience_cnt_text")
    public String maxAudienceCntText;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName("success")
    public Boolean success;

    @SerializedName("switch_on")
    public Boolean switchOn;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudienceLimitSubComponent(ProtoReader reader) {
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

    public AudienceLimitSubComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5J] */
    static {
        C21247917yk c21247917yk = new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(70));
        meta_base = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("max_audience_cnt", 2, c260330A2a, null);
        meta_max_audience_cnt = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("max_audience_cnt_text", 3, c260390A2g, null);
        meta_max_audience_cnt_text = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 4, c0a2z, null);
        meta_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_time", 5, c0a2z, null);
        meta_end_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("duration_days", 6, c260330A2a, null);
        meta_duration_days = c21247917yk6;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("switch_on", 7, c260360A2d, null);
        meta_switch_on = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("end_time_text", 8, c260390A2g, null);
        meta_end_time_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("success", 9, c260360A2d, null);
        meta_success = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk9, c21247917yk7, c21247917yk8, c21247917yk5, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudienceLimitSubComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TopAreaComponent.AudienceLimitSubComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(AudienceLimitSubComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
