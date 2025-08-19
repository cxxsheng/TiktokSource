package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675690QVo extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public FrameLayout b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C675690QVo(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        this.b = frameLayout;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }
}
