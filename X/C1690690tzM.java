package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.controller.PlayerManagerProvider;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.IPlayerManagerProvider;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690690tzM {
    public static IPlayerManager LIZJ() {
        try {
            NimbleWorker.checkPointStartLock(4);
            IPlayerManagerProvider iPlayerManagerProviderLIZIZ = C1690670tzK.LIZIZ;
            if (iPlayerManagerProviderLIZIZ == null) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayerManagerProvider.class, false);
                if (serviceFromMap != null) {
                    iPlayerManagerProviderLIZIZ = (IPlayerManagerProvider) serviceFromMap;
                } else {
                    iPlayerManagerProviderLIZIZ = PlayerManagerProvider.LIZIZ();
                }
                C1690670tzK.LIZIZ = iPlayerManagerProviderLIZIZ;
            }
            return iPlayerManagerProviderLIZIZ.LIZ();
        } finally {
            NimbleWorker.checkPointEndLock(4);
        }
    }

    @JvmStatic
    public static C1690670tzK LIZIZ(ISimPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return new C1690670tzK(new C20073713Zk(player));
    }

    @JvmStatic
    public static C20073713Zk LIZ(boolean z, boolean z2) {
        return new C20073713Zk(z, z2, "default");
    }
}
