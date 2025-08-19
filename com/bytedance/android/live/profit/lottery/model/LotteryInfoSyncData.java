package com.bytedance.android.live.profit.lottery.model;

import X.C0A2Z;
import X.C21090617Yn;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public final class LotteryInfoSyncData implements InterfaceC2508409lX {
    public static final C21090617Yn Companion = new Object() { // from class: X.17Yn
    };
    public static final InterfaceC21248117ym<LotteryInfoSyncData> META;
    public static final InterfaceC21252217zR meta_candidate_total_count;
    public static final InterfaceC21252217zR meta_dilatation_config_detail;
    public static final InterfaceC21252217zR meta_dilatation_now;
    public static final InterfaceC21252217zR meta_draw_time;
    public static final InterfaceC21252217zR meta_enabled_dilatation;
    public static final InterfaceC21252217zR meta_last_candidate_total_count_surge_timestamp;
    public static final InterfaceC21252217zR meta_lottery_id;
    public static final InterfaceC21252217zR meta_lottery_type;
    public static final InterfaceC21252217zR meta_lucky_count;
    public static final InterfaceC21252217zR meta_lucky_count_before_dilatation;
    public static final InterfaceC21252217zR meta_prize_count;
    public static final InterfaceC21252217zR meta_prize_count_before_dilatation;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("candidate_total_count")
    public long _candidateTotalCount;

    @SerializedName("dilatation_config_detail")
    public String _dilatationConfigDetail;

    @SerializedName("dilatation_now")
    public boolean _dilatationNow;

    @SerializedName("draw_time")
    public long _drawTime;

    @SerializedName("enabled_dilatation")
    public long _enabledDilatation;

    @SerializedName("last_candidate_total_count_surge_timestamp")
    public long _lastSurgeTimeStamp;

    @SerializedName("lottery_id")
    public long _lotteryId;

    @SerializedName("lottery_type")
    public long _lotteryType;

    @SerializedName("lucky_count")
    public long _luckyCount;

    @SerializedName("lucky_count_before_dilatation")
    public long _luckyCountBeforeDilatation;

    @SerializedName("prize_count")
    public long _prizeCount;

    @SerializedName("prize_count_before_dilatation")
    public long _prizeCountBeforeDilatation;

    @SerializedName("start_time")
    public long _startTime;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final long getCandidateTotalCount() {
        return this._candidateTotalCount;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDilatationConfigDetail() {
        return this._dilatationConfigDetail;
    }

    public final boolean getDilatationNow() {
        return this._dilatationNow;
    }

    public final long getDrawTime() {
        return this._drawTime;
    }

    public final long getEnabledDilatation() {
        return this._enabledDilatation;
    }

    public final long getLastSurgeTimeStamp() {
        return this._lastSurgeTimeStamp;
    }

    public final long getLotteryId() {
        return this._lotteryId;
    }

    public final long getLotteryType() {
        return this._lotteryType;
    }

    public final long getLuckyCount() {
        return this._luckyCount;
    }

    public final long getLuckyCountBeforeDilatation() {
        return this._luckyCountBeforeDilatation;
    }

    public final long getPrizeCount() {
        return this._prizeCount;
    }

    public final long getPrizeCountBeforeDilatation() {
        return this._prizeCountBeforeDilatation;
    }

    public final long getStartTime() {
        return this._startTime;
    }

    public final long get_candidateTotalCount() {
        return this._candidateTotalCount;
    }

    public final String get_dilatationConfigDetail() {
        return this._dilatationConfigDetail;
    }

    public final boolean get_dilatationNow() {
        return this._dilatationNow;
    }

    public final long get_drawTime() {
        return this._drawTime;
    }

    public final long get_enabledDilatation() {
        return this._enabledDilatation;
    }

    public final long get_lastSurgeTimeStamp() {
        return this._lastSurgeTimeStamp;
    }

    public final long get_lotteryId() {
        return this._lotteryId;
    }

    public final long get_lotteryType() {
        return this._lotteryType;
    }

    public final long get_luckyCount() {
        return this._luckyCount;
    }

    public final long get_luckyCountBeforeDilatation() {
        return this._luckyCountBeforeDilatation;
    }

    public final long get_prizeCount() {
        return this._prizeCount;
    }

    public final long get_prizeCountBeforeDilatation() {
        return this._prizeCountBeforeDilatation;
    }

    public final long get_startTime() {
        return this._startTime;
    }

    public final void set_candidateTotalCount(long j) {
        this._candidateTotalCount = j;
    }

    public final void set_dilatationConfigDetail(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._dilatationConfigDetail = value;
    }

    public final void set_dilatationNow(boolean z) {
        this._dilatationNow = z;
    }

    public final void set_drawTime(long j) {
        this._drawTime = j;
    }

    public final void set_enabledDilatation(long j) {
        this._enabledDilatation = j;
    }

    public final void set_lastSurgeTimeStamp(long j) {
        this._lastSurgeTimeStamp = j;
    }

    public final void set_lotteryId(long j) {
        this._lotteryId = j;
    }

    public final void set_lotteryType(long j) {
        this._lotteryType = j;
    }

    public final void set_luckyCount(long j) {
        this._luckyCount = j;
    }

    public final void set_luckyCountBeforeDilatation(long j) {
        this._luckyCountBeforeDilatation = j;
    }

    public final void set_prizeCount(long j) {
        this._prizeCount = j;
    }

    public final void set_prizeCountBeforeDilatation(long j) {
        this._prizeCountBeforeDilatation = j;
    }

    public final void set_startTime(long j) {
        this._startTime = j;
    }

    public LotteryInfoSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._dilatationConfigDetail = "";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.17Yn] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("lottery_id", 1, c0a2z, null);
        meta_lottery_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("lottery_type", 5, c0a2z, null);
        meta_lottery_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("lucky_count", 2, c0a2z, null);
        meta_lucky_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("prize_count", 6, c0a2z, null);
        meta_prize_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("candidate_total_count", 3, c0a2z, null);
        meta_candidate_total_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("last_candidate_total_count_surge_timestamp", 4, c0a2z, null);
        meta_last_candidate_total_count_surge_timestamp = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("start_time", 7, c0a2z, null);
        meta_start_time = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("draw_time", 8, c0a2z, null);
        meta_draw_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("enabled_dilatation", 9, c0a2z, null);
        meta_enabled_dilatation = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("dilatation_config_detail", 10, C260390A2g.LIZJ, null);
        meta_dilatation_config_detail = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("dilatation_now", 11, C260360A2d.LIZJ, null);
        meta_dilatation_now = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("prize_count_before_dilatation", 12, c0a2z, null);
        meta_prize_count_before_dilatation = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("lucky_count_before_dilatation", 13, c0a2z, null);
        meta_lucky_count_before_dilatation = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk13, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk11, c21247917yk6, c21247917yk10, c21247917yk12, c21247917yk5, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LotteryInfoSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LotteryInfoSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(LotteryInfoSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        return "{lottery_id=" + getLotteryId() + ", lottery_type=" + getLotteryType() + ", lucky_count=" + getLuckyCount() + ", prize_count=" + getPrizeCount() + ", candidate_total_count=" + getCandidateTotalCount() + ", last_candidate_total_count_surge_timestamp=" + getLastSurgeTimeStamp() + ", start_time=" + getStartTime() + ", draw_time=" + getDrawTime() + ", enabled_dilatation=" + getEnabledDilatation() + ", dilatation_config_detail=" + getDilatationConfigDetail() + ", dilatation_now=" + getDilatationNow() + ", prize_count_before_dilatation=" + getPrizeCountBeforeDilatation() + ", lucky_count_before_dilatation=" + getLuckyCountBeforeDilatation() + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LotteryInfoSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._dilatationConfigDetail = "";
        getDataNode().initWith(reader, META);
    }
}
