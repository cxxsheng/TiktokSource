package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264501DdV {
    public final boolean LIZ;
    public final Context LIZIZ;
    public final List<Aweme> LIZJ;
    public final IIMAwemeIdProvider LIZLLL;
    public final InterfaceC1659530tB6 LJ;
    public final InterfaceC2264641Ddj LJFF;
    public boolean LJI;

    public C2264501DdV() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2264501DdV)) {
            return false;
        }
        C2264501DdV c2264501DdV = (C2264501DdV) obj;
        return this.LIZ == c2264501DdV.LIZ && Intrinsics.areEqual(this.LIZIZ, c2264501DdV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2264501DdV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2264501DdV.LIZLLL) && Intrinsics.areEqual(this.LJ, c2264501DdV.LJ) && Intrinsics.areEqual(this.LJFF, c2264501DdV.LJFF) && this.LJI == c2264501DdV.LJI;
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LIZLLL;
        return ((((((iHashCode + (iIMAwemeIdProvider == null ? 0 : iIMAwemeIdProvider.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StepContext(isReverse=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", provider=");
        sb.append(this.LIZLLL);
        sb.append(", feedContext=");
        sb.append(this.LJ);
        sb.append(", view=");
        sb.append(this.LJFF);
        sb.append(", isLoading=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2264501DdV(boolean z, FragmentActivity context, List data, IIMAwemeIdProvider iIMAwemeIdProvider, InterfaceC1659530tB6 feedContext, InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = z;
        this.LIZIZ = context;
        this.LIZJ = data;
        this.LIZLLL = iIMAwemeIdProvider;
        this.LJ = feedContext;
        this.LJFF = view;
        this.LJI = false;
    }
}
