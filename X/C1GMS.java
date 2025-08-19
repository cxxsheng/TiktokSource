package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMS {

    @SerializedName("teen_to_conv_single")
    public final C205067155y LIZ;

    @SerializedName("teen_to_conv_group")
    public final C205067155y LIZIZ;

    @SerializedName("teen_to_stranger_list")
    public final C205067155y LIZJ;

    @SerializedName("teen_to_audio_ivr")
    public final C205067155y LIZLLL;

    @SerializedName("teen_receive_sensitive_word")
    public final C205067155y LJ;

    @SerializedName("aged_to_conv")
    public final C205067155y LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMS)) {
            return false;
        }
        C1GMS c1gms = (C1GMS) obj;
        return Intrinsics.areEqual(this.LIZ, c1gms.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gms.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gms.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gms.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gms.LJ) && Intrinsics.areEqual(this.LJFF, c1gms.LJFF);
    }

    public final int hashCode() {
        C205067155y c205067155y = this.LIZ;
        int iHashCode = (c205067155y == null ? 0 : c205067155y.hashCode()) * 31;
        C205067155y c205067155y2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c205067155y2 == null ? 0 : c205067155y2.hashCode())) * 31;
        C205067155y c205067155y3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c205067155y3 == null ? 0 : c205067155y3.hashCode())) * 31;
        C205067155y c205067155y4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c205067155y4 == null ? 0 : c205067155y4.hashCode())) * 31;
        C205067155y c205067155y5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c205067155y5 == null ? 0 : c205067155y5.hashCode())) * 31;
        C205067155y c205067155y6 = this.LJFF;
        return iHashCode5 + (c205067155y6 != null ? c205067155y6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigMap(teenToSingleConv=");
        sb.append(this.LIZ);
        sb.append(", teenToGroupConv=");
        sb.append(this.LIZIZ);
        sb.append(", teenToStrangerList=");
        sb.append(this.LIZJ);
        sb.append(", teenToAudioIvr=");
        sb.append(this.LIZLLL);
        sb.append(", teenReceiveSensitiveWord=");
        sb.append(this.LJ);
        sb.append(", agedToConv=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C205067155y LIZ() {
        return this.LJFF;
    }

    public final C205067155y LIZIZ() {
        return this.LJ;
    }

    public final C205067155y LIZJ() {
        return this.LIZIZ;
    }

    public final C205067155y LIZLLL() {
        return this.LIZ;
    }

    public final C205067155y LJ() {
        return this.LIZJ;
    }

    public C1GMS() {
        this(null, null, null, null, null, null);
    }

    public C1GMS(C205067155y c205067155y, C205067155y c205067155y2, C205067155y c205067155y3, C205067155y c205067155y4, C205067155y c205067155y5, C205067155y c205067155y6) {
        this.LIZ = c205067155y;
        this.LIZIZ = c205067155y2;
        this.LIZJ = c205067155y3;
        this.LIZLLL = c205067155y4;
        this.LJ = c205067155y5;
        this.LJFF = c205067155y6;
    }
}
