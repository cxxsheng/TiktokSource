package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RNZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RNZ extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function1<Lifecycle, EditToolbarViewModel> k;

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
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        abstractC2274651Dts.add(this.i, new EditTitlebarScene(this.g) { // from class: X.0S8p
            @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
            public final void LLJLLL() {
                View view;
                super.LLJLLL();
                C05LI c05li = this.x;
                if (c05li != null && (view = c05li.LJI) != null && (view instanceof ImageView)) {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f083276);
                }
            }

            @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
            public final void LLJLLIL() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C0S91(32, EditToolbarIconProvider.LIZ(32, 2), R.string.__res_0x7f117b18, false, 24));
                arrayList.add(new C0S91(3, EditToolbarIconProvider.LIZ(3, 2), R.string.__res_0x7f11b8d3, false, 24));
                arrayList.add(new C0S91(4, R.drawable.__res_0x7f0830f7, R.string.__res_0x7f1185e8, false, 24));
                arrayList.add(new C0S91(5, EditToolbarIconProvider.LIZ(5, 2), R.string.__res_0x7f113083, false, 24));
                if (C0RE2.LIZ()) {
                    arrayList.add(new C0S91(23, R.drawable.__res_0x7f08327c, R.string.__res_0x7f1129c9, false, 24));
                }
                LLJJJIL().gl1(arrayList);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(diContainer, null);
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            }

            @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                LLJJJ().S().observe(this, new AObjectS286S0100000_16(this, 592));
            }
        }, "ECommerceToolbarScene");
        abstractC2274651Dts.add(this.j, new C693390R1q(this.g), "ECommerceBottomBarScene");
    }

    public C0RNZ(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh7;
        this.j = R.id.a2g;
        this.k = AFLambdaS371S0000000_16.get$arr$(518);
    }
}
