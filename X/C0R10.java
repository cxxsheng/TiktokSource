package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanBottomHintViewModel;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import defpackage.ScanUiHintStyleExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R10, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R10 extends UiComponent<ScanBottomHintViewModel> implements InterfaceC680210QfQ {
    public final AbstractC2274651Dts g;
    public final ObjectContainer h;
    public final Function1<Lifecycle, ScanBottomHintViewModel> i;
    public final Lazy j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ScanBottomHintViewModel> x0() {
        return this.i;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (ScanUiHintStyleExp.LIZIZ) {
            B0();
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.g.isAdded((Scene) this.j.getValue())) {
            this.g.hide((Scene) this.j.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.g.isAdded((Scene) this.j.getValue())) {
            this.g.add(R.id.vo7, (Scene) this.j.getValue(), "ScanBottomHintScene");
        }
        this.g.show((Scene) this.j.getValue());
    }

    public C0R10(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.g = parentScene;
        this.h = diContainer;
        this.i = new ALambdaS900S0100000_16(this, 560);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 602));
    }
}
