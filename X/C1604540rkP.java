package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604540rkP {
    public final String LIZ;
    public final IAssetsModel LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1604540rkP) {
            return CheckNpe.checkEqual(((C1604540rkP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevenueUtils$AssetDownloadInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1604540rkP(String path, IAssetsModel model, long j, long j2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = path;
        this.LIZIZ = model;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = z2;
    }
}
