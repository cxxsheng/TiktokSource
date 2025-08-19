package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392120mDn {
    public final C1391640mD1 LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerBeautyDownload(beauty=");
        sb.append(this.LIZ);
        sb.append(", unzipPath=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public C1392120mDn(C1391640mD1 c1391640mD1) {
        String unzipPath = c1391640mD1.LIZ.getUnzipPath();
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        this.LIZ = c1391640mD1;
        this.LIZIZ = unzipPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1392120mDn) {
            return Intrinsics.areEqual(((C1392120mDn) obj).LIZIZ, this.LIZIZ);
        }
        return false;
    }
}
