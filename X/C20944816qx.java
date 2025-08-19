package X;

import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20944816qx {
    public final Map<Long, IRoomLinkerContent> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20944816qx)) {
            return false;
        }
        C20944816qx c20944816qx = (C20944816qx) obj;
        return Intrinsics.areEqual(this.LIZ, c20944816qx.LIZ) && this.LIZIZ == c20944816qx.LIZIZ && this.LIZJ == c20944816qx.LIZJ;
    }

    public final int hashCode() {
        Map<Long, IRoomLinkerContent> map = this.LIZ;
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

    public C20944816qx() {
        this(null, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20944816qx(Map<Long, ? extends IRoomLinkerContent> map, boolean z, boolean z2) {
        this.LIZ = map;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
