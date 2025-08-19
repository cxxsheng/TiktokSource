package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829980WaP implements InterfaceC830000WaR {
    public final String LIZ;
    public C537390Kve LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C829980WaP)) {
            return false;
        }
        C829980WaP c829980WaP = (C829980WaP) obj;
        return Intrinsics.areEqual(this.LIZ, c829980WaP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c829980WaP.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C537390Kve c537390Kve = this.LIZIZ;
        return iHashCode + (c537390Kve == null ? 0 : c537390Kve.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveImageData(url=");
        sb.append(this.LIZ);
        sb.append(", listener=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC830000WaR
    public final C537390Kve getListener() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC830000WaR
    public final String getUrl() {
        return this.LIZ;
    }

    public C829980WaP(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = null;
    }
}
