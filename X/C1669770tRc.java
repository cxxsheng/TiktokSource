package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0tRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669770tRc {
    @JvmStatic
    public static LongPressDialogAnchorConfig LIZ(boolean z) {
        if (C1669780tRd.q <= 0 || SystemClock.uptimeMillis() - C1669780tRd.q >= 500) {
            return null;
        }
        LongPressDialogAnchorConfig longPressDialogAnchorConfig = C1669780tRd.r;
        if (z) {
            C1669780tRd.q = 0L;
            C1669780tRd.r = null;
            ThreadUtils.LIZ(C1669780tRd.s);
        }
        return longPressDialogAnchorConfig;
    }
}
