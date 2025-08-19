package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0coA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030270coA {
    static {
        new C1030270coA();
    }

    @JvmStatic
    public static final Long LIZ(Integer num) {
        if (num != null && num.intValue() == 0) {
            return Long.valueOf(Math.max(0L, C1030280coB.LIZ.LIZJ));
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ(Aweme aweme, Integer num) {
        if (num != null && num.intValue() == 0) {
            return C16EO.LJIL(num.intValue(), aweme);
        }
        return null;
    }
}
