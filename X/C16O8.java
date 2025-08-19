package X;

import com.bytedance.locallife.dito.data.DitoPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16O8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16O8 {
    public final DitoPage LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16O8) {
            return CheckNpe.checkEqual(((C16O8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoPageCacheInfo:%s,%s,%s,%s", LIZ());
    }

    public C16O8(DitoPage ditoPage, boolean z, String scene, String cachePageSecondarySource) {
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cachePageSecondarySource, "cachePageSecondarySource");
        this.LIZ = ditoPage;
        this.LIZIZ = z;
        this.LIZJ = scene;
        this.LIZLLL = cachePageSecondarySource;
    }

    public /* synthetic */ C16O8(DitoPage ditoPage, boolean z, String str, String str2, int i) {
        this(ditoPage, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }
}
