package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TV2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TV2 {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TV2)) {
            return false;
        }
        C0TV2 c0tv2 = (C0TV2) obj;
        return Intrinsics.areEqual(this.LIZ, c0tv2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tv2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tv2.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadAudioInfo(tosId=");
        sb.append(this.LIZ);
        sb.append(", originalSoundPath=");
        sb.append(this.LIZIZ);
        sb.append(", audioVid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TV2(String tosId, String originalSoundPath) {
        Intrinsics.checkNotNullParameter(tosId, "tosId");
        Intrinsics.checkNotNullParameter(originalSoundPath, "originalSoundPath");
        this.LIZ = tosId;
        this.LIZIZ = originalSoundPath;
        this.LIZJ = null;
    }
}
