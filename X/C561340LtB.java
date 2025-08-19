package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561340LtB extends AbstractC547470LSk {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C561340LtB) {
            return CheckNpe.checkEqual(((C561340LtB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotifyGuideStartExposeAction:%s,%s", LIZ());
    }

    public C561340LtB(String contentId, String scene) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = contentId;
        this.LIZIZ = scene;
    }
}
