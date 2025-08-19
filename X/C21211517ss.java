package X;

import android.view.ViewConfiguration;
import com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView;

/* renamed from: X.17ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211517ss {
    public final int LIZ;
    public C1478970oTs LIZIZ = new C1478970oTs(0.0f, 0.0f);
    public C1478970oTs LIZJ = new C1478970oTs(0.0f, 0.0f);
    public final /* synthetic */ DraggableContainerView LIZLLL;

    public C21211517ss(DraggableContainerView draggableContainerView) {
        this.LIZLLL = draggableContainerView;
        this.LIZ = ViewConfiguration.get(draggableContainerView.getContext()).getScaledTouchSlop();
    }
}
