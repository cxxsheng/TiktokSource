package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRQ {
    public final MusicPanel LIZ;
    public final HashMap<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PRQ)) {
            return false;
        }
        C0PRQ c0prq = (C0PRQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0prq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0prq.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        HashMap<String, String> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddSongParam(musicPanel=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PRQ(MusicPanel musicPanel, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        this.LIZ = musicPanel;
        this.LIZIZ = map;
    }
}
