package X;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.images.bottombar.ImagePreviewBottomBarScene;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1S, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1S extends LogicComponent<C0SBT> implements C0SBT, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SBT
    public final Observable<Unit> KD0() {
        Observable observableHide = s0().f.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.C0SBT
    public final Observable<Unit> P11() {
        Observable observableHide = s0().g.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final ImagePreviewBottomBarScene s0() {
        return (ImagePreviewBottomBarScene) this.d.getValue();
    }

    @Override // X.C0SBT
    public final void show() throws Resources.NotFoundException {
        if (!this.b.isAdded(s0())) {
            this.b.add(this.c, s0(), "ImagePreviewBottomBar");
        }
        if (!this.b.isShowing(s0())) {
            this.b.show(s0());
        }
    }

    @Override // X.C0SBT
    public final void uj(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ImagePreviewBottomBarScene imagePreviewBottomBarSceneS0 = s0();
        imagePreviewBottomBarSceneS0.getClass();
        TextView textView = (TextView) imagePreviewBottomBarSceneS0.c.getValue();
        if (textView != null) {
            textView.setText(text);
        }
        View view = (View) imagePreviewBottomBarSceneS0.b.getValue();
        if (view != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(text);
            sb.append(imagePreviewBottomBarSceneS0.getResources().getString(R.string.__res_0x7f1166ce));
            view.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public C0R1S(ObjectContainer diContainer, ImagesPublishPreviewRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.ojy;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 741));
    }
}
