package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408230Fso {

    @SerializedName("conversation_short_id")
    public final long LIZ;

    @SerializedName("conversation_id")
    public final String LIZIZ;

    @SerializedName("conversation_type")
    public final int LIZJ;

    @SerializedName("source")
    public final int LIZLLL;

    @SerializedName("ab_results")
    public final Map<String, Long> LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJFF;

    @SerializedName("user_map")
    public final Map<Long, C408260Fsr> LJI;

    @SerializedName("last_message")
    public final C408250Fsq LJII;

    @SerializedName("stay_duration_sec")
    public final Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408230Fso)) {
            return false;
        }
        C408230Fso c408230Fso = (C408230Fso) obj;
        return this.LIZ == c408230Fso.LIZ && Intrinsics.areEqual(this.LIZIZ, c408230Fso.LIZIZ) && this.LIZJ == c408230Fso.LIZJ && this.LIZLLL == c408230Fso.LIZLLL && Intrinsics.areEqual(this.LJ, c408230Fso.LJ) && Intrinsics.areEqual(this.LJFF, c408230Fso.LJFF) && Intrinsics.areEqual(this.LJI, c408230Fso.LJI) && Intrinsics.areEqual(this.LJII, c408230Fso.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c408230Fso.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Map<String, Long> map = this.LJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<Long, C408260Fsr> map3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        C408250Fsq c408250Fsq = this.LJII;
        int iHashCode5 = (iHashCode4 + (c408250Fsq == null ? 0 : c408250Fsq.hashCode())) * 31;
        Long l = this.LJIIIIZZ;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatRequest(conversationShortId=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationType=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", abResult=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", userInfoMap=");
        sb.append(this.LJI);
        sb.append(", lastMessageInfo=");
        sb.append(this.LJII);
        sb.append(", stayDurationSec=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408230Fso() {
        this(0L, null, 0, 0, null, null, null, null, null);
    }

    public C408230Fso(long j, String str, int i, int i2, Map<String, Long> map, Map<String, String> map2, Map<Long, C408260Fsr> map3, C408250Fsq c408250Fsq, Long l) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = map3;
        this.LJII = c408250Fsq;
        this.LJIIIIZZ = l;
    }
}
