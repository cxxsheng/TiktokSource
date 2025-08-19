package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977050bQK {
    public final Lifecycle LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C977050bQK) {
            return CheckNpe.checkEqual(((C977050bQK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuessLikePerfManager$PageKey:%s,%s", LIZ());
    }

    public C977050bQK(Lifecycle lifecycle, String scene) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = lifecycle;
        this.LIZIZ = scene;
    }
}
