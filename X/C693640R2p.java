package X;

import Y.AObjectS154S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.poi.content.scene.PoiToolBarScene;
import com.ss.android.ugc.aweme.poi.content.viewmodel.PoiToolBarViewModel;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693640R2p extends UiComponent<PoiToolBarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final PoiToolBarScene k;
    public final Function1<Lifecycle, PoiToolBarViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, PoiToolBarViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isShowing(this.k)) {
            this.h.hide(this.k);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        if (!this.h.isShowing(this.k)) {
            this.h.show(this.k);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, this.k, "PoiToolBarScene");
        ((InterfaceC716520Rwt) this.j.getValue()).qO().observe(this, new AObjectS154S0100000_16(this, 7));
    }

    public C693640R2p(ObjectContainer diContainer, PoiImageEditingRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh6;
        this.j = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.k = new PoiToolBarScene(diContainer);
        this.l = new ALambdaS900S0100000_16(this, 339);
    }
}
