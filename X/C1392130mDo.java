package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392130mDo {
    public final ComposerBeauty LIZ;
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

    public C1392130mDo(ComposerBeauty composerBeauty) {
        String unzipPath = composerBeauty.getEffect().getUnzipPath();
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        this.LIZ = composerBeauty;
        this.LIZIZ = unzipPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1392130mDo) {
            return Intrinsics.areEqual(((C1392130mDo) obj).LIZIZ, this.LIZIZ);
        }
        return false;
    }
}
