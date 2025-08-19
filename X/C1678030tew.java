package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678030tew {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1678030tew() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1678030tew)) {
            return false;
        }
        C1678030tew c1678030tew = (C1678030tew) obj;
        return Intrinsics.areEqual(this.LIZ, c1678030tew.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1678030tew.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1678030tew.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryDetailLauncherMobParams(eventType=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1678030tew(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = null;
    }
}
