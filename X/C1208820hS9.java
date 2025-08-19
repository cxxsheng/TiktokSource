package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.DoubleFeedLoadMoreStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208820hS9 {
    public final List<FeedStructModel> LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public DoubleFeedLoadMoreStatus LIZLLL;

    public C1208820hS9() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1208820hS9) {
            return CheckNpe.checkEqual(((C1208820hS9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiLoadMoreLocalBusinessInfo:%s,%s,%s,%s", LIZ());
    }

    public C1208820hS9(Object obj) {
        ArrayList arrayList = new ArrayList();
        DoubleFeedLoadMoreStatus loadMoreStatus = DoubleFeedLoadMoreStatus.NORMAL;
        Intrinsics.checkNotNullParameter(loadMoreStatus, "loadMoreStatus");
        this.LIZ = arrayList;
        this.LIZIZ = true;
        this.LIZJ = 0;
        this.LIZLLL = loadMoreStatus;
    }
}
