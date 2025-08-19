package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDVideoInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9J {
    public final BDImageXInfo LIZ;
    public final BDVideoInfo LIZIZ;

    public C0G9J() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G9J)) {
            return false;
        }
        C0G9J c0g9j = (C0G9J) obj;
        return Intrinsics.areEqual(this.LIZ, c0g9j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g9j.LIZIZ);
    }

    public final int hashCode() {
        BDImageXInfo bDImageXInfo = this.LIZ;
        int iHashCode = (bDImageXInfo == null ? 0 : bDImageXInfo.hashCode()) * 31;
        BDVideoInfo bDVideoInfo = this.LIZIZ;
        return iHashCode + (bDVideoInfo != null ? bDVideoInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadResult(image=");
        sb.append(this.LIZ);
        sb.append(", video=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G9J(BDImageXInfo bDImageXInfo, BDVideoInfo bDVideoInfo, int i) {
        bDImageXInfo = (i & 1) != 0 ? null : bDImageXInfo;
        bDVideoInfo = (i & 2) != 0 ? null : bDVideoInfo;
        this.LIZ = bDImageXInfo;
        this.LIZIZ = bDVideoInfo;
    }
}
