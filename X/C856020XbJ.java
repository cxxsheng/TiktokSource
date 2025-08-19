package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856020XbJ {
    public final C112J LIZ;
    public final String LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C856020XbJ)) {
            return false;
        }
        C856020XbJ c856020XbJ = (C856020XbJ) obj;
        return Intrinsics.areEqual(this.LIZ, c856020XbJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c856020XbJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c856020XbJ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnForceShowPopViewParam(context=");
        sb.append(this.LIZ);
        sb.append(", registryId=");
        sb.append(this.LIZIZ);
        sb.append(", popView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C856020XbJ(C112J context, String registryId, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        this.LIZ = context;
        this.LIZIZ = registryId;
        this.LIZJ = obj;
    }
}
