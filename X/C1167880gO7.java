package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167880gO7 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final SearchAdvanceNetRequestPresenter.ResultType LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Lazy LJI;
    public Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1167880gO7)) {
            return false;
        }
        C1167880gO7 c1167880gO7 = (C1167880gO7) obj;
        return this.LIZ == c1167880gO7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1167880gO7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1167880gO7.LIZJ) && this.LIZLLL == c1167880gO7.LIZLLL && this.LJ == c1167880gO7.LJ && Intrinsics.areEqual(this.LJFF, c1167880gO7.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", dataSource=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", fromTouchPrefetch=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SuggestWordResponse LIZ() {
        return (SuggestWordResponse) this.LJI.getValue();
    }

    public C1167880gO7(int i, String str, String dataSource, SearchAdvanceNetRequestPresenter.ResultType type, boolean z, String scene, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        dataSource = (i2 & 4) != 0 ? "" : dataSource;
        type = (i2 & 8) != 0 ? SearchAdvanceNetRequestPresenter.ResultType.GUESS_WORDS : type;
        z = (i2 & 16) != 0 ? false : z;
        scene = (i2 & 32) != 0 ? "" : scene;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = dataSource;
        this.LIZLLL = type;
        this.LJ = z;
        this.LJFF = scene;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 119));
    }
}
