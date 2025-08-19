package X;

import com.bytedance.ies.nleimage.jni.ResourceType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UBQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBQ {
    public final ResourceType LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UBQ) {
            return CheckNpe.checkEqual(((C0UBQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewNleResourceManager$NLEResource:%s,%s,%s", LIZ());
    }

    public C0UBQ(ResourceType type, String resource_id, String effect_id) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(resource_id, "resource_id");
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        this.LIZ = type;
        this.LIZIZ = resource_id;
        this.LIZJ = effect_id;
    }
}
