package X;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0To6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762030To6 {
    public final AspectRatio LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C762030To6) {
            return CheckNpe.checkEqual(((C762030To6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewRatioInfo:%s,%s", LIZ());
    }

    public C762030To6(AspectRatio previewRatio, boolean z) {
        Intrinsics.checkNotNullParameter(previewRatio, "previewRatio");
        this.LIZ = previewRatio;
        this.LIZIZ = z;
    }
}
