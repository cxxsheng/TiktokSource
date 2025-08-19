package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355200lGF {
    public static final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("C2_CARD_CLICK_GUIDE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void LIZIZ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_CARD_CLICK_GUIDE", Boolean.valueOf(z));
    }
}
