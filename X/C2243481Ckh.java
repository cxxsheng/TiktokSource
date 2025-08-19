package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ckh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243481Ckh {
    public final C112J LIZ;
    public final C2243471Ckg LIZIZ;
    public final InterfaceC856300Xbl LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243481Ckh)) {
            return false;
        }
        C2243481Ckh c2243481Ckh = (C2243481Ckh) obj;
        return Intrinsics.areEqual(this.LIZ, c2243481Ckh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243481Ckh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2243481Ckh.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC856300Xbl interfaceC856300Xbl = this.LIZJ;
        return iHashCode + (interfaceC856300Xbl == null ? 0 : interfaceC856300Xbl.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicPopViewHandlerParam(context=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", popView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2243481Ckh(C112J context, C2243471Ckg config, InterfaceC856300Xbl interfaceC856300Xbl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = config;
        this.LIZJ = interfaceC856300Xbl;
    }
}
