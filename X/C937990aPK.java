package X;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937990aPK {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        Boolean boolValueOf;
        String strCurrentShowTab;
        ITopTabAbility topTabAbility;
        ILive live;
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iLiveRoomServiceRoomService = live.roomService()) != null) {
            boolValueOf = Boolean.valueOf(iLiveRoomServiceRoomService.inLivingRoom());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return "live";
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null)) {
            return "";
        }
        return strCurrentShowTab;
    }
}
