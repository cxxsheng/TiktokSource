package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496150JRa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C496150JRa)) {
            return false;
        }
        C496150JRa c496150JRa = (C496150JRa) obj;
        return Intrinsics.areEqual(this.LIZ, c496150JRa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c496150JRa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c496150JRa.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchAppConfig(appName=");
        sb.append(this.LIZ);
        sb.append(", appPackage=");
        sb.append(this.LIZIZ);
        sb.append(", appDownloadUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C496150JRa(String appName, String appPackage, String str) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.LIZ = appName;
        this.LIZIZ = appPackage;
        this.LIZJ = str;
    }
}
