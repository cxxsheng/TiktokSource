package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.05tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1537305tI extends MiddlewareRoomWidget {
    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        IAnchorBacktrackService iAnchorBacktrackService = (IAnchorBacktrackService) this.dataCenter.get("data_backtrack_service", (String) null);
        if (iAnchorBacktrackService != null) {
            iAnchorBacktrackService.release();
            this.dataCenter.lambda$put$1("data_backtrack_service", null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        if (this.dataCenter.get("data_backtrack_service", (String) null) == null) {
            DataCenter dataCenter = this.dataCenter;
            dataCenter.lambda$put$1("data_backtrack_service", new C1HO6(dataCenter, C02R8.LIZ(getContext())));
        }
    }
}
