package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08yR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2333608yR {
    public final String LIZ;
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2333608yR)) {
            return false;
        }
        C2333608yR c2333608yR = (C2333608yR) obj;
        return Intrinsics.areEqual(this.LIZ, c2333608yR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2333608yR.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlPathEntry(url=");
        sb.append(this.LIZ);
        sb.append(", localPath=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2333608yR(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = "";
    }
}
