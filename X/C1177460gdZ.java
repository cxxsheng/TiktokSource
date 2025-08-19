package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientShowParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177460gdZ implements InterfaceC1177820ge9 {
    public final CorrectViewAmbientHelper a;
    public FragmentActivity b;

    @Override // X.InterfaceC1177820ge9
    public final void bX0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
    }

    @Override // X.InterfaceC1177820ge9
    public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
    }

    public C1177460gdZ(CorrectViewAmbientHelper correctViewAmbientHelper) {
        this.a = correctViewAmbientHelper;
    }

    @Override // X.InterfaceC1177820ge9
    public final void L51(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        this.b = lifeCycleParams.getContext();
    }

    @Override // X.InterfaceC1177820ge9
    public final void nN0(AmbientShowParams showParams) {
        boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        SearchBackgroundConfig searchBackgroundConfig = showParams.getSearchBackgroundConfig();
        if (searchBackgroundConfig != null) {
            if (searchBackgroundConfig.isECSearch()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig = searchBackgroundConfig.getSearchResultHeaderBackgroundConfig();
                if (searchResultHeaderBackgroundConfig != null) {
                    if (searchResultHeaderBackgroundConfig.getBackgroundAnimationConfigLight() == null) {
                        if (searchResultHeaderBackgroundConfig != null) {
                            if (searchResultHeaderBackgroundConfig.getBackgroundColorConfigLight() == null) {
                                if (searchResultHeaderBackgroundConfig != null) {
                                    if (searchResultHeaderBackgroundConfig.getBackgroundImageConfigLight() == null && (searchResultHeaderBackgroundConfig == null || searchResultHeaderBackgroundConfig.getBackgroundGradientConfigLight() == null)) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if (searchBackgroundConfig == null) {
                return;
            }
            SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig();
            if (searchHeaderBackgroundConfig == null || (numValueOf = Integer.valueOf(searchHeaderBackgroundConfig.getHeaderContentType())) == null) {
                return;
            }
            if (numValueOf.intValue() == 1) {
                if (C0Z8X.LIZ(this.b)) {
                    return;
                }
            } else if (numValueOf.intValue() != 2 || !C0Z8X.LIZ(this.b)) {
                return;
            }
            CorrectViewAmbientHelper correctViewAmbientHelper = this.a;
            if (correctViewAmbientHelper == null) {
                return;
            }
            correctViewAmbientHelper.LIZLLL();
        }
    }
}
