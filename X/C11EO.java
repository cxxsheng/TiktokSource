package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.RefreshType;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.topic.ab.ProfilePostGuideRefreshCount;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.11EO, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11EO {
    public static Keva LIZJ() {
        return ProfileTipManager.LIZLLL.getValue();
    }

    public static int LIZLLL(String guideId, String guideType) {
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        return LIZJ().getInt(LIZIZ(guideId, guideType), 0);
    }

    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish_guide_count");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(MyProfileGuideWidget myProfileGuideWidget, String guideId, String guideType) {
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        String strLIZIZ = LIZIZ(guideId, guideType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish_guide_timestamp");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(guideId);
        sb.append('_');
        sb.append(guideType);
        String strRelease = StringBuilderCache.release(sb);
        int i = LIZJ().getInt(strLIZIZ, 0) + 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("guideId: ");
        sb2.append(guideId);
        sb2.append(", showCount: ");
        sb2.append(i);
        sb2.append(", track: ");
        String string = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(StringsKt__StringsJVMKt.replace$default(string, ',', '\n', false, 4, (Object) null));
        PandaLog.LIZLLL("ProfileTipManager", StringBuilderCache.release(sb2));
        if (i >= ProfilePostGuideRefreshCount.LIZ() + 1) {
            LIZJ().erase(strLIZIZ);
            LIZJ().erase(strRelease);
            if (myProfileGuideWidget != null) {
                myProfileGuideWidget.LJIIL(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), RefreshType.AFTER_SHOW);
            }
        } else {
            LIZJ().storeInt(strLIZIZ, i);
            LIZJ().storeLong(strRelease, System.currentTimeMillis());
        }
        if (!ProfileTipManager.LJ) {
            Map<String, ?> all = LIZJ().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (entry.getValue() instanceof Long) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                linkedHashMap2.put(key, Long.valueOf(((Long) value).longValue()));
            }
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str = (String) entry3.getKey();
                long jLongValue = ((Number) entry3.getValue()).longValue();
                Intrinsics.checkNotNull(str);
                if (StringsKt__StringsJVMKt.startsWith$default(str, "publish_guide_timestamp", false, 2, null) && System.currentTimeMillis() - jLongValue > 2592000000L) {
                    Lazy<Keva> lazy = ProfileTipManager.LIZLLL;
                    LIZJ().erase(str);
                }
            }
            ProfileTipManager.LJ = true;
        }
    }
}
