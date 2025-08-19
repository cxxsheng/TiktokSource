package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308890Bwy {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C308890Bwy)) {
            return false;
        }
        C308890Bwy c308890Bwy = (C308890Bwy) obj;
        return Intrinsics.areEqual(this.LIZ, c308890Bwy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c308890Bwy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c308890Bwy.LIZJ);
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
        sb.append("FeedbackTexts(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", question=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C308890Bwy() {
        this(null, null, null);
    }

    public C308890Bwy(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
