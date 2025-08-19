package X;

import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882390yyY {
    public final String LIZ;
    public final List<ShootPositionCommon.ShootPosition> LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public C1882390yyY() {
        this(null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882390yyY) {
            return CheckNpe.checkEqual(((C1882390yyY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataSearchManager$SearchParams:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1882390yyY(String str, int i) {
        ArrayList arrayList;
        String str2 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(str2, false, 0L, arrayList);
    }

    public C1882390yyY(String keyword, boolean z, long j, List positionList) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(positionList, "positionList");
        this.LIZ = keyword;
        this.LIZIZ = positionList;
        this.LIZJ = j;
        this.LIZLLL = z;
    }
}
