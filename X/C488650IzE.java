package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488650IzE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488650IzE)) {
            return false;
        }
        C488650IzE c488650IzE = (C488650IzE) obj;
        return Intrinsics.areEqual(this.LIZ, c488650IzE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c488650IzE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c488650IzE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c488650IzE.LIZLLL) && Intrinsics.areEqual(this.LJ, c488650IzE.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMountAppInfo(appId=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(", appIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", homePath=");
        sb.append(this.LIZLLL);
        sb.append(", token=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C488650IzE(String appId, String appName, String appIconUrl, String homePath, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appIconUrl, "appIconUrl");
        Intrinsics.checkNotNullParameter(homePath, "homePath");
        this.LIZ = appId;
        this.LIZIZ = appName;
        this.LIZJ = appIconUrl;
        this.LIZLLL = homePath;
        this.LJ = str;
    }
}
