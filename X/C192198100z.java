package X;

import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192198100z {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static CloudGamePlayType LIZ(String startType) {
        Intrinsics.checkNotNullParameter(startType, "startType");
        switch (startType.hashCode()) {
            case -2092180673:
                if (startType.equals("live_interaction")) {
                    return CloudGamePlayType.INTERACTION_PLAY;
                }
                break;
            case -1667737839:
                if (startType.equals("teamplay")) {
                    return CloudGamePlayType.TEAM_PLAY;
                }
                break;
            case -1387733864:
                if (startType.equals("same_style")) {
                    return CloudGamePlayType.MAP_PLAY;
                }
                break;
            case 1662316285:
                if (startType.equals("now_play")) {
                    return CloudGamePlayType.DEFAULT;
                }
                break;
        }
        return CloudGamePlayType.DEFAULT;
    }
}
