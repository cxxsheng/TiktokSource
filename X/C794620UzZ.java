package X;

import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794620UzZ {
    public final Word LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C794620UzZ) {
            return CheckNpe.checkEqual(((C794620UzZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchBarWordCacheManager$CachedWord:%s,%s,%s,%s", LIZ());
    }

    public C794620UzZ(Word word, String logId, String uid, String poiCity) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(poiCity, "poiCity");
        this.LIZ = word;
        this.LIZIZ = logId;
        this.LIZJ = uid;
        this.LIZLLL = poiCity;
    }
}
