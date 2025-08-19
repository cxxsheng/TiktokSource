package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898010zNk extends LogicComponent<InterfaceC1897470zMs> implements InterfaceC680210QfQ, InterfaceC1897470zMs {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C1897980zNh c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.tym, this.c, "previewSceneTag");
    }

    @Override // X.InterfaceC1897470zMs
    public final void mn(float f) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View view = this.c.k;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.translationY(f);
        }
    }

    public C1898010zNk(C1897930zNc parentScene, ObjectContainer diContainer) {
        C1897980zNh c1897980zNh = new C1897980zNh(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = c1897980zNh;
    }
}
