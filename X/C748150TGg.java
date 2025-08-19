package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748150TGg {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C748150TGg) {
            return CheckNpe.checkEqual(((C748150TGg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniCoverUpgradeUploadResult:%s,%s,%s", LIZ());
    }

    public C748150TGg(String imageTosKey, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageTosKey, "imageTosKey");
        this.LIZ = imageTosKey;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
