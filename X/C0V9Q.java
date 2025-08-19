package X;

import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9Q, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9Q {
    public static ForceLoginStyle LIZ(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        ForceLoginStyle forceLoginStyle = ForceLoginStyle.map.get(style);
        if (forceLoginStyle == null) {
            return ForceLoginStyle.NO_FORCE_GUIDE;
        }
        return forceLoginStyle;
    }
}
