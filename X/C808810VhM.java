package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0VhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808810VhM implements InterfaceC19326510cW {
    public static final C808810VhM LIZ = new C808810VhM();
    public static final Map<Integer, Set<String>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(10, SetsKt__SetsJVMKt.setOf("message")), TuplesKt.to(9, SetsKt__SetsJVMKt.setOf("message_card")), TuplesKt.to(26, SetsKt__SetsJVMKt.setOf("message_inner_message")), TuplesKt.to(14, SetsKt__SetsJVMKt.setOf("fans")), TuplesKt.to(13, SetsKt__SetsJVMKt.setOf("following")), TuplesKt.to(44, SetsKt__SetsJVMKt.setOf("following")), TuplesKt.to(43, SetsKt__SetsJVMKt.setOf("profile_visitor_card")), TuplesKt.to(45, SetsKt__SetsJVMKt.setOf("friends_list")), TuplesKt.to(12, SetsKt__SetsKt.setOf((Object[]) new String[]{"friends_list", "homepage_familiar"})));

    @Override // X.InterfaceC19326510cW
    public final boolean LJIILIIL(int i) {
        SimpleDateFormat simpleDateFormat = C535280KsF.LIZ;
        JsonObject jsonObjectLIZIZ = C01MW.LIZIZ(i);
        if (jsonObjectLIZIZ == null) {
            return true;
        }
        int i2 = C535280KsF.LIZ().getInt(C535280KsF.LIZIZ(i), 0);
        Keva kevaLIZ = C535280KsF.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_click_close_timestamp_");
        sb.append(i);
        long j = kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (jCurrentTimeMillis < timeUnit.toMillis(C810840Vkd.LIZ(jsonObjectLIZIZ, "exit_days_after_close", 7))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isEnableRecUserList: 距离上次点叉时间（");
            sb2.append(C1141670fhq.LIZ.LJI(j));
            sb2.append("）不足");
            sb2.append(C810840Vkd.LIZ(jsonObjectLIZIZ, "exit_days_after_close", 7));
            sb2.append("天, return");
            C810840Vkd.LIZIZ(i, StringBuilderCache.release(sb2));
        } else {
            int iLIZ = C810840Vkd.LIZ(jsonObjectLIZIZ, "close_times_threshold", 1);
            if (iLIZ < 0 || i2 < iLIZ) {
                return true;
            }
            long jLIZ = C810840Vkd.LIZ(jsonObjectLIZIZ, "exit_days_after_click_close_threshold_times", -1);
            if (jLIZ < 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isEnableRecUserList: 点叉");
                sb3.append(i2);
                sb3.append("次，触发永久退场, return");
                C810840Vkd.LIZIZ(i, StringBuilderCache.release(sb3));
            } else if (System.currentTimeMillis() - j < timeUnit.toMillis(jLIZ)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("isEnableRecUserList: 命中'点叉");
                sb4.append(iLIZ);
                sb4.append("次，退场");
                sb4.append(jLIZ);
                sb4.append("天'策略, 上次点叉时间=");
                sb4.append(C1141670fhq.LIZ.LJI(j));
                sb4.append("，return");
                C810840Vkd.LIZIZ(i, StringBuilderCache.release(sb4));
            } else {
                C535280KsF.LIZ().erase(C535280KsF.LIZIZ(i));
                return true;
            }
        }
        return false;
    }
}
