package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553800qQZ {
    public static final C1553800qQZ LIZ = new C1553800qQZ();

    public final void onAdEvent(AwemeRawAd awemeRawAd, String label, String str) {
        String string;
        Intrinsics.checkNotNullParameter(label, "label");
        if (awemeRawAd == null) {
            return;
        }
        HashMap map = new HashMap();
        if (str != null) {
            map.put("interaction", str);
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr == null) {
            creativeIdStr = "0";
        }
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId != null) {
            string = groupId.toString();
        } else {
            string = null;
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", label, creativeIdStr, logExtra, string, null);
        c19818112ZcLIZ.LIZLLL("search_card", "refer");
        c19818112ZcLIZ.LIZ(map);
        c19818112ZcLIZ.LJIIIZ();
    }
}
