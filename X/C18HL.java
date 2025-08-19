package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18HL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18HL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18HL)) {
            return false;
        }
        C18HL c18hl = (C18HL) obj;
        return Intrinsics.areEqual(this.LIZ, c18hl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18hl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18hl.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUploadResponse(vid=");
        sb.append(this.LIZ);
        sb.append(", coverUri=");
        sb.append(this.LIZIZ);
        sb.append(", videoMediaInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18HL(String vid, String str, String str2) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.LIZ = vid;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
