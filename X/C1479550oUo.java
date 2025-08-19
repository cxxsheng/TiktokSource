package X;

import android.view.ViewConfiguration;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.DraggableContainerView;

/* renamed from: X.0oUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479550oUo {
    public final int LIZ;
    public C1479400oUZ LIZIZ = new C1479400oUZ(0.0f, 0.0f);
    public C1479400oUZ LIZJ = new C1479400oUZ(0.0f, 0.0f);
    public final /* synthetic */ DraggableContainerView LIZLLL;

    public C1479550oUo(DraggableContainerView draggableContainerView) {
        this.LIZLLL = draggableContainerView;
        this.LIZ = ViewConfiguration.get(draggableContainerView.getContext()).getScaledTouchSlop();
    }
}
