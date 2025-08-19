package X;

import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Veq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807250Veq {
    public final PadRightSafeAreaClazz LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C807250Veq) {
            return CheckNpe.checkEqual(((C807250Veq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadRightSafeAreaWithHeight:%s,%s", LIZ());
    }

    public C807250Veq(PadRightSafeAreaClazz sizeClazz, float f) {
        Intrinsics.checkNotNullParameter(sizeClazz, "sizeClazz");
        this.LIZ = sizeClazz;
        this.LIZIZ = f;
    }
}
