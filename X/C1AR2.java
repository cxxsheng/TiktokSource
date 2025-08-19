package X;

import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AR2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AR2 {
    @JvmStatic
    public static final float[] LIZ(int i, int i2) {
        float f = i;
        float f2 = i2;
        return f / f2 >= 0.5625f ? new float[]{386.0f, (f2 * 386.0f) / f} : new float[]{(f * 600.0f) / f2, 600.0f};
    }

    @JvmStatic
    public static final Location LIZIZ(Location old, float f) {
        Intrinsics.checkNotNullParameter(old, "old");
        return new Location((int) (old.getLeft() / f), (int) (old.getTop() / f), (int) (old.getWidth() / f), (int) (old.getHeight() / f));
    }
}
