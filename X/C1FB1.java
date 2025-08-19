package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.api.MallBubbleGetAPI;
import io.reactivex.Observable;
import java.util.Map;

/* renamed from: X.1FB1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FB1 {
    public static final /* synthetic */ C1FB1 LIZ = new C1FB1();

    public static int LIZIZ() {
        Integer numLIZIZ = C0NA8.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() != 0) {
            int i = 1;
            if (numLIZIZ.intValue() != 1) {
                i = 2;
                if (numLIZIZ.intValue() != 2) {
                    return 0;
                }
            }
            return i;
        }
        return 0;
    }

    public static String LIZ() {
        Integer numValueOf;
        if (LIZIZ() != 2) {
            return null;
        }
        if (C0OEE.LIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null) {
                return null;
            }
            numValueOf = Integer.valueOf(bottomTabAbility.getBadgeCount("homepage_mall"));
        } else {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null) {
                return null;
            }
            numValueOf = Integer.valueOf(topTabAbility.getBadgeCount("homepage_mall"));
        }
        if (numValueOf == null) {
            return null;
        }
        return numValueOf.toString();
    }

    public static Observable LIZJ(Integer num, Integer num2, Integer num3, String str, Map map) {
        try {
            return ((MallBubbleGetAPI) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", MallBubbleGetAPI.class)).mallBubbleGet(num, num2, num3, str, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.bub.api.mal61", "malbubg", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mallBubbleGet error message:");
            sb.append(e.getMessage());
            ALog.e("mall_message", StringBuilderCache.release(sb));
            return null;
        }
    }
}
