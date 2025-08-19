package X;

import com.ss.android.ugc.aweme.hotspot.xtab.common.FoldSkyLightOnceStatus;

/* renamed from: X.1B1Y, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1Y {
    public static boolean LIZ;
    public static FoldSkyLightOnceStatus LIZIZ = FoldSkyLightOnceStatus.NOT_SET;
    public static boolean LIZJ;

    public static boolean LIZ() {
        if (LIZ || LIZIZ == FoldSkyLightOnceStatus.FOLD_SKY_LIGHT) {
            return true;
        }
        return false;
    }
}
