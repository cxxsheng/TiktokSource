package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0LqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559510LqE {
    public static final Aweme LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.getAwemeType() == 13) {
            return aweme.getForwardItem();
        }
        return aweme;
    }
}
