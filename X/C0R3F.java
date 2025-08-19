package X;

import Y.AObjectS154S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3F, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3F extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function1<Lifecycle, EditToolbarViewModel> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2058m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditToolbarViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isShowing((Scene) this.f2058m.getValue())) {
            this.h.hide((Scene) this.f2058m.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        if (!this.h.isShowing((Scene) this.f2058m.getValue())) {
            this.h.show((Scene) this.f2058m.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, (Scene) this.f2058m.getValue(), "PoiEditTitleBarScene");
        this.h.add(this.j, new C0R0U(this.g), "PoiEditBottomBarScene");
        ((InterfaceC716520Rwt) this.l.getValue()).qO().observe(this, new AObjectS154S0100000_16(this, 6));
    }

    public C0R3F(ObjectContainer diContainer, PoiImageEditingRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh7;
        this.j = R.id.a2g;
        this.k = AFLambdaS371S0000000_16.get$arr$(137);
        this.l = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.f2058m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 397));
    }
}
