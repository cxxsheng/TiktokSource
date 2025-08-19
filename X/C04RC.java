package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04RC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RC {
    public final Bitmap LIZ = null;
    public final Disposable LIZIZ = null;
    public final boolean LIZJ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04RC)) {
            return false;
        }
        C04RC c04rc = (C04RC) obj;
        return Intrinsics.areEqual(this.LIZ, c04rc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04rc.LIZIZ) && this.LIZJ == c04rc.LIZJ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Disposable disposable = this.LIZIZ;
        return ((iHashCode + (disposable != null ? disposable.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadStatus(bitmap=");
        sb.append(this.LIZ);
        sb.append(", dataSource=");
        sb.append(this.LIZIZ);
        sb.append(", isLoading=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
