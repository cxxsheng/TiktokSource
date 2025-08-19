package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715600RvP {
    public final String LIZ;
    public final int LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C715600RvP)) {
            return false;
        }
        C715600RvP c715600RvP = (C715600RvP) obj;
        return Intrinsics.areEqual(this.LIZ, c715600RvP.LIZ) && this.LIZIZ == c715600RvP.LIZIZ && Intrinsics.areEqual(this.LIZJ, c715600RvP.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageItemAction(type=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C715600RvP(String type, int i, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = obj;
    }

    public /* synthetic */ C715600RvP(String str, User user, int i) {
        this(str, 0, (i & 4) != 0 ? null : user);
    }
}
