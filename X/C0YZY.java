package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZY {
    public static final C0YZY LIZ = new C0YZY();
    public static Aweme LIZIZ;

    public final synchronized void LIZ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = aweme.getAid();
        if (aid2 != null && aid2.length() > 0 && aweme.getVideo() != null) {
            String aid3 = aweme.getAid();
            Aweme aweme2 = LIZIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid3, aid)) {
                LIZIZ = aweme;
            }
        }
    }
}
