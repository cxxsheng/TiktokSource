package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974600bMN {
    public final ModuleName LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C974600bMN) {
            return CheckNpe.checkEqual(((C974600bMN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadInfo:%s,%s,%s,%s", LIZ());
    }

    public C974600bMN(ModuleName moduleName, String url, int i, int i2) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = moduleName;
        this.LIZIZ = url;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
