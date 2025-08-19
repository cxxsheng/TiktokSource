package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0kGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317200kGx implements Comparator<RemindEvent> {
    public static boolean LIZIZ(RemindEvent remindEvent, RemindEvent remindEvent2) {
        if (LIZ(remindEvent, remindEvent2) <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(RemindEvent remindEvent, RemindEvent remindEvent2) {
        return LIZ(remindEvent, remindEvent2);
    }

    public static int LIZ(RemindEvent remindEvent, RemindEvent remindEvent2) {
        Map<String, Integer> map;
        Integer num;
        if (remindEvent == null) {
            if (remindEvent2 == null) {
                return 0;
            }
            if (remindEvent == null) {
                return -1;
            }
        }
        if (remindEvent2 == null) {
            return 1;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        Map<String, Integer> map2 = c1317600kHb.LJJIJIL;
        if (map2 != null && !((HashMap) map2).isEmpty()) {
            map = c1317600kHb.LJJIJIL;
        } else {
            map = (Map) AddictionAvoidConfigKt.LIZIZ.getValue();
        }
        Integer num2 = null;
        if (map != null) {
            num = map.get(C1317590kHa.LIZ(remindEvent));
            num2 = map.get(C1317590kHa.LIZ(remindEvent2));
        } else {
            num = null;
        }
        if (num == null) {
            if (num2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("left: ");
                sb.append(remindEvent);
                sb.append(" right ");
                sb.append(remindEvent2);
                sb.append(" map ");
                sb.append(map);
                sb.append(" all null");
                CrashlyticsWrapper.log(6, "AntiAddiction:", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("left: ");
            sb2.append(remindEvent);
            sb2.append(" right ");
            sb2.append(remindEvent2);
            sb2.append(" map ");
            sb2.append(map);
            sb2.append(" left null");
            CrashlyticsWrapper.log(6, "AntiAddiction:", StringBuilderCache.release(sb2));
            return -1;
        }
        if (num2 == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("left: ");
            sb3.append(remindEvent);
            sb3.append(" right ");
            sb3.append(remindEvent2);
            sb3.append(" map ");
            sb3.append(map);
            sb3.append(" right null");
            CrashlyticsWrapper.log(6, "AntiAddiction:", StringBuilderCache.release(sb3));
            return 1;
        }
        return num.intValue() - num2.intValue();
    }
}
