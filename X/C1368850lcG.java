package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterScene;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368850lcG extends UiComponent<EditFilterViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final InterfaceC1368210lbE j;
    public final C0GDR k;
    public final InterfaceC1368840lcF l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<C1367620laH, Unit> f3278m;
    public EditFilterScene n;
    public final Function1<Lifecycle, EditFilterViewModel> o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditFilterViewModel> x0() {
        return this.o;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.n = new EditFilterScene(this.g, this.j, this.k, this.f3278m);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        EditFilterScene editFilterScene = this.n;
        EditFilterScene editFilterScene2 = null;
        if (editFilterScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            editFilterScene = null;
        }
        if (!abstractC2274651Dts.isAdded(editFilterScene)) {
            AbstractC2274651Dts abstractC2274651Dts2 = this.h;
            int i = this.i;
            EditFilterScene editFilterScene3 = this.n;
            if (editFilterScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            } else {
                editFilterScene2 = editFilterScene3;
            }
            abstractC2274651Dts2.add(i, editFilterScene2, "EditFilterScene");
        }
    }

    public C1368850lcG(ObjectContainer diContainer, AbstractC2274651Dts parentScene, InterfaceC1368210lbE filterRepository, C0GU1 effectPlatform, InterfaceC1368840lcF editFilterCallback, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(editFilterCallback, "editFilterCallback");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = filterRepository;
        this.k = effectPlatform;
        this.l = editFilterCallback;
        this.f3278m = function1;
        this.o = new ALambdaS913S0100000_29(this, 1147);
    }
}
