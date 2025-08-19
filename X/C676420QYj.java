package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676420QYj {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C676420QYj() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C676420QYj) {
            return CheckNpe.checkEqual(((C676420QYj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageDetectData:%s,%s,%s,%s", LIZ());
    }

    public C676420QYj(String imagePath, List scanAlgorithmList) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(scanAlgorithmList, "scanAlgorithmList");
        this.LIZ = imagePath;
        this.LIZIZ = scanAlgorithmList;
        this.LIZJ = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.LIZLLL = OpenOptimizeTakePhotoMaxH.OPTION_H;
    }
}
