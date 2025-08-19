package X;

import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0js1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301740js1 {
    public static final String LIZ(MobTracker mobTracker, String str, Aweme aweme) {
        String aid;
        String extraParams;
        IEntertainApiMobService iEntertainApiMobService;
        String strLJI;
        Intrinsics.checkNotNullParameter(mobTracker, "<this>");
        String str2 = "";
        if (MobExp.LIZ()) {
            if (aweme != null && aweme.isCopyRightLongVideo()) {
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null && (strLJI = iEntertainApiMobService.LJI(str, "__temp_long_video_from_group_id")) != null) {
                    str2 = strLJI;
                }
                if (str2.length() != 0) {
                    return str2;
                }
            }
            return null;
        }
        if (aweme == null || !aweme.isCopyRightLongVideo()) {
            return null;
        }
        mobTracker.getClass();
        InterfaceC1697150u9m interfaceC1697150u9m = (InterfaceC1697150u9m) CollectionsKt___CollectionsKt.lastOrNull((List) MobTracker.LIZ);
        if (interfaceC1697150u9m != null && (extraParams = interfaceC1697150u9m.getExtraParams("__temp_long_video_from_group_id")) != null) {
            str2 = extraParams;
        }
        if (str2.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual("homepage_hot", str)) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                return null;
            }
        }
        return str2;
    }
}
