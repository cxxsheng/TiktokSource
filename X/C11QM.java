package X;

import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11QM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QM {
    public final String LIZ;
    public final C1296280jjD LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11QM)) {
            return false;
        }
        C11QM c11qm = (C11QM) obj;
        return Intrinsics.areEqual(this.LIZ, c11qm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11qm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstallPkg(openUrl=");
        sb.append(this.LIZ);
        sb.append(", pkgInstallDTO=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (UtilsKt.LIZIZ(this.LIZIZ.LIZ) && this.LIZIZ.LIZIZ) {
            return true;
        }
        return false;
    }

    public C11QM(String str, C1296280jjD pkgInstallDTO) {
        Intrinsics.checkNotNullParameter(pkgInstallDTO, "pkgInstallDTO");
        this.LIZ = str;
        this.LIZIZ = pkgInstallDTO;
    }
}
