package X;

import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1B7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204081B7z {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C2204081B7z() {
        this(7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2204081B7z) {
            return CheckNpe.checkEqual(((C2204081B7z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentPadding:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2204081B7z(int i) {
        int iLJJIJ;
        boolean z;
        if ((i & 1) != 0) {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (!iPadCommonServiceDelegate.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                iLJJIJ = 4;
            } else {
                iLJJIJ = iPadCommonServiceDelegate.LJJIJ();
            }
        } else {
            iLJJIJ = 0;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(iLJJIJ, z, (i & 4) != 0);
    }

    public C2204081B7z(int i, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
