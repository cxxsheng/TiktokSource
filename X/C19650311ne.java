package X;

import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650311ne {
    public static final boolean LIZIZ(ILiveRoomControllerProvider.ProviderSource providerSource) {
        Intrinsics.checkNotNullParameter(providerSource, "<this>");
        if (providerSource == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            return true;
        }
        return false;
    }

    public static final GamePromoteRoomController LIZ(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(roomId, uniqueKey, source);
        if (iLiveRoomControllerLJI instanceof GamePromoteRoomController) {
            return (GamePromoteRoomController) iLiveRoomControllerLJI;
        }
        return null;
    }
}
