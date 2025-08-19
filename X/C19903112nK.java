package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903112nK {
    public final float LIZ;
    public final int LIZIZ;
    public final List<Aweme> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19903112nK) {
            return CheckNpe.checkEqual(((C19903112nK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertAdPredictParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19903112nK(float f, int i, List<? extends Aweme> curAwemeList, String eventType, String extraParams, String slidePredict) {
        Intrinsics.checkNotNullParameter(curAwemeList, "curAwemeList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(slidePredict, "slidePredict");
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = curAwemeList;
        this.LIZLLL = eventType;
        this.LJ = extraParams;
        this.LJFF = slidePredict;
    }

    public /* synthetic */ C19903112nK(float f, int i, List list, String str, String str2, String str3, int i2) {
        this(f, i, list, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) == 0 ? str3 : "");
    }
}
