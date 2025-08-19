package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376340loL {
    public AigcTaskType LIZ;
    public List<C1377720lqZ> LIZIZ;
    public AbstractC420440GTv LIZJ;
    public C1376520lod LIZLLL;
    public C745600T6l LJ;

    public C1376340loL() {
        this(null);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376340loL) {
            return CheckNpe.checkEqual(((C1376340loL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskModel$Builder:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final C1376360loN LIZ() {
        return new C1376360loN(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public C1376340loL(Object obj) {
        AigcTaskType aigcTaskType = AigcTaskType.ERASE_UPLOAD_SOURCE;
        List<C1377720lqZ> materials = CollectionsKt__CollectionsKt.emptyList();
        C0GU9 c0gu9 = new C0GU9(0);
        C1376520lod c1376520lod = new C1376520lod((C1376530loe) null, (C1376540lof) null, 7);
        C745600T6l c745600T6l = new C745600T6l();
        Intrinsics.checkNotNullParameter(aigcTaskType, "aigcTaskType");
        Intrinsics.checkNotNullParameter(materials, "materials");
        this.LIZ = aigcTaskType;
        this.LIZIZ = materials;
        this.LIZJ = c0gu9;
        this.LIZLLL = c1376520lod;
        this.LJ = c745600T6l;
    }
}
