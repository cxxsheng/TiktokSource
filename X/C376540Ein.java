package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ein, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376540Ein {
    public static long LIZ;
    public static boolean LIZIZ;
    public static final Set<String> LIZJ = new LinkedHashSet();

    public static void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLaunchTime: ");
        sb.append(from);
        LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
        if (OutAbilityKt.LIZ().isLogin()) {
            LIZ = SystemClock.elapsedRealtime();
        }
    }

    public static void LIZ(C376550Eio c376550Eio) {
        Set<String> set = LIZJ;
        String str = c376550Eio.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(OutAbilityKt.LIZ().LIZ());
        set.add(StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("table", c376550Eio.LIZ);
        linkedHashMap.put("stage", c376550Eio.LIZIZ);
        linkedHashMap.put("is_synced", Integer.valueOf(c376550Eio.LIZJ ? 1 : 0));
        linkedHashMap.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - LIZ));
        OutAbilityKt.LIZ().LIZJ("uc_data_monitor_valid_time", linkedHashMap);
    }
}
