package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780150UcE {
    public final String LIZ;
    public final String LIZIZ;
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780150UcE)) {
            return false;
        }
        C780150UcE c780150UcE = (C780150UcE) obj;
        return Intrinsics.areEqual(this.LIZ, c780150UcE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780150UcE.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c780150UcE.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentSpeedData(aid=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", speed=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780150UcE() {
        this("", "", Float.valueOf(1.0f));
    }

    public C780150UcE(String str, String str2, Float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
    }
}
