package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238980iEn {
    public final Uri LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1238980iEn)) {
            return false;
        }
        C1238980iEn c1238980iEn = (C1238980iEn) obj;
        return Intrinsics.areEqual(this.LIZ, c1238980iEn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1238980iEn.LIZIZ);
    }

    public final int hashCode() {
        Uri uri = this.LIZ;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Input(uri=");
        sb.append(this.LIZ);
        sb.append(", fromPush=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1238980iEn(Uri uri, Boolean bool) {
        this.LIZ = uri;
        this.LIZIZ = bool;
    }
}
