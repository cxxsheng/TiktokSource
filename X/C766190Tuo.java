package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766190Tuo {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766190Tuo) {
            return CheckNpe.checkEqual(((C766190Tuo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendCoverViewInfo:%s,%s,%s,%s", LIZ());
    }

    public C766190Tuo(String imageUrl, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.LIZ = imageUrl;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
    }
}
