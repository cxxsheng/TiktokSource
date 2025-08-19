package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432040Gq7 {
    public final AVMusic LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C432040Gq7) && Intrinsics.areEqual(this.LIZ, ((C432040Gq7) obj).LIZ);
    }

    public final int hashCode() {
        AVMusic aVMusic = this.LIZ;
        if (aVMusic == null) {
            return 0;
        }
        return aVMusic.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicContainer(avMusic=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C432040Gq7(AVMusic aVMusic) {
        this.LIZ = aVMusic;
    }
}
