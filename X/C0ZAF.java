package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAF {
    public final SearchTabStatusViewModel LIZ;
    public final C1178160geh LIZIZ;
    public final C0ZAH LIZJ;
    public final LifecycleOwner LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZAF) {
            return CheckNpe.checkEqual(((C0ZAF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkipPreviewedObserveData:%s,%s,%s,%s,%s", LIZ());
    }

    public C0ZAF(SearchTabStatusViewModel mTabStatusChangeModel, C1178160geh searchKeywordChangeViewModel, C0ZAH toastPopWindow, Fragment owner, int i) {
        Intrinsics.checkNotNullParameter(mTabStatusChangeModel, "mTabStatusChangeModel");
        Intrinsics.checkNotNullParameter(searchKeywordChangeViewModel, "searchKeywordChangeViewModel");
        Intrinsics.checkNotNullParameter(toastPopWindow, "toastPopWindow");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = mTabStatusChangeModel;
        this.LIZIZ = searchKeywordChangeViewModel;
        this.LIZJ = toastPopWindow;
        this.LIZLLL = owner;
        this.LJ = i;
    }
}
