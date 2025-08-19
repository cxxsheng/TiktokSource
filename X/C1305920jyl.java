package X;

import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;

/* renamed from: X.0jyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305920jyl {
    public static final int LIZ(TeenAlbumInfo teenAlbumInfo) {
        TeenAlbumStatus status;
        Integer currentEpisode;
        if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
            return currentEpisode.intValue();
        }
        return -1;
    }
}
