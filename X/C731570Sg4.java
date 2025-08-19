package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.gamora.editor.ratio.EditRatioScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731570Sg4 extends LogicComponent<C0TSM> implements C0TSM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C731570Sg4 d;
    public final C680160QfL e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C731570Sg4.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0TSM
    public final int getMaskHeight() {
        RoundedCornerMaskView roundedCornerMaskView = ((EditRatioScene) this.f.getValue()).g;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        return (int) roundedCornerMaskView.getMaskHeight();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.b.add(this.c, (Scene) this.f.getValue(), "EditRatioScene");
    }

    @Override // X.C0TSM
    public final int w3() {
        RoundedCornerMaskView roundedCornerMaskView = ((EditRatioScene) this.f.getValue()).g;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        return (int) roundedCornerMaskView.getMaskTopHeight();
    }

    public C731570Sg4(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.hg__res_0x7f0a3467;
        this.d = this;
        this.e = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1006));
    }
}
