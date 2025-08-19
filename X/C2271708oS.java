package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2271708oS {
    public final String LIZ;
    public final Float LIZIZ;
    public final Boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2271708oS() {
        this((Float) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2271708oS)) {
            return false;
        }
        C2271708oS c2271708oS = (C2271708oS) obj;
        return Intrinsics.areEqual(this.LIZ, c2271708oS.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2271708oS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2271708oS.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSpeedPlayConfigItem(name=");
        sb.append(this.LIZ);
        sb.append(", speed=");
        sb.append(this.LIZIZ);
        sb.append(", isSelect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2271708oS(Float f, String str, int i) {
        this((Boolean) null, (i & 2) != 0 ? null : f, (i & 1) != 0 ? null : str);
    }

    public C2271708oS(Boolean bool, Float f, String str) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = bool;
    }
}
