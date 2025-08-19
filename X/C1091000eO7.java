package X;

import com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType;

/* renamed from: X.0eO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091000eO7 {
    public static VideoSearchBarType LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return VideoSearchBarType.FEED_BOTTOM_BAR;
            }
            if (num.intValue() == 2) {
                return VideoSearchBarType.LONG_PRESS_ENTRY;
            }
        }
        return VideoSearchBarType.ALL;
    }
}
