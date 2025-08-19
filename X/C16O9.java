package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16O9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16O9 {
    public final DitoPage LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16O9) {
            return CheckNpe.checkEqual(((C16O9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoPageCacheInfo:%s,%s,%s", LIZ());
    }

    public C16O9(DitoPage ditoPage, boolean z, String scene) {
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = ditoPage;
        this.LIZIZ = z;
        this.LIZJ = scene;
    }

    public /* synthetic */ C16O9(DitoPage ditoPage, boolean z, String str, int i) {
        this(ditoPage, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str);
    }
}
