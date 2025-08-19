package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R2P, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2P extends LogicComponent<C0R2O> implements C0R2O, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final Lazy e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R2P.class, "cameraCoreComponent", "getCameraCoreComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, (Scene) this.e.getValue(), "ThemeVideoComponent");
    }

    public C0R2P(ObjectContainer diContainer, C0R2L parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id._0fy_res_0x7f0aac53;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 464));
    }
}
