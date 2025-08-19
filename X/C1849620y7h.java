package X;

import Y.AConsumerS123S0100000_36;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.SharePanelSocialNetworkCreateGroup;
import com.ss.android.ugc.aweme.im.service.model.BizEventType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.schedulers.Schedulers;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849620y7h {
    public static final C1849620y7h LIZ = new C1849620y7h();
    public static final String LIZIZ = PlatformAbility.LIZIZ.getAccount().getCurUserId();
    public static final Map<String, C1081890e9Q> LIZJ = new ConcurrentHashMap();

    public static long LIZLLL() {
        return LIZJ().getLong("create_group_share_next_show_timestamp", 0L);
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_network_create_group_share_keva_");
        sb.append(LIZIZ);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static Map LIZIZ() {
        Map map = (Map) GsonUtil.LJIIIIZZ(LIZJ().getString("social_network_each_group_show_info", ""), new TypeToken<Map<String, C1081890e9Q>>() { // from class: X.0y7n
        }.getType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取本地存储的关系组信息：");
        sb.append(map);
        LJI(StringBuilderCache.release(sb));
        return map;
    }

    public final C1081890e9Q LJII() {
        Map mapLIZIZ;
        long jLJ = LJ(this, 0);
        if (jLJ > LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新日历时间 下次插入时间：");
            sb.append(C427210GiK.LIZ(1000 * jLJ));
            LJI(StringBuilderCache.release(sb));
            LIZJ().storeLong("create_group_share_next_show_timestamp", jLJ);
            LIZJ().storeInt("create_group_share_show_count_today", 0);
        }
        long j = 1000;
        if (System.currentTimeMillis() < LIZLLL() * j) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("退场期间, 下次展示时间： ");
            sb2.append(C427210GiK.LIZ(LIZLLL() * j));
            LJI(StringBuilderCache.release(sb2));
            return null;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        if (concurrentHashMap.isEmpty() && (mapLIZIZ = LIZIZ()) != null && !mapLIZIZ.isEmpty()) {
            concurrentHashMap.putAll(mapLIZIZ);
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        int i = UserPublishActiveness.INVALID_VALUE;
        C1081890e9Q c1081890e9Q = null;
        while (it.hasNext()) {
            C1081890e9Q c1081890e9Q2 = (C1081890e9Q) ((Map.Entry) it.next()).getValue();
            int i2 = c1081890e9Q2.LIZJ;
            if (i2 < i) {
                c1081890e9Q = c1081890e9Q2;
                i = i2;
            }
        }
        if (c1081890e9Q != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("展示关系组 ");
            sb3.append(c1081890e9Q);
            LJI(StringBuilderCache.release(sb3));
            return c1081890e9Q;
        }
        LJI("暂无可推荐的关系");
        return null;
    }

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog.i("SocialNetworkCreateGroup", msg);
    }

    public final void LIZ(C1081890e9Q c1081890e9Q) {
        if (c1081890e9Q == null) {
            return;
        }
        LIZJ().storeInt("create_group_share_show_count_total", 0);
        LJI("点击了，清空总共展示次数");
    }

    public final void LJIIIIZZ(int i) {
        long jLJ = LJ(this, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("退场时间：");
        sb.append(i);
        sb.append(" 天，下次插入时间");
        sb.append(C427210GiK.LIZ(1000 * jLJ));
        LJI(StringBuilderCache.release(sb));
        LIZJ().storeLong("create_group_share_next_show_timestamp", jLJ);
        LIZJ().storeInt("create_group_share_show_count_today", 0);
    }

    public static long LJ(C1849620y7h c1849620y7h, int i) {
        c1849620y7h.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, i);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis() / 1000;
    }

    public final void LJFF(C1081890e9Q c1081890e9Q, String enterFrom, String enterMethod, String awemeId) {
        int i;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("group_id", awemeId);
        C1866710yZG.LJFF("create_group_share_icon_show", c1849320y7D.builder());
        if (c1081890e9Q == null) {
            return;
        }
        String str3 = c1081890e9Q.LIZ;
        String str4 = c1081890e9Q.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append('_');
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        C1081890e9Q c1081890e9Q2 = (C1081890e9Q) concurrentHashMap.get(strRelease);
        if (c1081890e9Q2 != null) {
            i = c1081890e9Q2.LIZJ;
        } else {
            i = 0;
        }
        int i2 = i + 1;
        C1081890e9Q c1081890e9Q3 = (C1081890e9Q) concurrentHashMap.get(strRelease);
        String[] strArr = new String[2];
        String str5 = "";
        if (c1081890e9Q3 == null || (str = c1081890e9Q3.LIZ) == null) {
            str = "";
        }
        strArr[0] = str;
        if (c1081890e9Q3 != null && (str2 = c1081890e9Q3.LIZIZ) != null) {
            str5 = str2;
        }
        strArr[1] = str5;
        AnonymousClass0978.LIZ.reportSocialNetworkShow(new C319030CVu(Integer.valueOf(BizEventType.VideoShareRecommendGroupShow.getType()), new C0CW4(CollectionsKt__CollectionsKt.listOf((Object[]) strArr)))).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(93), 47), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(410), 47));
        SharePanelSocialNetworkCreateGroup.LIZ.getClass();
        if (i2 >= SharePanelSocialNetworkCreateGroup.LIZIZ().LIZJ()) {
            concurrentHashMap.remove(strRelease);
        } else {
            C1081890e9Q c1081890e9Q4 = (C1081890e9Q) concurrentHashMap.get(strRelease);
            if (c1081890e9Q4 != null) {
                c1081890e9Q4.LIZJ = i2;
            }
        }
        ImTask.callInBackground("SocialNetworkCreateGroupShareManager_saveGroupInfo", CallableC1849630y7i.a);
        int i3 = LIZJ().getInt("create_group_share_show_count_today", 0) + 1;
        if (i3 >= SharePanelSocialNetworkCreateGroup.LIZIZ().LIZ()) {
            LJIIIIZZ(1);
        } else {
            LIZJ().storeInt("create_group_share_show_count_today", i3);
        }
        int i4 = LIZJ().getInt("create_group_share_show_count_total", 0) + 1;
        if (i3 >= SharePanelSocialNetworkCreateGroup.LIZIZ().LJFF()) {
            LJIIIIZZ(SharePanelSocialNetworkCreateGroup.LIZIZ().LIZIZ());
        } else {
            LIZJ().storeInt("create_group_share_show_count_total", i4);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("关系组（");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append("）展现了");
        sb2.append(i2);
        sb2.append(" 次， 今天展示了");
        sb2.append(i3);
        sb2.append(" 次， 一共展示了");
        sb2.append(i4);
        sb2.append(" 次 ");
        LJI(StringBuilderCache.release(sb2));
    }
}
