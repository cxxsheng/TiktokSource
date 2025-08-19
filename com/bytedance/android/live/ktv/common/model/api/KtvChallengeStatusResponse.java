package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvChallengeStatusResponse implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f5825m;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("challenge_id")
    public long b;

    @SerializedName("switch_status")
    public long c;

    @SerializedName("is_in_singing_challenge")
    public boolean d;

    @SerializedName("countdown_second")
    public long e;

    @SerializedName("current_score")
    public long f;

    @SerializedName("target_duration_second")
    public long g;

    @SerializedName("target_score")
    public long h;

    @SerializedName("gift_type")
    public Long i;

    @SerializedName("emoji_location")
    public Long j;

    @SerializedName("ktv_challenge_type")
    public Integer k;

    @SerializedName("is_success")
    public Boolean l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChallengeStatusResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f5825m);
    }

    public final long getChallengeId() {
        return this.b;
    }

    public final Integer getChallengeType() {
        return this.k;
    }

    public final long getCountdownSecond() {
        return this.e;
    }

    public final long getCurrentScore() {
        return this.f;
    }

    public final Long getCurrent_gift_type() {
        return this.i;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Long getEmoji_location() {
        return this.j;
    }

    public final long getSwitchStatus() {
        return this.c;
    }

    public final long getTargetDurationSecond() {
        return this.g;
    }

    public final long getTargetScore() {
        return this.h;
    }

    public final boolean isInSingingChallenge() {
        return this.d;
    }

    public KtvChallengeStatusResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("challenge_id=");
        sb.append(getChallengeId());
        sb.append(", switch_status=");
        sb.append(getSwitchStatus());
        sb.append(", is_in_singing_challenge=");
        sb.append(isInSingingChallenge());
        sb.append(", countdown_second=");
        sb.append(getCountdownSecond());
        sb.append(", current_score=");
        sb.append(getCurrentScore());
        sb.append(", target_duration_second=");
        sb.append(getTargetDurationSecond());
        sb.append(", target_score=");
        sb.append(getTargetScore());
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("challenge_id", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("switch_status", 1, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_in_singing_challenge", 3, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("countdown_second", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("current_score", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("target_duration_second", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("target_score", 7, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("gift_type", 8, c260330A2a, null);
        C21247917yk c21247917yk9 = new C21247917yk("emoji_location", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("ktv_challenge_type", 10, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("is_success", 11, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk10, c21247917yk5, c21247917yk7, c21247917yk6, c21247917yk9, c21247917yk8, c21247917yk4, c21247917yk11, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChallengeStatusResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetSingingChallengeStatusResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f5825m = new C21247717yi(KtvChallengeStatusResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
