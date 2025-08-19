package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMusic;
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
public final class KtvUserSongContributorRankResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("cur_song_hot")
    public final long a;

    @SerializedName("cur_song_hot_level")
    public final long b;

    @SerializedName("cur_song")
    public final KtvMusic c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvUserSongContributorRankResponse)) {
            return false;
        }
        KtvUserSongContributorRankResponse ktvUserSongContributorRankResponse = (KtvUserSongContributorRankResponse) obj;
        return this.a == ktvUserSongContributorRankResponse.a && this.b == ktvUserSongContributorRankResponse.b && Intrinsics.areEqual(this.c, ktvUserSongContributorRankResponse.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        KtvMusic ktvMusic = this.c;
        return i2 + (ktvMusic == null ? 0 : ktvMusic.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvUserSongContributorRankResponse(curSongHot=");
        sb.append(this.a);
        sb.append(", curSongLevel=");
        sb.append(this.b);
        sb.append(", curSong=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCurSongHot() {
        return this.a;
    }

    public final long getCurSongLevel() {
        return this.b;
    }

    public KtvUserSongContributorRankResponse() {
        this(0L, 0L, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cur_song", 6, new C21247617yh("webcast.data.KtvSongStruct"), AFLambdaS301S0000000_5.get$arr$(517)), new C21247917yk("cur_song_hot", 4, c0a2z, null), new C21247917yk("cur_song_hot_level", 5, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvUserSongContributorRankResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetKTVUserSongContributorRankResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(KtvUserSongContributorRankResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvUserSongContributorRankResponse(ProtoReader reader) {
        this(0L, 0L, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public KtvUserSongContributorRankResponse(long j, long j2, KtvMusic ktvMusic) {
        this.a = j;
        this.b = j2;
        this.c = ktvMusic;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
