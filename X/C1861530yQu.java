package X;

import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;

/* renamed from: X.0yQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861530yQu {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        IMKevaConfig.Companion.getClass();
        long j = C1750190vXK.LIZ().getUidKeva().getLong("key_close_recommend_user_time", 0L);
        if (j > 0 && System.currentTimeMillis() - j < 259200000) {
            return false;
        }
        return true;
    }
}
