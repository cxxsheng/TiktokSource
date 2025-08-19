package com.bytedance.android.live.liveinteract.api.data;

import X.C0A2C;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IGalileoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GalileoResponse extends FlexModelBase<IGalileoResponse> implements IGalileoResponse, InterfaceC2508409lX {
    public static final C0A2C Companion = new Object() { // from class: X.0A2C
    };
    public static final InterfaceC21248117ym<GalileoResponse> META;
    public static final InterfaceC21252217zR meta_accelerameter_threshold;
    public static final InterfaceC21252217zR meta_m_speed_shake_mill_seconds;
    public static final InterfaceC21252217zR meta_min_shake_interval;
    public static final InterfaceC21252217zR meta_shake_end_time_interval_threshold;
    public static final InterfaceC21252217zR meta_shake_interval_millsecond;

    @SerializedName("accelerameter_threshold")
    public final double acceleratedThreshold;

    @SerializedName("min_shake_interval")
    public final double minShakeInterval;

    @SerializedName("shake_end_time_interval_threshold")
    public final double shakeEndTimeIntervalThreshold;

    @SerializedName("shake_interval_millsecond")
    public final double shakeIntervalMillSecond;

    @SerializedName("m_speed_shake_mill_seconds")
    public final double speedShakeMillSecond;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.speedShakeMillSecond), Double.valueOf(this.acceleratedThreshold), Double.valueOf(this.minShakeInterval), Double.valueOf(this.shakeEndTimeIntervalThreshold), Double.valueOf(this.shakeIntervalMillSecond)};
    }

    public final GalileoResponse copy(double d, double d2, double d3, double d4, double d5) {
        return new GalileoResponse(d, d2, d3, d4, d5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GalileoResponse) {
            return CheckNpe.checkEqual(((GalileoResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GalileoResponse:%s,%s,%s,%s,%s", getObjects());
    }

    public final double getAcceleratedThreshold() {
        return this.acceleratedThreshold;
    }

    public final double getMinShakeInterval() {
        return this.minShakeInterval;
    }

    public final double getShakeEndTimeIntervalThreshold() {
        return this.shakeEndTimeIntervalThreshold;
    }

    public final double getShakeIntervalMillSecond() {
        return this.shakeIntervalMillSecond;
    }

    public final double getSpeedShakeMillSecond() {
        return this.speedShakeMillSecond;
    }

    public GalileoResponse() {
        this(700.0d, 0.0d, 1024.0d, 0.0d, 55.0d);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2C] */
    static {
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("m_speed_shake_mill_seconds", 1, c260370A2e, null);
        meta_m_speed_shake_mill_seconds = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("accelerameter_threshold", 2, c260370A2e, null);
        meta_accelerameter_threshold = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("min_shake_interval", 3, c260370A2e, null);
        meta_min_shake_interval = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("shake_end_time_interval_threshold", 4, c260370A2e, null);
        meta_shake_end_time_interval_threshold = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("shake_interval_millsecond", 5, c260370A2e, null);
        meta_shake_interval_millsecond = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GalileoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GalileoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GalileoResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GalileoResponse(ProtoReader reader) {
        this(700.0d, 0.0d, 1024.0d, 0.0d, 55.0d);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public GalileoResponse(double d, double d2, double d3, double d4, double d5) {
        super(IGalileoResponse.class);
        this.speedShakeMillSecond = d;
        this.acceleratedThreshold = d2;
        this.minShakeInterval = d3;
        this.shakeEndTimeIntervalThreshold = d4;
        this.shakeIntervalMillSecond = d5;
    }
}
