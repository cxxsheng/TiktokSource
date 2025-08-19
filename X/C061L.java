package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.api.ILinkControlWidget;
import com.bytedance.android.livesdk.closeroom.CloseRoomInterceptList;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.061L, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C061L extends C0C8F implements ILinkControlWidget, InterfaceC1562005xH {
    public abstract void Ig();

    public abstract void LJLJJI(IRoom iRoom);

    public abstract void LLL(IRoom iRoom);

    @Override // X.InterfaceC1562005xH
    public abstract void aW();

    @Override // X.InterfaceC1562005xH
    public abstract void j(String str, C0C61 c0c61);

    @Override // X.InterfaceC1562005xH
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
    }

    @Override // X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1562005xH
    public abstract void yo();

    @Override // X.InterfaceC1525205rL
    public CloseRoomInterceptList config() {
        return CloseRoomInterceptList.DEFAULT;
    }
}
