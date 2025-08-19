package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10O7, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10O7 {
    public final CollectCategoryViewModel.State LIZ;
    public final List<C19269810Kf> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10O7)) {
            return false;
        }
        C10O7 c10o7 = (C10O7) obj;
        return this.LIZ == c10o7.LIZ && Intrinsics.areEqual(this.LIZIZ, c10o7.LIZIZ) && this.LIZJ == c10o7.LIZJ && this.LIZLLL == c10o7.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C19269810Kf> list = this.LIZIZ;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabCategoryResult(state=");
        sb.append(this.LIZ);
        sb.append(", tabsDataList=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(", collectionLandingTab=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C10O7(CollectCategoryViewModel.State state, int i, int i2) {
        this(state, null, (i2 & 4) != 0 ? -1 : i, (i2 & 8) == 0 ? 0 : -1);
    }

    public C10O7(CollectCategoryViewModel.State state, List<C19269810Kf> list, int i, int i2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
