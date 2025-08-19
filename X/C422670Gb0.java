package X;

import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422670Gb0 {
    public static final float LIZ() {
        return LJ() / 2;
    }

    public static final float LIZIZ() {
        return LJFF() / 2;
    }

    public static final float LIZJ() {
        return 1 - (LJ() / 2);
    }

    public static final float LIZLLL() {
        return 1 - (LJFF() / 2);
    }

    public static final float LJ() {
        Float cropX = StudioLivePhotoCompileSwitch.LIZ().getCropX();
        if (cropX != null) {
            return cropX.floatValue();
        }
        return 0.0f;
    }

    public static final float LJFF() {
        Float cropY = StudioLivePhotoCompileSwitch.LIZ().getCropY();
        if (cropY != null) {
            return cropY.floatValue();
        }
        return 0.0f;
    }

    public static final boolean LJII(float f, float f2) {
        if (Math.abs(f - f2) <= 1.0E-5f) {
            return true;
        }
        return false;
    }

    public static final Pair<Float, Float> LJI(Float f, Float f2) {
        if (f == null || f2 == null) {
            return null;
        }
        if (Intrinsics.areEqual(f, 0.0f) && Intrinsics.areEqual(f2, 0.0f)) {
            return null;
        }
        return TuplesKt.to(f, f2);
    }
}
