package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;

/* renamed from: X.05tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1539305tc extends LiveWidget {
    public final long a;
    public final long b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws NumberFormatException {
        super.onCreate();
        if (this.b > 0 && isViewValid()) {
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.b);
            boolean z = C06UP.LIZ;
            C06UP.LIZLLL(this.a, strValueOf);
        }
    }

    public C1539305tc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
