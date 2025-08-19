package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1H, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1H {
    public final Uri LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0M1H) && Intrinsics.areEqual(this.LIZ, ((C0M1H) obj).LIZ);
    }

    public final int hashCode() {
        Uri uri = this.LIZ;
        if (uri == null) {
            return 0;
        }
        return uri.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMediaChangeEvent(changeUri=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0M1H(Uri uri) {
        this.LIZ = uri;
    }
}
