package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2229808hh {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, Aweme aweme2, String str) {
        String aid;
        if (str == null || str.length() == 0) {
            return false;
        }
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            return true;
        }
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(str, aid2)) {
            return true;
        }
        return false;
    }
}
