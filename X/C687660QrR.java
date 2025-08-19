package X;

import android.view.animation.Animation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687660QrR {
    public final Animation LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C687660QrR) {
            return CheckNpe.checkEqual(((C687660QrR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnAnimVisibilityChanged:%s,%s", LIZ());
    }

    public C687660QrR(Animation anim, boolean z) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.LIZ = anim;
        this.LIZIZ = z;
    }
}
