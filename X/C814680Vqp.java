package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;

/* renamed from: X.0Vqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814680Vqp {
    public static boolean LIZ(Aweme aweme) {
        MainArchCommon mainArchCommon;
        Double d;
        if (aweme != null && (mainArchCommon = aweme.mainArchCommon) != null && (d = mainArchCommon.interactLightInfo) != null && d.doubleValue() >= 80.0d) {
            return false;
        }
        return true;
    }
}
