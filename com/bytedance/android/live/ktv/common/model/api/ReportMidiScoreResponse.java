package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ReportMidiScoreResponse implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("rank_percent")
    public final Long a;

    @SerializedName("SingerUserInfo")
    public final ReportMidiScoreResponseUserInfo b;

    @SerializedName("is_high_score_singing")
    public final Boolean c;

    @SerializedName("high_score_song_threshold")
    public final Double d;

    @SerializedName("high_score_feedback_text")
    public final String e;

    @SerializedName("not_high_score_feedback_text")
    public final String f;

    @SerializedName("component_high_score_ending_text")
    public final String g;

    @SerializedName("component_not_high_score_ending_text")
    public final String h;

    @SerializedName("if_sing_for_enough_time")
    public final Boolean i;
    public final transient ReflectiveFlexDataNode j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportMidiScoreResponse)) {
            return false;
        }
        ReportMidiScoreResponse reportMidiScoreResponse = (ReportMidiScoreResponse) obj;
        return Intrinsics.areEqual(this.a, reportMidiScoreResponse.a) && Intrinsics.areEqual(this.b, reportMidiScoreResponse.b) && Intrinsics.areEqual(this.c, reportMidiScoreResponse.c) && Intrinsics.areEqual((Object) this.d, (Object) reportMidiScoreResponse.d) && Intrinsics.areEqual(this.e, reportMidiScoreResponse.e) && Intrinsics.areEqual(this.f, reportMidiScoreResponse.f) && Intrinsics.areEqual(this.g, reportMidiScoreResponse.g) && Intrinsics.areEqual(this.h, reportMidiScoreResponse.h) && Intrinsics.areEqual(this.i, reportMidiScoreResponse.i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ReportMidiScoreResponseUserInfo reportMidiScoreResponseUserInfo = this.b;
        int iHashCode2 = (iHashCode + (reportMidiScoreResponseUserInfo == null ? 0 : reportMidiScoreResponseUserInfo.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.i;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportMidiScoreResponse(rank=");
        sb.append(this.a);
        sb.append(", userInfo=");
        sb.append(this.b);
        sb.append(", is_high_score_singing=");
        sb.append(this.c);
        sb.append(", high_score_song_threshold=");
        sb.append(this.d);
        sb.append(", high_score_feedback_text=");
        sb.append(this.e);
        sb.append(", not_high_score_feedback_text=");
        sb.append(this.f);
        sb.append(", component_high_score_ending_text=");
        sb.append(this.g);
        sb.append(", component_not_high_score_ending_text=");
        sb.append(this.h);
        sb.append(", if_sing_for_enough_time=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComponent_not_high_score_ending_text() {
        return this.h;
    }

    public final String getHigh_score_feedback_text() {
        return this.e;
    }

    public final Double getHigh_score_song_threshold() {
        return this.d;
    }

    public final Boolean getIf_sing_for_enough_time() {
        return this.i;
    }

    public final String getNot_high_score_feedback_text() {
        return this.f;
    }

    public final Long getRank() {
        return this.a;
    }

    public final ReportMidiScoreResponseUserInfo getUserInfo() {
        return this.b;
    }

    public final Boolean is_high_score_singing() {
        return this.c;
    }

    public ReportMidiScoreResponse() {
        this(null, null, null, null, null, null, null, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("rank_percent", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("SingerUserInfo", 2, new C21247617yh("webcast.api.ktv.ReportMidiScoreResponse.UserInfo"), AFLambdaS301S0000000_5.get$arr$(527));
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_high_score_singing", 3, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("high_score_song_threshold", 4, C260370A2e.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("high_score_feedback_text", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("not_high_score_feedback_text", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("component_high_score_ending_text", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("component_not_high_score_ending_text", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("if_sing_for_enough_time", 9, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk8, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReportMidiScoreResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.ReportMidiScoreResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(ReportMidiScoreResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportMidiScoreResponse(ProtoReader reader) {
        this(null, null, null, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }

    public ReportMidiScoreResponse(Long l, ReportMidiScoreResponseUserInfo reportMidiScoreResponseUserInfo, Boolean bool, Double d, String str, String str2, String str3, String str4, Boolean bool2) {
        this.a = l;
        this.b = reportMidiScoreResponseUserInfo;
        this.c = bool;
        this.d = d;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = bool2;
        this.j = new ReflectiveFlexDataNode(this);
    }
}
