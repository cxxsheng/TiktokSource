package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988310biU implements InterfaceC973680bKt {
    public final C1B2O a;
    public final NearbyPageType b;
    public final C990460blx c;
    public final C988480bil d;

    @Override // X.InterfaceC980190bVO
    public final C1B2O getFragment() {
        return this.a;
    }

    @Override // X.InterfaceC980190bVO
    public final C990460blx getLifecycleOwner() {
        return this.c;
    }

    @Override // X.InterfaceC980190bVO
    public final NearbyPageType getPageType() {
        return this.b;
    }

    @Override // X.InterfaceC981150bWw
    public final InterfaceC981650bXk LIZ() {
        return this.d.LIZ;
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC987450bh6 LJ() {
        InterfaceC987450bh6 interfaceC987450bh6 = this.d.LIZLLL;
        LJIIIZ(interfaceC987450bh6);
        return interfaceC987450bh6;
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC980030bV8 LJFF() {
        InterfaceC980030bV8 interfaceC980030bV8 = this.d.LIZJ;
        LJIIIZ(interfaceC980030bV8);
        return interfaceC980030bV8;
    }

    @Override // X.InterfaceC980190bVO
    public final NearbyContainerViewModel LJII() {
        NearbyContainerViewModel nearbyContainerViewModel = this.d.LJFF;
        LJIIIZ(nearbyContainerViewModel);
        return nearbyContainerViewModel;
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC975600bNz LJIIIIZZ() {
        InterfaceC975600bNz interfaceC975600bNz = this.d.LIZIZ;
        LJIIIZ(interfaceC975600bNz);
        return interfaceC975600bNz;
    }

    @Override // X.InterfaceC981150bWw
    public final NearbyCommonDialogContainer LIZIZ() {
        InterfaceC981130bWu interfaceC981130bWuInvoke;
        Function0<? extends InterfaceC981130bWu> function0 = this.d.LJI;
        if (function0 != null && (interfaceC981130bWuInvoke = function0.invoke()) != null) {
            return interfaceC981130bWuInvoke.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC981150bWw
    public final Integer LJI() {
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.c);
        if (interfaceC987320bgtLIZ != null) {
            return interfaceC987320bgtLIZ.id1();
        }
        return null;
    }

    @Override // X.InterfaceC981150bWw
    public final int getPaddingBottom() {
        Integer numValueOf;
        InterfaceC989330bk8 interfaceC989330bk8 = this.d.LJ;
        if (interfaceC989330bk8 != null) {
            numValueOf = Integer.valueOf(interfaceC989330bk8.LIZ(this.a.getActivity()));
        } else {
            numValueOf = null;
        }
        return C547560LSt.LIZIZ(0, numValueOf);
    }

    @Override // X.InterfaceC981150bWw
    public final int getPaddingTop() {
        Integer numValueOf;
        if (this.a.getActivity() == null) {
            return 0;
        }
        InterfaceC989330bk8 interfaceC989330bk8 = this.d.LJ;
        if (interfaceC989330bk8 != null) {
            numValueOf = Integer.valueOf(interfaceC989330bk8.LIZIZ(this.a.requireActivity()));
        } else {
            numValueOf = null;
        }
        return C547560LSt.LIZIZ(0, numValueOf);
    }

    @Override // X.InterfaceC980190bVO
    public final <T extends ViewModel> T LIZJ(Class<T> cls) {
        return (T) C0BML.LIZ(this, cls);
    }

    @Override // X.InterfaceC980190bVO
    public final void LIZLLL(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C979490bUG.LIZ(event, getPageType());
    }

    public static void LJIIIZ(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyContext: ");
        sb.append(obj);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    public C988310biU(C1B2O fragment, NearbyPageType pageType, C990460blx lifecycleOwner, C988480bil builder) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = fragment;
        this.b = pageType;
        this.c = lifecycleOwner;
        this.d = builder;
    }
}
