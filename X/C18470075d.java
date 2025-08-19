package X;

import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.075d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18470075d {
    public static final int LIZ(VSCameraInfo vSCameraInfo) {
        Intrinsics.checkNotNullParameter(vSCameraInfo, "<this>");
        InterfaceC18471075e interfaceC18471075e = (InterfaceC18471075e) VSScopeUtil.INSTANCE.provideService(InterfaceC18471075e.class);
        if (interfaceC18471075e != null) {
            return interfaceC18471075e.LIZIZ(vSCameraInfo);
        }
        return 0;
    }

    public static final int LIZIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        InterfaceC18471075e interfaceC18471075e = (InterfaceC18471075e) VSScopeUtil.INSTANCE.provideService(InterfaceC18471075e.class);
        if (interfaceC18471075e != null) {
            return interfaceC18471075e.LIZ(iRoom);
        }
        return 0;
    }
}
