package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981140bWv implements InterfaceC973680bKt, InterfaceC980940bWb {
    public final InterfaceC973680bKt a;
    public final InterfaceC980940bWb b;

    @Override // X.InterfaceC981150bWw
    public final InterfaceC981650bXk LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC981150bWw
    public final NearbyCommonDialogContainer LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC980190bVO
    public final <T extends ViewModel> T LIZJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.LIZJ(clazz);
    }

    @Override // X.InterfaceC980190bVO
    public final void LIZLLL(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.LIZLLL(event);
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC987450bh6 LJ() {
        return this.a.LJ();
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC980030bV8 LJFF() {
        return this.a.LJFF();
    }

    @Override // X.InterfaceC981150bWw
    public final Integer LJI() {
        return this.a.LJI();
    }

    @Override // X.InterfaceC980190bVO
    public final NearbyContainerViewModel LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC980190bVO
    public final InterfaceC975600bNz LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC980940bWb
    public final <T extends IAbility> void Ok(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.b.Ok(clazz, ability);
    }

    @Override // X.InterfaceC980940bWb
    public final InterfaceC980900bWX Qy() {
        return this.b.Qy();
    }

    @Override // X.InterfaceC980190bVO
    public final C1B2O getFragment() {
        return this.a.getFragment();
    }

    @Override // X.InterfaceC980190bVO
    public final C990460blx getLifecycleOwner() {
        return this.a.getLifecycleOwner();
    }

    @Override // X.InterfaceC981150bWw
    public final int getPaddingBottom() {
        return this.a.getPaddingBottom();
    }

    @Override // X.InterfaceC981150bWw
    public final int getPaddingTop() {
        return this.a.getPaddingTop();
    }

    @Override // X.InterfaceC980190bVO
    public final NearbyPageType getPageType() {
        return this.a.getPageType();
    }

    @Override // X.InterfaceC980940bWb
    public final C989600bkZ iA() {
        return this.b.iA();
    }

    @Override // X.InterfaceC980940bWb
    public final C1007020cCf mO() {
        return this.b.mO();
    }

    @Override // X.InterfaceC980940bWb
    public final <T extends IAbility> T nM(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.b.nM(clazz);
    }

    @Override // X.InterfaceC980940bWb
    public final InterfaceC988490bim rt() {
        return this.b.rt();
    }

    @Override // X.InterfaceC980940bWb
    public final InterfaceC978810bTA uj() {
        return this.b.uj();
    }

    public C981140bWv(C988310biU pageContext, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.a = pageContext;
        this.b = pageAbility;
    }
}
