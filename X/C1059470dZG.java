package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059470dZG {

    @SerializedName("enable_group_name_prefix")
    public final boolean LIZ;

    @SerializedName("group_name_prefix")
    public final String LIZIZ;

    @SerializedName("enable_entrance_guide")
    public final boolean LIZJ;

    @SerializedName("entrance_guide")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1059470dZG)) {
            return false;
        }
        C1059470dZG c1059470dZG = (C1059470dZG) obj;
        return this.LIZ == c1059470dZG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1059470dZG.LIZIZ) && this.LIZJ == c1059470dZG.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1059470dZG.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtGroupConfig(enableGroupNamePrefix=");
        sb.append(this.LIZ);
        sb.append(", groupNamePrefix=");
        sb.append(this.LIZIZ);
        sb.append(", enableEntranceGuide=");
        sb.append(this.LIZJ);
        sb.append(", guideText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1059470dZG() {
        this(false, "群聊·", false, "可添加公开群");
    }

    public C1059470dZG(boolean z, String str, boolean z2, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = str2;
    }
}
