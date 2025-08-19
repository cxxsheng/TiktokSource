package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0mSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401300mSb {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        long createTime;
        if (aweme != null) {
            createTime = aweme.getCreateTime();
        } else {
            createTime = 0;
        }
        if (aweme == null || createTime <= 0) {
            return false;
        }
        if (System.currentTimeMillis() - (createTime * 1000) >= 2592000000L) {
            return false;
        }
        return true;
    }
}
