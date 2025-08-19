package X;

import com.im.platform.PlatformAbility;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572360MQd {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(Pair size) {
        Intrinsics.checkNotNullParameter(size, "size");
        if (PlatformAbility.LIZIZ.getFont().LJII()) {
            return size;
        }
        return new Pair(Integer.valueOf((int) (((Number) size.getFirst()).floatValue() * 1.3f)), Integer.valueOf((int) (((Number) size.getSecond()).floatValue() * 1.3f)));
    }
}
