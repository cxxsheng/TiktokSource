package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678740tg5 {
    public static final List<String> LIZ = new ArrayList();

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_tab_watch_for_free_right_record_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static boolean LIZIZ() {
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        long j = LIZJ().getLong("start_time", 0L);
        long j2 = LIZJ().getLong("end_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j == 0 || j2 == 0 || j > jCurrentTimeMillis || jCurrentTimeMillis > j2) {
            return false;
        }
        return true;
    }

    public static C1678750tg6 LIZLLL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (C1678750tg6) GsonUtil.getGson().fromJson(str, C1678750tg6.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uti.pla31", "pawatfofre3ristr5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LJ(C1678750tg6 c1678750tg6) {
        if (!c1678750tg6.LIZJ()) {
            LIZJ().erase("start_time");
            LIZJ().erase("end_time");
            return;
        }
        long jLIZLLL = c1678750tg6.LIZLLL();
        long jLIZ = c1678750tg6.LIZ();
        if (jLIZLLL != 0 && jLIZ != 0) {
            long j = 1000;
            LIZJ().storeLong("start_time", jLIZLLL * j);
            LIZJ().storeLong("end_time", jLIZ * j);
        }
    }

    public static boolean LIZ(Aweme nextAweme, String str) {
        Intrinsics.checkNotNullParameter(nextAweme, "nextAweme");
        if ((!Intrinsics.areEqual(str, "homepage_playlet_stream") && !Intrinsics.areEqual(str, "playlet_center_page_stream")) || !C1694520u5X.LIZIZ.LJFF(nextAweme) || !LIZIZ()) {
            return true;
        }
        return false;
    }

    public static void LJFF(Context context, List list) {
        String strJoinToString$default;
        if (C1009550cGk.LIZIZ()) {
            return;
        }
        DuxToast.showText(context, "已享短剧频道免广告看7天", 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, 0);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", "homepage_playlet_stream");
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        pairArr[1] = TuplesKt.to("user_type", strJoinToString$default);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playletfree_toast_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.playlet.util.PlayletFreeWatchUtil", "com.ss.android.ugc.aweme.playlet.util.PlayletFreeWatchUtil", "showPopupToast", "(Landroid/content/Context;Ljava/util/List;)V", "0");
    }
}
