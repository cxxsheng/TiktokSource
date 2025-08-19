package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533820puL {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1533820puL) {
            return CheckNpe.checkEqual(((C1533820puL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicComponentDecodeRequest:%s,%s", LIZ());
    }

    public C1533820puL(String scene, String url) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = scene;
        this.LIZIZ = url;
    }
}
