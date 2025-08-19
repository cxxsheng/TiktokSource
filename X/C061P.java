package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C061P {
    public static final /* synthetic */ int LIZ = 0;

    public static C936670aNC LIZ(IRoom room, int i, ILivePlayerClient livePlayerClient, InterfaceC909130Zem messageManager, InterfaceC909120Zel listener) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(livePlayerClient, "livePlayerClient");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C936670aNC(room, i, livePlayerClient, messageManager, listener);
    }
}
