package X;

import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548980LYf {
    public final Object LIZ;
    public final ImageEditBean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final ImageEditBean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548980LYf) {
            return CheckNpe.checkEqual(((C548980LYf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageEditHelper$AttachInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C548980LYf(Object owner, ImageEditBean imageBean, ImageEditBean originImageBean) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(imageBean, "imageBean");
        Intrinsics.checkNotNullParameter(originImageBean, "originImageBean");
        this.LIZ = owner;
        this.LIZIZ = imageBean;
        this.LIZJ = true;
        this.LIZLLL = false;
        this.LJ = originImageBean;
    }
}
