package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856010XbI {
    public final C112J LIZ;
    public final InterfaceC19821612aB LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C856010XbI)) {
            return false;
        }
        C856010XbI c856010XbI = (C856010XbI) obj;
        return Intrinsics.areEqual(this.LIZ, c856010XbI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c856010XbI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c856010XbI.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnShowPopViewParam(context=");
        sb.append(this.LIZ);
        sb.append(", registry=");
        sb.append(this.LIZIZ);
        sb.append(", popView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C856010XbI(C112J context, InterfaceC19821612aB registry, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.LIZ = context;
        this.LIZIZ = registry;
        this.LIZJ = obj;
    }
}
