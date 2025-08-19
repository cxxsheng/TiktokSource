package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755090Tcu {

    @SerializedName("use_text_read")
    public final boolean LIZ;

    @SerializedName("text_read_audio_path")
    public final String LIZIZ;

    @SerializedName("text_read_text")
    public final String LIZJ;

    @SerializedName("text_read_speaker_id")
    public final String LIZLLL;

    @SerializedName("voice_effect_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C755090Tcu)) {
            return false;
        }
        C755090Tcu c755090Tcu = (C755090Tcu) obj;
        return this.LIZ == c755090Tcu.LIZ && Intrinsics.areEqual(this.LIZIZ, c755090Tcu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c755090Tcu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c755090Tcu.LIZLLL) && Intrinsics.areEqual(this.LJ, c755090Tcu.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextReadModel(useTextRead=");
        sb.append(this.LIZ);
        sb.append(", audioPath=");
        sb.append(this.LIZIZ);
        sb.append(", readText=");
        sb.append(this.LIZJ);
        sb.append(", speakerId=");
        sb.append(this.LIZLLL);
        sb.append(", voiceEffectId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C755090Tcu() {
        this(false, null, null, null, null);
    }

    public C755090Tcu(boolean z, String str, String str2, String str3, String str4) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
