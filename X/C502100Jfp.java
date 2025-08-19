package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502100Jfp<T> {
    public final String LIZ;
    public final Class<T> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502100Jfp) {
            return CheckNpe.checkEqual(((C502100Jfp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentScene:%s,%s", LIZ());
    }

    public C502100Jfp(String name, Class<T> sceneClass) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sceneClass, "sceneClass");
        this.LIZ = name;
        this.LIZIZ = sceneClass;
    }
}
