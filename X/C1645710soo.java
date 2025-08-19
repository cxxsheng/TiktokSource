package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0soo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645710soo {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public C1645710soo() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1645710soo) {
            return CheckNpe.checkEqual(((C1645710soo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadTypeCount:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1645710soo(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
    }

    public final void LIZ(IAssetsModel assetsModel) {
        Intrinsics.checkNotNullParameter(assetsModel, "assetsModel");
        int downloadType = assetsModel.getDownloadType();
        if (downloadType != 1) {
            if (downloadType != 2) {
                if (downloadType != 3) {
                    if (downloadType != 4) {
                        this.LJ++;
                        return;
                    } else {
                        this.LIZLLL++;
                        return;
                    }
                }
                this.LIZJ++;
                return;
            }
            this.LIZIZ++;
            return;
        }
        this.LIZ++;
    }
}
