package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015670cQc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1015670cQc) {
            return CheckNpe.checkEqual(((C1015670cQc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SaasBtmPageInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1015670cQc() {
        this("", "", "", "", "", false);
    }

    public C1015670cQc(String btmShowId, String pageBtm, String pageId, String instanceId, String lastBtmShowId, boolean z) {
        Intrinsics.checkNotNullParameter(btmShowId, "btmShowId");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(lastBtmShowId, "lastBtmShowId");
        this.LIZ = btmShowId;
        this.LIZIZ = pageBtm;
        this.LIZJ = pageId;
        this.LIZLLL = instanceId;
        this.LJ = lastBtmShowId;
        this.LJFF = z;
    }
}
