package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.infosticker.repository.api.SearchStickerState;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355600lGt {
    public final SearchStickerState LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355600lGt) {
            return CheckNpe.checkEqual(((C1355600lGt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchStickerInfo:%s,%s", LIZ());
    }

    public C1355600lGt(SearchStickerState state, String filePath) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = state;
        this.LIZIZ = filePath;
    }
}
