package X;

import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344081GiZ implements InterfaceC2344301Giv {
    public final Object LIZ;

    public C2344081GiZ(Object handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
    }

    @Override // X.InterfaceC2344301Giv
    public final void LIZ(C06KZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = this.LIZ;
        if (obj instanceof InterfaceC19703311wC) {
            ((InterfaceC19703311wC) obj).LIZ(1003, listener);
        }
    }

    @Override // X.InterfaceC2344301Giv
    public final void LIZIZ(C06KZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = this.LIZ;
        if (obj instanceof InterfaceC19703311wC) {
            ((InterfaceC19703311wC) obj).LIZIZ(listener);
        }
    }

    @Override // X.InterfaceC2344301Giv
    public final void removeListener(IECExternalMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomMessageHandler) {
            ((IECLiveRoomMessageHandler) obj).removeListener(listener);
        }
    }

    @Override // X.InterfaceC2344301Giv
    public final void addListener(int i, IECExternalMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomMessageHandler) {
            ((IECLiveRoomMessageHandler) obj).addListener(i, listener);
        }
    }
}
