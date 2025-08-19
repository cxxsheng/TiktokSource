package X;

import Y.AObjectS159S0100000_21;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1195500h6f extends C901390ZHq implements C0ZHJ, InterfaceC900300ZDl {
    public final String d;
    public String e;
    public FrameLayout f;
    public ISearchFeelGoodEntranceViewCompanion g;
    public Fragment h;
    public final ISearchFeelGoodUtils i;
    public String j;
    public String k;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    public Integer LJIJI() {
        return null;
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.InterfaceC900300ZDl
    public final void LJJJJI() {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.h;
        if (fragment != null && (iSearchFeelGoodUtils = this.i) != null) {
            iSearchFeelGoodUtils.LIZIZ(fragment);
        }
    }

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.h;
        if (fragment != null && (iSearchFeelGoodUtils = this.i) != null) {
            iSearchFeelGoodUtils.LIZ(fragment);
        }
    }

    public void LJIJJ() {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        ISearchFeelGoodUtils iSearchFeelGoodUtils2;
        Fragment fragment = this.h;
        if (fragment != null && (iSearchFeelGoodUtils2 = this.i) != null) {
            iSearchFeelGoodUtils2.LJFF(fragment, true);
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && (iSearchFeelGoodUtils = this.i) != null) {
            iSearchFeelGoodUtils.removeFeelGoodEntrance(frameLayout, LJIJI());
        }
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.h = moduleContext.LIZIZ;
        if (this.e == null) {
            ISearchFeelGoodUtils iSearchFeelGoodUtils = this.i;
            if (iSearchFeelGoodUtils != null) {
                strLIZLLL = iSearchFeelGoodUtils.LIZLLL(this.d);
            } else {
                strLIZLLL = null;
            }
            this.e = strLIZLLL;
        }
    }

    public void LJIJJLI(FeelGoodEntranceParams params) {
        Fragment fragment;
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Intrinsics.checkNotNullParameter(params, "params");
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && (fragment = this.h) != null && (iSearchFeelGoodUtils = this.i) != null) {
            iSearchFeelGoodUtils.showFeelGoodView(fragment, frameLayout, params, this.g, LJIJI());
        }
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.h;
        if (fragment != null) {
            if (z) {
                ISearchFeelGoodUtils iSearchFeelGoodUtils2 = this.i;
                if (iSearchFeelGoodUtils2 != null) {
                    iSearchFeelGoodUtils2.LIZ(fragment);
                    return;
                }
                return;
            }
            FrameLayout frameLayout = this.f;
            if (frameLayout != null && (iSearchFeelGoodUtils = this.i) != null) {
                iSearchFeelGoodUtils.hideFeelGoodTips(frameLayout, LJIJI());
            }
            ISearchFeelGoodUtils iSearchFeelGoodUtils3 = this.i;
            if (iSearchFeelGoodUtils3 == null) {
                return;
            }
            iSearchFeelGoodUtils3.LIZIZ(fragment);
        }
    }

    public C1195500h6f(String str, String str2) {
        C1196550h8M c1196550h8MLJIJJ;
        this.d = str;
        this.e = str2;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ();
        } else {
            c1196550h8MLJIJJ = null;
        }
        this.i = c1196550h8MLJIJJ;
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f == null) {
            if (view instanceof FrameLayout) {
                frameLayout = (FrameLayout) view;
            } else {
                frameLayout = null;
            }
            this.f = frameLayout;
        }
        C1196770h8i<C0ZJ6<?>> c1196770h8i = LJIILLIIL().LJIIIIZZ;
        if (c1196770h8i != null) {
            LifecycleOwner viewLifecycleOwner = LJIILLIIL().LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1196770h8i.LIZ(viewLifecycleOwner, new AObjectS164S0100000_26(this, 221));
        }
        C1196770h8i<C0ZJ2> c1196770h8i2 = LJIILLIIL().LJII;
        if (c1196770h8i2 != null) {
            LifecycleOwner viewLifecycleOwner2 = LJIILLIIL().LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c1196770h8i2.LIZ(viewLifecycleOwner2, new AObjectS159S0100000_21(this, 395));
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
