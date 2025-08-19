package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505690Jlc {

    @SerializedName("capability_extra")
    public final String LIZ;

    @SerializedName("source_templateId")
    public final String LIZIZ;

    @SerializedName("source_capabilityName")
    public final String LIZJ;

    @SerializedName("capability_effect_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505690Jlc)) {
            return false;
        }
        C505690Jlc c505690Jlc = (C505690Jlc) obj;
        return Intrinsics.areEqual(this.LIZ, c505690Jlc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505690Jlc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505690Jlc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c505690Jlc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorExtra(capabilityExtra=");
        sb.append(this.LIZ);
        sb.append(", sourceTemplateId=");
        sb.append(this.LIZIZ);
        sb.append(", sourceCapabilityName=");
        sb.append(this.LIZJ);
        sb.append(", capabilityEffectId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C505690Jlc() {
        this(null, null, null, null);
    }

    public C505690Jlc(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
