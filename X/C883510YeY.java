package X;

import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883510YeY {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public C883510YeY() {
        this(null, 0, false, false, 31);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C883510YeY(String changeScene, int i, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            if (MixMultiColumnExperiment.LIZIZ) {
                i = 2;
            } else {
                i = 1;
            }
        }
        z = (i2 & 2) != 0 ? false : z;
        changeScene = (i2 & 8) != 0 ? "" : changeScene;
        z2 = (i2 & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(changeScene, "changeScene");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = changeScene;
        this.LIZLLL = z2;
    }
}
