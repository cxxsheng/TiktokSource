package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindowManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1537405tJ extends MiddlewareRoomWidget {
    public LivePopupWindowManager a;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LivePopupWindowManager livePopupWindowManager = this.a;
        if (livePopupWindowManager != null) {
            livePopupWindowManager.LIZJ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LivePopupWindowManager livePopupWindowManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = LivePopupWindowManager.LIZLLL.getValue();
        if (getContext() != null && (livePopupWindowManager = this.a) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            livePopupWindowManager.LIZIZ(context);
        }
    }
}
