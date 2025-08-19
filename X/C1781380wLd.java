package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781380wLd {
    public final Uri LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1781380wLd)) {
            return false;
        }
        C1781380wLd c1781380wLd = (C1781380wLd) obj;
        return Intrinsics.areEqual(this.LIZ, c1781380wLd.LIZ) && this.LIZIZ == c1781380wLd.LIZIZ;
    }

    public final int hashCode() {
        Uri uri = this.LIZ;
        return ((uri == null ? 0 : uri.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaUploadEvent(uri=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1781380wLd(int i, Uri uri) {
        this.LIZ = uri;
        this.LIZIZ = i;
    }
}
