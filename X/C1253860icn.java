package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.utils.Logger;

/* renamed from: X.0icn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253860icn {
    public static C1253830ick LIZ(Intent intent) {
        int intExtra = intent.getIntExtra("PENDING_START_ACTIVITY_ACTION_KEY", -1);
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPendingStartActivityActionFromIntent() called with: intent = ");
        sb.append(intent);
        sb.append(", pendingStartActivityActionKey = ");
        sb.append(intExtra);
        logger.i("PendingStartActivityAction", StringBuilderCache.release(sb));
        return C1253830ick.LJ.get(Integer.valueOf(intExtra));
    }

    public static C1253830ick LIZIZ(Intent intent) {
        int intExtra = intent.getIntExtra("PENDING_START_ACTIVITY_ACTION_KEY", -1);
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePendingStartActivityActionFromIntent() called with: intent = ");
        sb.append(intent);
        sb.append(", pendingStartActivityActionKey = ");
        sb.append(intExtra);
        logger.i("PendingStartActivityAction", StringBuilderCache.release(sb));
        if (C1250900iY1.LIZ().LJIIZILJ()) {
            logger.w("PendingStartActivityAction", "removePendingStartActivityActionFromIntent", new Throwable("stack_location"));
        }
        return C1253830ick.LJ.remove(Integer.valueOf(intExtra));
    }
}
