package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376520lod {
    public final C1376530loe LIZ;
    public final C1376540lof LIZIZ;
    public final C1376500lob LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1376520lod() {
        this((C1376530loe) null, (C1376540lof) (0 == true ? 1 : 0), 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376520lod) {
            return CheckNpe.checkEqual(((C1376520lod) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskConfig:%s,%s,%s", LIZ());
    }

    public C1376520lod(C1376530loe uploadConfig, C1376540lof compressConfig, C1376500lob saveConfig) {
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        Intrinsics.checkNotNullParameter(compressConfig, "compressConfig");
        Intrinsics.checkNotNullParameter(saveConfig, "saveConfig");
        this.LIZ = uploadConfig;
        this.LIZIZ = compressConfig;
        this.LIZJ = saveConfig;
    }

    public /* synthetic */ C1376520lod(C1376530loe c1376530loe, C1376540lof c1376540lof, int i) {
        this((i & 1) != 0 ? new C1376530loe(0) : c1376530loe, (i & 2) != 0 ? new C1376540lof((Size) null, 3) : c1376540lof, (i & 4) != 0 ? new C1376500lob(0) : null);
    }
}
