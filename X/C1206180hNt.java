package X;

import android.util.Size;
import com.ss.android.ugc.aweme.search.ai.basecore.utils.AiImageHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206180hNt {
    public final AiImageHelper.ImageRatioState LIZ;
    public final Size LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1206180hNt) {
            return CheckNpe.checkEqual(((C1206180hNt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiImageHelper$ImageSizeState:%s,%s", LIZ());
    }

    public C1206180hNt(AiImageHelper.ImageRatioState imageRatioState, Size sizeDp) {
        Intrinsics.checkNotNullParameter(imageRatioState, "imageRatioState");
        Intrinsics.checkNotNullParameter(sizeDp, "sizeDp");
        this.LIZ = imageRatioState;
        this.LIZIZ = sizeDp;
    }
}
