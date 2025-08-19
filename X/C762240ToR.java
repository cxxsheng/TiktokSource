package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762240ToR {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("resource_id")
    public final String LIZIZ;

    @SerializedName("source")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C762240ToR)) {
            return false;
        }
        C762240ToR c762240ToR = (C762240ToR) obj;
        return Intrinsics.areEqual(this.LIZ, c762240ToR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c762240ToR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c762240ToR.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateEffectInfo(type=");
        sb.append(this.LIZ);
        sb.append(", resourceId=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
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
        return this.LIZ;
    }

    public C762240ToR() {
        this("", "", "");
    }

    public C762240ToR(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
