package X;

import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729010Sbw {
    public final GeneralPostLoadingStatus LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final C348201Gr LJ;
    public final String LJFF;

    public C729010Sbw() {
        this(null, 63);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C729010Sbw) {
            return CheckNpe.checkEqual(((C729010Sbw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralPostLoadingState:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C729010Sbw(GeneralPostLoadingStatus generalPostLoadingStatus, int i) {
        Pair pair;
        C348201Gr c348201Gr;
        GeneralPostLoadingStatus generalPostLoadingStatus2 = (i & 1) != 0 ? GeneralPostLoadingStatus.LOADING : generalPostLoadingStatus;
        if ((i & 8) != 0) {
            pair = new Pair(0, 0);
        } else {
            pair = null;
        }
        if ((i & 16) != 0) {
            c348201Gr = new Object() { // from class: X.01Gr
                public final int LIZ = 0;
                public final int LIZIZ = 0;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C348201Gr) {
                        return CheckNpe.checkEqual(((C348201Gr) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("GeneralPostRenderInfo:%s,%s", LIZ());
                }
            };
        } else {
            c348201Gr = null;
        }
        this(generalPostLoadingStatus2, 0, 0, pair, c348201Gr, (i & 32) != 0 ? "" : null);
    }

    public C729010Sbw(GeneralPostLoadingStatus loadingStatus, int i, int i2, Pair<Integer, Integer> surfaceSize, C348201Gr renderInfo, String resourcePath) {
        Intrinsics.checkNotNullParameter(loadingStatus, "loadingStatus");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        this.LIZ = loadingStatus;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = surfaceSize;
        this.LJ = renderInfo;
        this.LJFF = resourcePath;
    }

    public static C729010Sbw LIZ(C729010Sbw c729010Sbw, GeneralPostLoadingStatus generalPostLoadingStatus, int i, int i2, Pair pair, String str, int i3) {
        C348201Gr renderInfo;
        String resourcePath = str;
        Pair surfaceSize = pair;
        int i4 = i2;
        int i5 = i;
        GeneralPostLoadingStatus loadingStatus = generalPostLoadingStatus;
        if ((i3 & 1) != 0) {
            loadingStatus = c729010Sbw.LIZ;
        }
        if ((i3 & 2) != 0) {
            i5 = c729010Sbw.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i4 = c729010Sbw.LIZJ;
        }
        if ((i3 & 8) != 0) {
            surfaceSize = c729010Sbw.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            renderInfo = c729010Sbw.LJ;
        } else {
            renderInfo = null;
        }
        if ((i3 & 32) != 0) {
            resourcePath = c729010Sbw.LJFF;
        }
        c729010Sbw.getClass();
        Intrinsics.checkNotNullParameter(loadingStatus, "loadingStatus");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        return new C729010Sbw(loadingStatus, i5, i4, surfaceSize, renderInfo, resourcePath);
    }
}
