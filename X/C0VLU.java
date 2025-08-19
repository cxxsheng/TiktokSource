package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VLU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLU {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        long currentTime = timeManager.getCurrentTime();
        if (currentTime <= 0) {
            return System.currentTimeMillis();
        }
        return currentTime;
    }

    public static long LIZIZ(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (!new Regex("^(2[0-3]|1[0-9]|[0-9]|0[0-9]):([0-5][0-9])$").matches(time)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time is not current, time is ");
            sb.append(time);
            AccountLog.LIZJ("Account TimeUtils", StringBuilderCache.release(sb));
            return 0L;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) time, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        int iLIZ = C425701eO.LIZ(0, (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0));
        int iLIZ2 = C425701eO.LIZ(0, (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1));
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, iLIZ);
        calendar.set(12, iLIZ2);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }
}
