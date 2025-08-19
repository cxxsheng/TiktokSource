package X;

import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316560CMh {
    public final Map<Long, RoomLinkerContent> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C316560CMh)) {
            return false;
        }
        C316560CMh c316560CMh = (C316560CMh) obj;
        return Intrinsics.areEqual(this.LIZ, c316560CMh.LIZ) && this.LIZIZ == c316560CMh.LIZIZ && this.LIZJ == c316560CMh.LIZJ;
    }

    public final int hashCode() {
        Map<Long, RoomLinkerContent> map = this.LIZ;
        return ((((map == null ? 0 : map.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkInteractAudienceParams(linkerContentMap=");
        sb.append(this.LIZ);
        sb.append(", inviterWithAudience=");
        sb.append(this.LIZIZ);
        sb.append(", inviteeWithAudience=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C316560CMh() {
        this(null, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C316560CMh(Map<Long, ? extends RoomLinkerContent> map, boolean z, boolean z2) {
        this.LIZ = map;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
