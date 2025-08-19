package X;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.container.AnnieXContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537630q0U extends AnnieXContainer implements InterfaceC1537660q0X {
    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1537630q0U(C1537670q0Y builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public final void LJIIZILJ(C1537650q0W viewComponent) {
        Intrinsics.checkNotNullParameter(viewComponent, "viewComponent");
        setUiComponent(viewComponent);
    }

    public final void LJIILLIIL(ViewGroup viewGroup) {
        setRootView(viewGroup);
        if (viewGroup == null) {
            viewGroup = new FrameLayout(getContext());
        }
        setParentViewGroup(viewGroup);
        initUi();
    }
}
