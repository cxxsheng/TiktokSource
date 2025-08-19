package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409950Fva {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409950Fva)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDownloadStatus(musicId=");
        sb.append((String) null);
        sb.append(", status=");
        sb.append(0);
        sb.append(", percent=");
        sb.append(0);
        sb.append(", errorMsg=");
        sb.append(0);
        sb.append(", toVideoProgress=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
