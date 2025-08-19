package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336570kmC {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1336570kmC)) {
            return false;
        }
        C1336570kmC c1336570kmC = (C1336570kmC) obj;
        return Intrinsics.areEqual(this.LIZ, c1336570kmC.LIZ) && this.LIZIZ == c1336570kmC.LIZIZ && this.LIZJ == c1336570kmC.LIZJ && this.LIZLLL == c1336570kmC.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDetailCollectState(musicId=");
        sb.append(this.LIZ);
        sb.append(", isCollect=");
        sb.append(this.LIZIZ);
        sb.append(", isBackFromLogin=");
        sb.append(this.LIZJ);
        sb.append(", collectPosition=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1336570kmC() {
        this(null, false, false, -1);
    }

    public C1336570kmC(String str, boolean z, boolean z2, int i) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
    }
}
