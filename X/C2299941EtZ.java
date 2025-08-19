package X;

import io.noties.markwon.image.ImageSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299941EtZ {
    public static boolean LIZ(ImageSize.Dimension dimension, ImageSize.Dimension dimension2) {
        if (dimension == null && dimension2 == null) {
            return true;
        }
        if (dimension != null && dimension2 != null && dimension.value == dimension2.value && Intrinsics.areEqual(dimension.unit, dimension2.unit)) {
            return true;
        }
        return false;
    }
}
