package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238990iEo {
    public final Uri LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1238990iEo) && Intrinsics.areEqual(this.LIZ, ((C1238990iEo) obj).LIZ);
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
        sb.append("LivePushPreloadParams(uri=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1238990iEo(Uri uri) {
        this.LIZ = uri;
    }
}
