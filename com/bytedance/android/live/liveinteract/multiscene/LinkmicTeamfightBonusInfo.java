package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2525809oL;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicTeamfightBonusInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicTeamfightBonusInfo extends FlexModelBase<ILinkmicTeamfightBonusInfo> implements ILinkmicTeamfightBonusInfo, InterfaceC2508409lX, C07WH {
    public static final C2525809oL Companion = new C2525809oL();
    public static final InterfaceC21248117ym<LinkmicTeamfightBonusInfo> META;
    public static final InterfaceC21252217zR meta_coefficient;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("coefficient")
    public double coefficient;

    @SerializedName("duration")
    public long duration;

    @SerializedName("start_time")
    public long startTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicTeamfightBonusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo
    public double getCoefficient() {
        return ((Double) getDataNode().get(meta_coefficient, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo
    public long getDuration() {
        return ((Long) getDataNode().get(meta_duration, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo
    public long getStartTime() {
        return ((Long) getDataNode().get(meta_start_time, 0L)).longValue();
    }

    public void setCoefficient(double d) {
        getDataNode().set(meta_coefficient, Double.valueOf(d));
    }

    public void setDuration(long j) {
        getDataNode().set(meta_duration, Long.valueOf(j));
    }

    public void setStartTime(long j) {
        getDataNode().set(meta_start_time, Long.valueOf(j));
    }

    public LinkmicTeamfightBonusInfo() {
        super(ILinkmicTeamfightBonusInfo.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_time", 1, c0a2z, null);
        meta_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("duration", 2, c0a2z, null);
        meta_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("coefficient", 3, C260370A2e.LIZJ, null);
        meta_coefficient = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicTeamfightBonusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicTeamfightBonusInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicTeamfightBonusInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
