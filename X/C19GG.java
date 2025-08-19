package X;

import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live_ad.room.LiveAdControllerProvider;
import com.ss.android.ugc.aweme.live_ad.room.controller.LiveAdRoomController;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19GG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GG {
    public static Integer LIZ;
    public static String LIZIZ = "";
    public static String LIZJ = "";

    @JvmStatic
    public static final C19GO LIZIZ(String str) {
        LiveAdRoomController liveAdRoomControllerLIZ = LIZ(str);
        if (liveAdRoomControllerLIZ != null) {
            return liveAdRoomControllerLIZ.f11076t;
        }
        return null;
    }

    @JvmStatic
    public static final LiveAdRoomController LIZ(String str) {
        String str2;
        LiveAdRoomController liveAdRoomController;
        if (str != null && str.length() != 0) {
            str2 = str;
        } else {
            str2 = LIZJ;
        }
        LiveAdControllerProvider liveAdControllerProvider = LiveAdControllerProvider.INSTANCE;
        if (str2 == null) {
            str2 = "";
        }
        ILiveRoomController iLiveRoomControllerCatchController = liveAdControllerProvider.catchController(str2);
        if ((iLiveRoomControllerCatchController instanceof LiveAdRoomController) && (liveAdRoomController = (LiveAdRoomController) iLiveRoomControllerCatchController) != null) {
            return liveAdRoomController;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ERROR! illegal invoke, uniqueKey = ");
        sb.append(str);
        sb.append(", currentRoomId = ");
        sb.append(LIZIZ);
        C936340aMf.LIZ("Controllers", StringBuilderCache.release(sb));
        return null;
    }
}
