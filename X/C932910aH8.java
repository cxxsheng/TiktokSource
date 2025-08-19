package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932910aH8 implements InterfaceC932940aHB {
    public final List<C930450aDA> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C932910aH8() {
        this(null, false, false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932910aH8)) {
            return false;
        }
        C932910aH8 c932910aH8 = (C932910aH8) obj;
        return Intrinsics.areEqual(this.LIZ, c932910aH8.LIZ) && this.LIZIZ == c932910aH8.LIZIZ && this.LIZJ == c932910aH8.LIZJ;
    }

    public final int hashCode() {
        List<C930450aDA> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalPasterData(pasterList=");
        sb.append(this.LIZ);
        sb.append(", consumed=");
        sb.append(this.LIZIZ);
        sb.append(", fromInit=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C932910aH8(List list, boolean z, boolean z2, int i) {
        list = (i & 1) != 0 ? null : list;
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
