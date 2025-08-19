package X;

import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.PadBottomTabOptExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682020tlN {
    public static int LIZ(Boolean bool, int i, Boolean bool2) {
        float fLJ;
        if (i != 0) {
            if (i == 1) {
                if (((Number) PadBottomTabOptExperiment.LIZ.getValue()).intValue() != 0) {
                    fLJ = DuxUnitExtensionKt.LJ(4);
                } else if (!Intrinsics.areEqual(bool, Boolean.FALSE) && !Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                    fLJ = DuxUnitExtensionKt.LJ(9);
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else if (((Number) PadBottomTabOptExperiment.LIZ.getValue()).intValue() != 0) {
            fLJ = DuxUnitExtensionKt.LJ(4);
        } else if (!Intrinsics.areEqual(bool, Boolean.FALSE) && !Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            fLJ = DuxUnitExtensionKt.LJ(9);
        } else {
            return 0;
        }
        return (int) fLJ;
    }
}
