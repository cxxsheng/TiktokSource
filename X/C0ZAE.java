package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAE {
    public final C1178160geh LIZ;
    public final C0Z65 LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Activity LJI;
    public final C0ZAH LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ, Long.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZAE) {
            return CheckNpe.checkEqual(((C0ZAE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkipPreviewedData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0ZAE(C1178160geh searchKeywordChangeViewModel, C0Z65 mFeedContainerEngine, int i, int i2, FragmentActivity activity, C0ZAH toastPopWindow, int i3) {
        Lazy lazy = SearchTools.LIZ;
        String strLJIILIIL = SearchTools.LJIILIIL(R.string.__res_0x7f117990);
        strLJIILIIL = strLJIILIIL == null ? "" : strLJIILIIL;
        Intrinsics.checkNotNullParameter(searchKeywordChangeViewModel, "searchKeywordChangeViewModel");
        Intrinsics.checkNotNullParameter(mFeedContainerEngine, "mFeedContainerEngine");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toastPopWindow, "toastPopWindow");
        this.LIZ = searchKeywordChangeViewModel;
        this.LIZIZ = mFeedContainerEngine;
        this.LIZJ = 999;
        this.LIZLLL = i;
        this.LJ = 0;
        this.LJFF = i2;
        this.LJI = activity;
        this.LJII = toastPopWindow;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = strLJIILIIL;
        this.LJIIJ = PageSessionHandleDelay.DEFAULT;
    }
}
