package X;

import android.app.Application;
import android.util.DisplayMetrics;
import com.bytedance.android.replay.ReplayContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNS {
    public final C0XNV LIZ;
    public final List<C437370Gyi> LIZIZ;

    public final C0XNV LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        Application application = ReplayContext.LIZ;
        DisplayMetrics displayMetrics = ReplayContext.LIZ.getResources().getDisplayMetrics();
        int[] iArr = {displayMetrics.widthPixels, displayMetrics.heightPixels};
        return ReplayContext.LJII.LIZIZ + ',' + ReplayContext.LJII.LIZJ + ',' + ReplayContext.LJII.LIZ + ',' + ReplayContext.LJII.LIZLLL + ',' + ReplayContext.LJII.LJ + ',' + iArr[0] + ", " + iArr[1];
    }

    public C0XNS(C0XNV origin, List<C437370Gyi> customizedInfo) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(customizedInfo, "customizedInfo");
        this.LIZ = origin;
        this.LIZIZ = customizedInfo;
    }
}
