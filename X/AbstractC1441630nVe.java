package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;

/* renamed from: X.0nVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1441630nVe extends AbsPreviewWidget {
    public final View p;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public AbstractC1441630nVe(View view) {
        this.p = view;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void Ig(int i) {
        if (i != 0) {
            View view = this.p;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
                return;
            }
            return;
        }
        View view2 = this.p;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view2);
    }
}
