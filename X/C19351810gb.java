package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.contact.experiment.FeedContactPermissionCardExitFrequencyConfigSettings;
import com.ss.android.ugc.aweme.contact.manager.FeedContactPermissionCardExitActionType;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.10gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19351810gb {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Map<String, Set<String>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("click_negative_btn", new LinkedHashSet()), TuplesKt.to("directly_pass", new LinkedHashSet()));

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_insert_contact_permission_card_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZ(@FeedContactPermissionCardExitActionType String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Keva kevaLIZIZ = LIZIZ();
        Set<String> set = LIZIZ.get(type);
        if (set != null) {
            set.clear();
        }
        kevaLIZIZ.erase(LIZLLL(type));
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_");
        sb.append(str);
        sb.append("_exit_action_times");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String str) {
        int iLIZJ;
        int i = LIZIZ().getInt(LIZLLL(str), 0);
        Keva kevaLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_");
        sb.append(str);
        sb.append("_exit_action_timestamp");
        long jLJ = 0;
        long j = kevaLIZIZ.getLong(StringBuilderCache.release(sb), 0L);
        if (Intrinsics.areEqual(str, "click_negative_btn")) {
            iLIZJ = ((C960760b03) FeedContactPermissionCardExitFrequencyConfigSettings.LIZJ.getValue()).LIZIZ();
        } else if (Intrinsics.areEqual(str, "directly_pass")) {
            iLIZJ = ((C960760b03) FeedContactPermissionCardExitFrequencyConfigSettings.LIZJ.getValue()).LIZJ();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type=");
            sb2.append(str);
            sb2.append(" is invalid!");
            C1212670hYM.LIZIZ(StringBuilderCache.release(sb2));
            iLIZJ = 0;
        }
        if (i >= iLIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            TimeUnit timeUnit = TimeUnit.DAYS;
            if (Intrinsics.areEqual(str, "click_negative_btn")) {
                jLJ = ((C960760b03) FeedContactPermissionCardExitFrequencyConfigSettings.LIZJ.getValue()).LIZ();
            } else if (Intrinsics.areEqual(str, "directly_pass")) {
                jLJ = ((C960760b03) FeedContactPermissionCardExitFrequencyConfigSettings.LIZJ.getValue()).LJ();
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("type=");
                sb3.append(str);
                sb3.append(" is invalid!");
                C1212670hYM.LIZIZ(StringBuilderCache.release(sb3));
            }
            if (jCurrentTimeMillis > timeUnit.toMillis(jLJ)) {
                LIZ(str);
                LIZIZ().storeString("key_erased_exit_type", str);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("\n                isExited: 触发退场，type=");
                sb4.append(str);
                sb4.append("\n                    触发退场次数=");
                sb4.append(i);
                sb4.append(",\n                    上次触发退场时间=");
                sb4.append(RelationService.INSTANCE.getRelationUtils().LJI(j));
                sb4.append("\n            ");
                C19351410gX.LIZ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4)));
                return true;
            }
        }
        return false;
    }

    public static void LJ(@FeedContactPermissionCardExitActionType String type, String cardId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Set<String> set = LIZIZ.get(type);
        if (set == null || !set.add(cardId)) {
            return;
        }
        Keva kevaLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_");
        sb.append(type);
        sb.append("_exit_action_timestamp");
        kevaLIZIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        int i = kevaLIZIZ.getInt(LIZLLL(type), 0) + 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("markExitAction: type=");
        sb2.append(type);
        sb2.append(", newTimes=");
        sb2.append(i);
        C19351510gY.LIZ(StringBuilderCache.release(sb2));
        kevaLIZIZ.storeInt(LIZLLL(type), i);
    }
}
