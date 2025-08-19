package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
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
public final class GetKtvSingingHotResultResponse implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("hot")
    public final long a;

    @SerializedName("rank")
    public final long b;

    @SerializedName("rank_type")
    public final int c;

    @SerializedName("user")
    public final IBaseUser d;

    @SerializedName("song_id")
    public final long e;

    @SerializedName("song_title")
    public final String f;

    @SerializedName("contributor_count")
    public final long g;
    public final transient ReflectiveFlexDataNode h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetKtvSingingHotResultResponse)) {
            return false;
        }
        GetKtvSingingHotResultResponse getKtvSingingHotResultResponse = (GetKtvSingingHotResultResponse) obj;
        return this.a == getKtvSingingHotResultResponse.a && this.b == getKtvSingingHotResultResponse.b && this.c == getKtvSingingHotResultResponse.c && Intrinsics.areEqual(this.d, getKtvSingingHotResultResponse.d) && this.e == getKtvSingingHotResultResponse.e && Intrinsics.areEqual(this.f, getKtvSingingHotResultResponse.f) && this.g == getKtvSingingHotResultResponse.g;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public final int hashCode() {
        long j = this.a;
        int i2 = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.c) * 31;
        IBaseUser iBaseUser = this.d;
        int iHashCode = iBaseUser == null ? 0 : iBaseUser.hashCode();
        long j3 = this.e;
        int iHashCode2 = (((((i3 + iHashCode) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f.hashCode()) * 31;
        long j4 = this.g;
        return iHashCode2 + ((int) ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetKtvSingingHotResultResponse(hot=");
        sb.append(this.a);
        sb.append(", rank=");
        sb.append(this.b);
        sb.append(", rankType=");
        sb.append(this.c);
        sb.append(", user=");
        sb.append(this.d);
        sb.append(", songId=");
        sb.append(this.e);
        sb.append(", songTitle=");
        sb.append(this.f);
        sb.append(", contributorCount=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getContributorCount() {
        return this.g;
    }

    public final long getHot() {
        return this.a;
    }

    public final long getRank() {
        return this.b;
    }

    public final int getRankType() {
        return this.c;
    }

    public final long getSongId() {
        return this.e;
    }

    public final String getSongTitle() {
        return this.f;
    }

    public final IBaseUser getUser() {
        return this.d;
    }

    public GetKtvSingingHotResultResponse() {
        this(0L, 0L, 0, null, 0L, "", 0L);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("hot", 2, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("song_id", 6, c0a2z, null), new C21247917yk("song_title", 7, C260390A2g.LIZJ, null), new C21247917yk("contributor_count", 8, c0a2z, null), new C21247917yk("rank", 3, c0a2z, null), c21247917yk, new C21247917yk("rank_type", 4, C260330A2a.LIZJ, null), new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(492))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetKtvSingingHotResultResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetKtvSingingHotResultResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(GetKtvSingingHotResultResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetKtvSingingHotResultResponse(ProtoReader reader) {
        this(0L, 0L, 0, null, 0L, "", 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    public GetKtvSingingHotResultResponse(long j, long j2, int i2, IBaseUser iBaseUser, long j3, String songTitle, long j4) {
        Intrinsics.checkNotNullParameter(songTitle, "songTitle");
        this.a = j;
        this.b = j2;
        this.c = i2;
        this.d = iBaseUser;
        this.e = j3;
        this.f = songTitle;
        this.g = j4;
        this.h = new ReflectiveFlexDataNode(this);
    }
}
