package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19257510Fm {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggStatus(awemeId='");
        sb.append(this.LIZ);
        sb.append("', userDigged=");
        sb.append(this.LIZIZ);
        sb.append(", fake=");
        sb.append(this.LIZJ);
        sb.append(", failed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19257510Fm(String awemeId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = false;
    }
}
