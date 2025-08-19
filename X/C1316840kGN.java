package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316840kGN extends C1316710kGA {
    public C1316840kGN(Context context, RemindEvent event, C1318010kIG awemeConfig, C1317500kHR usage) {
        String string;
        String string2;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(awemeConfig, "awemeConfig");
        Intrinsics.checkNotNullParameter(usage, "usage");
        long j = usage.LIZ;
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (j + timeUnit.toMillis(1L) == event.LJIIJJI()) {
            string = context.getString(R.string.__res_0x7f111e1d);
        } else {
            string = context.getString(R.string.__res_0x7f111e1e);
        }
        Intrinsics.checkNotNull(string);
        long millis = usage.LIZ + timeUnit.toMillis(1L);
        long jLIZIZ = C1317390kHG.LIZIZ(usage, TimeUnit.HOURS);
        if (millis == event.LJIIJJI()) {
            string2 = context.getString(R.string.__res_0x7f1132de);
        } else if (jLIZIZ >= 4) {
            string2 = context.getString(R.string.__res_0x7f1132dc);
        } else {
            string2 = context.getString(R.string.__res_0x7f1132dd, "", Long.valueOf(jLIZIZ));
        }
        Intrinsics.checkNotNull(string2);
        String string3 = context.getString(R.string.__res_0x7f111dd5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        C1316730kGC c1316730kGC = new C1316730kGC(string3, new ACListenerS42S0100000_4(event, 211), null);
        if (usage.LIZ + timeUnit.toMillis(1L) != event.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        super(event, string, string2, c1316730kGC, null, awemeConfig, z, null, 128);
    }
}
