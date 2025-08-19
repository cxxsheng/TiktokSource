package X;

import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.024z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5726024z {
    public final BlenderResponse LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5726024z)) {
            return false;
        }
        C5726024z c5726024z = (C5726024z) obj;
        return Intrinsics.areEqual(this.LIZ, c5726024z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c5726024z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c5726024z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c5726024z.LIZLLL) && Intrinsics.areEqual(this.LJ, c5726024z.LJ);
    }

    public final int hashCode() {
        BlenderResponse blenderResponse = this.LIZ;
        int iHashCode = (blenderResponse == null ? 0 : blenderResponse.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseApiResponse(response=");
        sb.append(this.LIZ);
        sb.append(", apiName=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", apiVersion=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C5726024z() {
        this(null, "", 0L, "", "");
    }

    public C5726024z(BlenderResponse blenderResponse, String str, Long l, String str2, String str3) {
        this.LIZ = blenderResponse;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
