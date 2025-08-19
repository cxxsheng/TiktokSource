package X;

import com.bytedance.ies.cutsame.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U14, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U14 {
    public static final boolean LIZ(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (size.height >= size.width) {
            return true;
        }
        return false;
    }
}
