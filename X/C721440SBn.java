package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarScene;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721440SBn extends UiComponent<ImagesProgressBarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, ImagesProgressBarViewModel> f2155m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ImagesProgressBarViewModel> x0() {
        return this.f2155m;
    }

    public final ImagesProgressBarScene D0() {
        return (ImagesProgressBarScene) this.l.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded(D0())) {
            this.h.hide(D0());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, D0(), "ImagesProgressBarScene");
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded(D0())) {
            this.h.add(this.i, D0(), "ImagesProgressBarScene");
        }
        this.h.show(D0());
    }

    public /* synthetic */ C721440SBn(ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts) {
        this(R.id.ojy, objectContainer, abstractC2274651Dts, false, false);
    }

    public C721440SBn(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = z;
        this.k = z2;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 164));
        this.f2155m = new ALambdaS901S0100000_17(this, 108);
    }
}
