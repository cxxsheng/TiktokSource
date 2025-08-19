package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R41, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R41 extends UiComponent<EditFilterIndicatorViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final FilterBean j;
    public final InterfaceC1368210lbE k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2060m;
    public final Function1<Lifecycle, EditFilterIndicatorViewModel> n;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditFilterIndicatorViewModel> x0() {
        return this.n;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded((Scene) this.f2060m.getValue())) {
            this.h.hide((Scene) this.f2060m.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.f2060m.getValue())) {
            this.h.add(this.i, (Scene) this.f2060m.getValue(), "EditFilterIndicatorScene");
        }
    }

    public C0R41(ObjectContainer diContainer, AbstractC2274651Dts parentScene, FilterBean filterBean, InterfaceC1368210lbE filterRepository) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hf2;
        this.j = filterBean;
        this.k = filterRepository;
        this.l = true;
        this.f2060m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1139));
        this.n = AFLambdaS371S0000000_16.get$arr$(508);
    }
}
