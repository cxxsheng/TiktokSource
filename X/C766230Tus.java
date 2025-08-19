package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766230Tus {
    public final Bitmap LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C766230Tus)) {
            return false;
        }
        C766230Tus c766230Tus = (C766230Tus) obj;
        return Intrinsics.areEqual(this.LIZ, c766230Tus.LIZ) && this.LIZIZ == c766230Tus.LIZIZ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorUpdateData(bitmap=");
        sb.append(this.LIZ);
        sb.append(", isRecommendFrame=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C766230Tus(Bitmap bitmap, boolean z) {
        this.LIZ = bitmap;
        this.LIZIZ = z;
    }
}
