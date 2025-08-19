package X;

import Y.AObjectS108S1100000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897960Z4l extends C897970Z4m implements C0ZHJ {
    public final String e = null;
    public C0Z14 f;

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

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.f = C0YSH.LIZ(moduleContext.LIZIZ);
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        C1196770h8i<C0ZJ2> c1196770h8i;
        C0ZHR c0zhr;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        String tabType = this.e;
        if (tabType == null) {
            InterfaceC897940Z4j interfaceC897940Z4j = this.d;
            tabType = null;
            if ((interfaceC897940Z4j instanceof C0ZHR) && (c0zhr = (C0ZHR) interfaceC897940Z4j) != null && (buildSearchTabConfigLJIIIZ = c0zhr.LJIIIZ()) != null) {
                tabType = buildSearchTabConfigLJIIIZ.getTabType();
            }
        }
        C896080Yyp c896080YypLIZ = SearchBulletSurlConf.LIZ(tabType);
        if (c896080YypLIZ != null && c896080YypLIZ.LIZLLL() && (c1196770h8i = LJIILLIIL().LJII) != null) {
            LifecycleOwner viewLifecycleOwner = LJIILLIIL().LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1196770h8i.LIZ(viewLifecycleOwner, new AObjectS108S1100000_21(tabType, this, 1));
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
