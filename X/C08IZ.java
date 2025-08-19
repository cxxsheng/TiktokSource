package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08IZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08IZ {
    static {
        new C08IZ();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null || !aweme.hasViewed()) {
            MeteorVideoPlayStrategyHelper.LIZ.getClass();
            if (MeteorVideoPlayStrategyHelper.LIZIZ(5, aweme)) {
                return false;
            }
        }
        return true;
    }
}
