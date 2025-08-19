package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0icm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253850icm {
    public static C1253840icl LIZ(Intent[] intentArr) {
        Intent intent = (Intent) ArraysKt___ArraysKt.getOrNull(intentArr, 0);
        if (intent != null) {
            int intExtra = intent.getIntExtra("PENDING_START_ACTIVITIES_ACTION_KEY", -1);
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPendingStartActivitiesActionFromIntent() called with: intents = ");
            sb.append(intentArr);
            sb.append(", pendingStartActivitiesActionKey = ");
            sb.append(intExtra);
            logger.i("PendingStartActivityAction", StringBuilderCache.release(sb));
            return C1253840icl.LJ.get(Integer.valueOf(intExtra));
        }
        return null;
    }

    public static C1253840icl LIZIZ(Intent[] intentArr) {
        Intent intent = (Intent) ArraysKt___ArraysKt.getOrNull(intentArr, 0);
        if (intent != null) {
            int intExtra = intent.getIntExtra("PENDING_START_ACTIVITIES_ACTION_KEY", -1);
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removePendingStartActivitiesActionFromIntent() called with: intents = ");
            sb.append(intentArr);
            sb.append(", pendingStartActivitiesActionKey = ");
            sb.append(intExtra);
            logger.i("PendingStartActivityAction", StringBuilderCache.release(sb));
            if (C1250900iY1.LIZ().LJIIZILJ()) {
                logger.w("PendingStartActivityAction", "removePendingStartActivitiesActionFromIntent", new Throwable("stack_location"));
            }
            return C1253840icl.LJ.remove(Integer.valueOf(intExtra));
        }
        return null;
    }
}
