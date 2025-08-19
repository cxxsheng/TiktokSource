package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0bsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994800bsx {
    public static boolean LIZ(NearbySettingResponse nearbySettingResponse) {
        String str;
        if (nearbySettingResponse == null || (str = nearbySettingResponse.diamondDsl) == null) {
            str = "";
        }
        Iterator it = Regex.findAll$default(new Regex("\\\\*\"expose_raw_data\\\\*\"\\s*:\\s*\\\\*\"([^\"]+)\\\\*\""), str, 0, 2, null).iterator();
        while (it.hasNext()) {
            if (((MatchResult) it.next()).getGroupValues().get(1).length() > 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(List list, List list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty() && list.containsAll(list2)) {
            return true;
        }
        return false;
    }
}
