package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CF {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dylite_feed_share_coin_repo_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static HashMap LIZIZ() {
        HashMap map = null;
        try {
            map = (HashMap) GsonUtil.getGson().fromJson(LIZ().getString("has_coin_shared_times_social", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.088E
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.rep3.soc3", "gsha1coitima", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "null";
            }
            C779860Ubl.LIZIZ("SocialGoldFrequencyRepo", message);
        }
        if (map == null) {
            return new HashMap();
        }
        return map;
    }
}
