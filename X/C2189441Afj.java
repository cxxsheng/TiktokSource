package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Afj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189441Afj {
    public static final boolean LIZ(SongListInfo songListInfo) {
        Intrinsics.checkNotNullParameter(songListInfo, "<this>");
        if (songListInfo.getCategory() == 6 && songListInfo.getDailyPlaylistInfo() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(SongListInfo songListInfo) {
        String secUid;
        Intrinsics.checkNotNullParameter(songListInfo, "<this>");
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
        if (ownerInfo != null) {
            secUid = ownerInfo.getSecUid();
        } else {
            secUid = null;
        }
        return Intrinsics.areEqual(curSecUserId, secUid);
    }
}
