package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423300Gc1 extends LogicComponent<InterfaceC423310Gc2> implements InterfaceC423310Gc2, InterfaceC680210QfQ, C0GR4 {
    public final Scene a;
    public final ObjectContainer b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ComponentCallbacks2 activity = this.a.getActivity();
        if (activity != null && (activity instanceof C0GX3)) {
            ((C0GX3) activity).LLIIZ(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ComponentCallbacks2 activity = this.a.getActivity();
        if (activity != null && (activity instanceof C0GX3)) {
            ((C0GX3) activity).X(this);
        }
    }

    public C423300Gc1(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Activity activity;
        if ((i == 10008 || i == 10006) && i2 == -1 && (activity = this.a.getActivity()) != null) {
            activity.setResult(i2, intent);
            activity.finish();
            return true;
        }
        return false;
    }
}
