package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UBO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBO {
    public final DAVResource LIZ;
    public final MapStringString LIZIZ;
    public final C0UBQ LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UBO) {
            return CheckNpe.checkEqual(((C0UBO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewNleResourceManager$ResourceData:%s,%s,%s", LIZ());
    }

    public C0UBO(DAVResource davResource, MapStringString extraParam, C0UBQ nleResource) {
        Intrinsics.checkNotNullParameter(davResource, "davResource");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        Intrinsics.checkNotNullParameter(nleResource, "nleResource");
        this.LIZ = davResource;
        this.LIZIZ = extraParam;
        this.LIZJ = nleResource;
    }
}
