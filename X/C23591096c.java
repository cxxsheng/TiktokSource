package X;

import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23591096c {
    public static final boolean LIZ(CleanModeCommand cleanModeCommand) {
        String str;
        if (cleanModeCommand != null) {
            str = cleanModeCommand.LIZIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "feed_player_mode");
    }
}
