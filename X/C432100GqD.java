package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432100GqD {
    public final AVMusic LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C432100GqD) && Intrinsics.areEqual(this.LIZ, ((C432100GqD) obj).LIZ);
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

    public C432100GqD(AVMusic aVMusic) {
        this.LIZ = aVMusic;
    }
}
