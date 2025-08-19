package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680260tiX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        VideoItemParams videoItemParamsLJII = params.LJII();
        if (videoItemParamsLJII != null && videoItemParamsLJII.LJFF() != null) {
            return true;
        }
        return false;
    }
}
