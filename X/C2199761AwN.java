package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetPlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199761AwN {
    public static final PlayerInfo LIZ(NetPlayerInfo netPlayerInfo) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(netPlayerInfo, "<this>");
        PlayerInfo playerInfo = new PlayerInfo();
        String mediaId = netPlayerInfo.getMediaId();
        String str = "";
        if (mediaId == null) {
            mediaId = "";
        }
        playerInfo.setMediaId(mediaId);
        String urlPlayerInfo = netPlayerInfo.getUrlPlayerInfo();
        if (urlPlayerInfo != null) {
            str = urlPlayerInfo;
        }
        playerInfo.setUrlPlayerInfo(str);
        playerInfo.setVideoModelString(netPlayerInfo.getVideoModelString());
        playerInfo.setVideoModelType(netPlayerInfo.getVideoModelType());
        if (playerInfo.getVideoModel() != null) {
            jLIZIZ = netPlayerInfo.getExpireAt();
        } else {
            jLIZIZ = C102S.LIZIZ() + 300;
        }
        playerInfo.setExpireAt(jLIZIZ);
        return playerInfo;
    }
}
