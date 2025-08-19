package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919160zvr {
    public final String LIZ;
    public final C19629911kM LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919160zvr)) {
            return false;
        }
        C1919160zvr c1919160zvr = (C1919160zvr) obj;
        return Intrinsics.areEqual(this.LIZ, c1919160zvr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919160zvr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919160zvr.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19629911kM c19629911kM = this.LIZIZ;
        return ((iHashCode + (c19629911kM == null ? 0 : c19629911kM.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppLaunchParams(location=");
        sb.append(this.LIZ);
        sb.append(", liveInfo=");
        sb.append(this.LIZIZ);
        sb.append(", bdpLogExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919160zvr(String location, C19629911kM c19629911kM, Map<String, String> bdpLogExtra) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(bdpLogExtra, "bdpLogExtra");
        this.LIZ = location;
        this.LIZIZ = c19629911kM;
        this.LIZJ = bdpLogExtra;
    }
}
