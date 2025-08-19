package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.TitleBarComponentConfigure;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715690RvY extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function1<TitleBarComponentConfigure, Unit> k;
    public final TitleBarComponentConfigure l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, EditToolbarViewModel> f2098m;

    public C715690RvY() {
        throw null;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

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
        return this.f2098m;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        abstractC2274651Dts.add(this.i, new EditTitlebarScene(this.g, this.l), "EditTitleBarScene");
        abstractC2274651Dts.add(this.j, new EditBottomBarScene(this.g), "EditBottomBarScene");
    }

    public C715690RvY(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh7;
        this.j = R.id.a2g;
        this.k = null;
        this.l = new TitleBarComponentConfigure();
        this.f2098m = AFLambdaS373S0000000_17.get$arr$(311);
    }
}
