package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.154M, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154M implements InterfaceC1863710yUQ {
    public static final C154M LIZ = new C154M();

    public final boolean LIZ() {
        String badgeText;
        JSONObject jSONObject = HLGImRainBubbleFor2023SpringFestival.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            badgeText = bottomTabAbility.getBadgeText("homepage_notification");
        } else {
            badgeText = null;
        }
        JSONObject jSONObject2 = HLGImRainBubbleFor2023SpringFestival.LIZ;
        if (jSONObject2 != null && Intrinsics.areEqual(jSONObject2.optString("desc"), badgeText)) {
            return false;
        }
        return true;
    }
}
