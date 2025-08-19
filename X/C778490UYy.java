package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomUpdateAction;
import com.ss.android.ugc.aweme.live.shortvideo.ILiveShortVideoComponent$IOnlinePlayerState$MicState;

/* renamed from: X.0UYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778490UYy {
    public int LIZ = FeedShareRoomUpdateAction.NOT_USED.getValue();
    public final int LIZIZ = -1;

    public final int hashCode() {
        return 0 + this.LIZIZ;
    }

    public C778490UYy() {
        ILiveShortVideoComponent$IOnlinePlayerState$MicState iLiveShortVideoComponent$IOnlinePlayerState$MicState = ILiveShortVideoComponent$IOnlinePlayerState$MicState.SPEAKING;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C778490UYy) || this.LIZIZ != ((C778490UYy) obj).LIZIZ || !TextUtils.equals(null, null)) {
            return false;
        }
        return true;
    }
}
