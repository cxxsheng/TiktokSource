package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchConfig;
import com.ss.android.ugc.aweme.search.vision.settings.V2700FullConfig;
import java.util.ArrayList;
import kotlin.text.StringsKt__StringsKt;

@ABKey("ecom_photo_search_after_optimize")
/* renamed from: X.0hBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198550hBa {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        V2700FullConfig v2700UiOptConfig = C1198530hBY.LIZ.getV2700UiOptConfig();
        if (v2700UiOptConfig != null && v2700UiOptConfig.getEnable() == 1) {
            return true;
        }
        return LIZJ();
    }

    public static boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_photo_search_after_optimize", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, String str2) {
        V2700FullConfig v2700UiOptConfig;
        ArrayList<String> forbiddenChannelList;
        V2700FullConfig v2700UiOptConfig2;
        ArrayList<String> passedEntranceList;
        PhotoSearchConfig photoSearchConfig = C1198530hBY.LIZ;
        V2700FullConfig v2700UiOptConfig3 = photoSearchConfig.getV2700UiOptConfig();
        if (v2700UiOptConfig3 != null && v2700UiOptConfig3.getEnable() == 1) {
            if ((str2 != null && !StringsKt__StringsKt.isBlank(str2) && (v2700UiOptConfig2 = photoSearchConfig.getV2700UiOptConfig()) != null && (passedEntranceList = v2700UiOptConfig2.getPassedEntranceList()) != null && passedEntranceList.contains(str2)) || str == null || StringsKt__StringsKt.isBlank(str) || (v2700UiOptConfig = photoSearchConfig.getV2700UiOptConfig()) == null || (forbiddenChannelList = v2700UiOptConfig.getForbiddenChannelList()) == null || !forbiddenChannelList.contains(str)) {
                return true;
            }
            return LIZJ();
        }
        return LIZJ();
    }
}
