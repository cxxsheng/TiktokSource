package X;

import X.InterfaceC383470Ety;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.Visibility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHX, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EHX<API_COMPONENT extends InterfaceC383470Ety, SCENE extends UIScene<STATE, ACTION>, STATE, ACTION> extends UIStateComponent<API_COMPONENT, STATE, ACTION> {
    public Visibility a;

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Visibility visibility = this.a;
        if (visibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultVisibility");
            visibility = null;
        }
        if (visibility != Visibility.SHOW) {
        } else {
            throw null;
        }
    }
}
