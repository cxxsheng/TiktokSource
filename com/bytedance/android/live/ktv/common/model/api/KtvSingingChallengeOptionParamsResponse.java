package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvSingingChallengeOptionParamsResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("score_list")
    public final List<Long> a;

    @SerializedName("duration_second_list")
    public final List<Long> b;

    @SerializedName("default_score")
    public final Long c;

    @SerializedName("default_duration_second")
    public final Long d;

    @SerializedName("ktv_challenge_type_config_list")
    public final List<KtvChallengeTypeConfig> e;

    @SerializedName("default_ktv_challenge_type_config")
    public final KtvChallengeTypeConfig f;
    public final transient ReflectiveFlexDataNode g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvSingingChallengeOptionParamsResponse)) {
            return false;
        }
        KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse = (KtvSingingChallengeOptionParamsResponse) obj;
        return Intrinsics.areEqual(this.a, ktvSingingChallengeOptionParamsResponse.a) && Intrinsics.areEqual(this.b, ktvSingingChallengeOptionParamsResponse.b) && Intrinsics.areEqual(this.c, ktvSingingChallengeOptionParamsResponse.c) && Intrinsics.areEqual(this.d, ktvSingingChallengeOptionParamsResponse.d) && Intrinsics.areEqual(this.e, ktvSingingChallengeOptionParamsResponse.e) && Intrinsics.areEqual(this.f, ktvSingingChallengeOptionParamsResponse.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        List<Long> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<KtvChallengeTypeConfig> list3 = this.e;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        KtvChallengeTypeConfig ktvChallengeTypeConfig = this.f;
        return iHashCode5 + (ktvChallengeTypeConfig != null ? ktvChallengeTypeConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvSingingChallengeOptionParamsResponse(scoreList=");
        sb.append(this.a);
        sb.append(", durationSecondList=");
        sb.append(this.b);
        sb.append(", defaultScore=");
        sb.append(this.c);
        sb.append(", defaultDurationSecond=");
        sb.append(this.d);
        sb.append(", challengeTypeConfigList=");
        sb.append(this.e);
        sb.append(", defaultChallengeTypeConfig=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<KtvChallengeTypeConfig> getChallengeTypeConfigList() {
        return this.e;
    }

    public final KtvChallengeTypeConfig getDefaultChallengeTypeConfig() {
        return this.f;
    }

    public final Long getDefaultDurationSecond() {
        return this.d;
    }

    public final Long getDefaultScore() {
        return this.c;
    }

    public final List<Long> getScoreList() {
        return this.a;
    }

    public KtvSingingChallengeOptionParamsResponse() {
        this(null, null, null, null, null, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("score_list", 1, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk2 = new C21247917yk("duration_second_list", 2, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk3 = new C21247917yk("default_score", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("default_duration_second", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("default_ktv_challenge_type_config", 6, new C21247617yh("webcast.data.KTVChallengeTypeConfig"), AFLambdaS301S0000000_5.get$arr$(515)), c21247917yk2, new C21247917yk("ktv_challenge_type_config_list", 5, new C1607280rop(new C21247617yh("webcast.data.KTVChallengeTypeConfig")), AFLambdaS301S0000000_5.get$arr$(516)), c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvSingingChallengeOptionParamsResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetSingingChallengeOptionResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(KtvSingingChallengeOptionParamsResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSingingChallengeOptionParamsResponse(ProtoReader reader) {
        this(null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public KtvSingingChallengeOptionParamsResponse(List<Long> list, List<Long> list2, Long l, Long l2, List<KtvChallengeTypeConfig> list3, KtvChallengeTypeConfig ktvChallengeTypeConfig) {
        this.a = list;
        this.b = list2;
        this.c = l;
        this.d = l2;
        this.e = list3;
        this.f = ktvChallengeTypeConfig;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
