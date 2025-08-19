package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471090oHA {

    @SerializedName("isJumpToOtherPage")
    public boolean LIZ;

    @SerializedName("jumpToOtherPageAppId")
    public String LIZIZ;

    @SerializedName("jumpToOtherPagePath")
    public String LIZJ;

    @SerializedName("jumpToOtherPageQuery")
    public Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471090oHA)) {
            return false;
        }
        C1471090oHA c1471090oHA = (C1471090oHA) obj;
        return this.LIZ == c1471090oHA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1471090oHA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471090oHA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1471090oHA.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryProductJumpSetting(isJumpToOtherPage=");
        sb.append(this.LIZ);
        sb.append(", jumpToOtherPageAppId=");
        sb.append(this.LIZIZ);
        sb.append(", jumpToOtherPagePath=");
        sb.append(this.LIZJ);
        sb.append(", jumpToOtherPageQuery=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471090oHA() {
        this(false, null, null, null);
    }

    public C1471090oHA(boolean z, String str, String str2, Map<String, String> map) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
