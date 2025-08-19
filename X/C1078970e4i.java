package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;

/* renamed from: X.0e4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078970e4i {
    public static boolean LIZ(Aweme aweme) {
        VideoControl videoControl;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.showProgressBar == 1) {
            return true;
        }
        return false;
    }
}
