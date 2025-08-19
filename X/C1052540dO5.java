package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.monitor.Business;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052540dO5 {
    public final Business LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052540dO5)) {
            return false;
        }
        C1052540dO5 c1052540dO5 = (C1052540dO5) obj;
        return this.LIZ == c1052540dO5.LIZ && Intrinsics.areEqual(this.LIZIZ, c1052540dO5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1052540dO5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1052540dO5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1052540dO5.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('-');
        sb.append(this.LIZJ);
        sb.append('-');
        sb.append(this.LIZLLL);
        String str = this.LJ;
        if (str != null && str.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('-');
            sb2.append(this.LJ);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1052540dO5(Business business, String str, String str2, String str3) {
        this(business, str, str2, str3, null);
    }

    public C1052540dO5(Business scene, String error, String clz, String method, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = scene;
        this.LIZIZ = error;
        this.LIZJ = clz;
        this.LIZLLL = method;
        this.LJ = str;
    }
}
