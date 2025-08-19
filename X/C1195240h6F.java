package X;

import Y.AObjectS82S0200000_26;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195240h6F extends C1195500h6f {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3040m;
    public final NextLiveData<Boolean> n;
    public final int o;

    public C1195240h6F() {
        this(null, 3);
    }

    @Override // X.C1195500h6f
    public final Integer LJIJI() {
        return Integer.valueOf(this.o);
    }

    @Override // X.C1195500h6f
    public final void LJIJJ() {
        super.LJIJJ();
        this.f3040m = true;
    }

    public final void LJJ() {
        FrameLayout frameLayout;
        ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion;
        if (!this.l) {
            return;
        }
        this.n.postValue(Boolean.FALSE);
        if (!this.f3040m && (frameLayout = this.f) != null && (iSearchFeelGoodEntranceViewCompanion = this.g) != null) {
            iSearchFeelGoodEntranceViewCompanion.showEntrance(frameLayout, LJIJI());
        }
    }

    public final void LJIL(FeelGoodEntranceParams feelGoodEntranceParams) {
        super.LJIJJLI(feelGoodEntranceParams);
        this.f3040m = false;
    }

    @Override // X.C1195500h6f
    public final void LJIJJLI(FeelGoodEntranceParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.l) {
            return;
        }
        if (this.n.getValue() != null && !Intrinsics.areEqual(this.n.getValue(), Boolean.FALSE)) {
            Fragment fragment = this.h;
            if (fragment != null) {
                this.n.observe(fragment, new AObjectS82S0200000_26(params, this, 25));
                return;
            }
            return;
        }
        super.LJIJJLI(params);
        this.f3040m = false;
    }

    public C1195240h6F(String str, int i) {
        super(null, (i & 2) != 0 ? null : str);
        this.l = true;
        this.f3040m = true;
        this.n = new NextLiveData<>();
        this.o = View.generateViewId();
    }
}
