package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.07US, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07US {
    public static final C07VR LIZ(RoomContext roomContext) {
        ViewModel viewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        if (roomContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContext.Y5.LIZ(roomContext, MiddlewareRoomContext.z8[173])) != null) {
            viewModel = (ViewModel) interfaceC1702506eq.getValue();
        } else {
            viewModel = null;
        }
        if (!(viewModel instanceof C07VR)) {
            return null;
        }
        return (C07VR) viewModel;
    }
}
