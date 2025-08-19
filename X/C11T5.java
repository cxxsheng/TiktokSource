package X;

import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11T5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11T5 {
    public final String LIZ;
    public final String LIZIZ;
    public final CustomInstallInfo LIZJ;
    public int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11T5)) {
            return false;
        }
        C11T5 c11t5 = (C11T5) obj;
        return Intrinsics.areEqual(this.LIZ, c11t5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11t5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11t5.LIZJ) && this.LIZLLL == c11t5.LIZLLL && this.LJ == c11t5.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        CustomInstallInfo customInstallInfo = this.LIZJ;
        return ((((iHashCode + (customInstallInfo == null ? 0 : customInstallInfo.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionInstallParams(pkgName=");
        sb.append(this.LIZ);
        sb.append(", downloadFilePath=");
        sb.append(this.LIZIZ);
        sb.append(", customInstallInfo=");
        sb.append(this.LIZJ);
        sb.append(", progressData=");
        sb.append(this.LIZLLL);
        sb.append(", sessionId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11T5(String pkgName, String downloadFilePath, CustomInstallInfo customInstallInfo, int i, int i2) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(downloadFilePath, "downloadFilePath");
        this.LIZ = pkgName;
        this.LIZIZ = downloadFilePath;
        this.LIZJ = customInstallInfo;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
