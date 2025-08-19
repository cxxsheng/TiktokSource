package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20283914Ig extends AbstractC20284114Ii {
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20283914Ig)) {
            return false;
        }
        C20283914Ig c20283914Ig = (C20283914Ig) obj;
        return Intrinsics.areEqual(this.LIZLLL, c20283914Ig.LIZLLL) && Intrinsics.areEqual(this.LJ, c20283914Ig.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZLLL.hashCode() * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Local(musicKey=");
        sb.append(this.LIZLLL);
        sb.append(", filePath=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC20284114Ii
    public final String LIZ() {
        return this.LIZLLL;
    }

    public C20283914Ig(String musicKey, String str) {
        Intrinsics.checkNotNullParameter(musicKey, "musicKey");
        this.LIZLLL = musicKey;
        this.LJ = str;
    }
}
