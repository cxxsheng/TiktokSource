package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400150Ffm {

    @SerializedName("speaker_id")
    public String LIZ;

    @SerializedName("create_time")
    public Integer LIZIZ;

    @SerializedName("speaker_audio")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400150Ffm)) {
            return false;
        }
        C400150Ffm c400150Ffm = (C400150Ffm) obj;
        return Intrinsics.areEqual(this.LIZ, c400150Ffm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400150Ffm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c400150Ffm.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceCloneData(speakerId=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", speakerAudio=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C400150Ffm() {
        this(null, null, null);
    }

    public C400150Ffm(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
