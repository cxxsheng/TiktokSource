package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515750K4k {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515750K4k)) {
            return false;
        }
        C515750K4k c515750K4k = (C515750K4k) obj;
        return Intrinsics.areEqual(this.LIZ, c515750K4k.LIZ) && this.LIZIZ == c515750K4k.LIZIZ && this.LIZJ == c515750K4k.LIZJ && Intrinsics.areEqual(this.LIZLLL, c515750K4k.LIZLLL) && Intrinsics.areEqual(this.LJ, c515750K4k.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaSaveData(localPath=");
        sb.append(this.LIZ);
        sb.append(", isVideo=");
        sb.append(this.LIZIZ);
        sb.append(", isLivePhoto=");
        sb.append(this.LIZJ);
        sb.append(", livePhotoImagePath=");
        sb.append(this.LIZLLL);
        sb.append(", livePhotoVideoPath=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C515750K4k(String str, String str2, String str3, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
