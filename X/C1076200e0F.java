package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076200e0F {
    public static boolean LIZ(LongPressPanelParams params) {
        FeedParam feedParamP;
        HashMap<String, String> extra;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = params.LIZLLL();
        if (interfaceC1659530tB6LIZLLL != null && (feedParamP = interfaceC1659530tB6LIZLLL.getFeedParamP()) != null && (extra = feedParamP.getExtra()) != null && extra.get("ec_order_feedback_url") != null) {
            return true;
        }
        return false;
    }
}
