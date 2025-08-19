package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U1K, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U1K extends LogicComponent<C0U1N> implements C0U1N, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    public C0U1K(TemplateScene templateScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(templateScene, "templateScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}
