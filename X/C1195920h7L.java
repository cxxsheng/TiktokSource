package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195920h7L implements C0ZHJ, InterfaceC900300ZDl {
    public Fragment a;
    public FrameLayout b;
    public final ISearchFeelGoodUtils c;
    public String d;
    public C1163970gHo e;
    public C1196000h7T f;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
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
        Fragment fragment = this.a;
        if (fragment != null && (iSearchFeelGoodUtils = this.c) != null) {
            iSearchFeelGoodUtils.LIZIZ(fragment);
        }
    }

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.a;
        if (fragment != null && (iSearchFeelGoodUtils = this.c) != null) {
            iSearchFeelGoodUtils.LIZ(fragment);
        }
    }

    public C1195920h7L(String str) {
        C1196550h8M c1196550h8MLJIJJ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ();
        } else {
            c1196550h8MLJIJJ = null;
        }
        this.c = c1196550h8MLJIJJ;
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.a;
        if (fragment != null) {
            if (z) {
                ISearchFeelGoodUtils iSearchFeelGoodUtils2 = this.c;
                if (iSearchFeelGoodUtils2 != null) {
                    iSearchFeelGoodUtils2.LIZ(fragment);
                    return;
                }
                return;
            }
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (iSearchFeelGoodUtils = this.c) != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(iSearchFeelGoodUtils, frameLayout, null, 2, null);
            }
            ISearchFeelGoodUtils iSearchFeelGoodUtils3 = this.c;
            if (iSearchFeelGoodUtils3 == null) {
                return;
            }
            iSearchFeelGoodUtils3.LIZIZ(fragment);
        }
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof FrameLayout) {
            frameLayout = (FrameLayout) view;
        } else {
            frameLayout = null;
        }
        this.b = frameLayout;
        if (frameLayout == null) {
            Lazy lazy = SearchTool.LIZ;
            SearchTool.LIZLLL(new Exception("feelgood need FrameLayout"));
        }
        Fragment fragment = this.a;
        if ((fragment instanceof Fragment) && fragment != null) {
            this.e = (C1163970gHo) ViewModelProviders.of(fragment).get(C1163970gHo.class);
            this.f = (C1196000h7T) ViewModelProviders.of(fragment).get(C1196000h7T.class);
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
