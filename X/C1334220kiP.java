package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334220kiP {

    @SerializedName("guide_url")
    public final String LIZ;

    @SerializedName("guide_text_before")
    public final String LIZIZ;

    @SerializedName("guide_text_after")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1334220kiP)) {
            return false;
        }
        C1334220kiP c1334220kiP = (C1334220kiP) obj;
        return Intrinsics.areEqual(this.LIZ, c1334220kiP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1334220kiP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1334220kiP.LIZJ);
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
        sb.append("SearchGuide(guideUrl=");
        sb.append(this.LIZ);
        sb.append(", guideTextBefore=");
        sb.append(this.LIZIZ);
        sb.append(", guideTextAfter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1334220kiP() {
        this(null, null, null);
    }

    public C1334220kiP(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
