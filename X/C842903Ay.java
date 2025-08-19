package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842903Ay implements ActivityStack.OnAppBackGroundListener {
    public static final C842903Ay a;
    public static final HashMap<String, C842803Ax> b;
    public static final Keva c;
    public static boolean d;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    public static long LIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        for (Map.Entry<String, C842803Ax> entry : b.entrySet()) {
            entry.getKey();
            C842803Ax value = entry.getValue();
            a.getClass();
            LIZJ(value);
        }
    }

    static {
        C842903Ay c842903Ay = new C842903Ay();
        a = c842903Ay;
        b = MapsKt__MapsKt.hashMapOf(TuplesKt.to("vv_24h", new C842803Ax(0, 0L, 0, "vv_24h", true)), TuplesKt.to("vv_today", new C842803Ax(0, 0L, 0, "vv_today", true)), TuplesKt.to("vv_session", new C842803Ax(0, 0L, 0, "vv_session", false)));
        c = Keva.getRepo("fanta_commerce_feature");
        c842903Ay.LIZIZ();
        ActivityStack.addAppBackGroundListener(c842903Ay);
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis;
        for (Map.Entry<String, C842803Ax> entry : b.entrySet()) {
            String key = entry.getKey();
            C842803Ax value = entry.getValue();
            if (value.LJ) {
                Keva keva = c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("commerce_");
                sb.append(key);
                value.LIZIZ = keva.getInt(StringBuilderCache.release(sb), 0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("total_");
                sb2.append(key);
                value.LIZJ = keva.getInt(StringBuilderCache.release(sb2), 0);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ts_");
                sb3.append(key);
                String strRelease = StringBuilderCache.release(sb3);
                if (Intrinsics.areEqual(key, "vv_today")) {
                    a.getClass();
                    jCurrentTimeMillis = LIZ();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                value.LIZLLL = keva.getLong(strRelease, jCurrentTimeMillis);
            }
        }
        d = true;
    }

    public static void LIZJ(C842803Ax c842803Ax) {
        if (c842803Ax.LJ) {
            String str = c842803Ax.LIZ;
            Keva keva = c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("commerce_");
            sb.append(str);
            keva.storeInt(StringBuilderCache.release(sb), c842803Ax.LIZIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("total_");
            sb2.append(str);
            keva.storeInt(StringBuilderCache.release(sb2), c842803Ax.LIZJ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ts_");
            sb3.append(str);
            keva.storeLong(StringBuilderCache.release(sb3), c842803Ax.LIZLLL);
        }
    }

    public static void LIZLLL(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, C842803Ax> entry : b.entrySet()) {
            String key = entry.getKey();
            C842803Ax value = entry.getValue();
            if (Intrinsics.areEqual(key, "vv_24h")) {
                if (jCurrentTimeMillis - value.LIZLLL >= 86400000) {
                    value.LIZJ = 0;
                    value.LIZIZ = 0;
                    value.LIZLLL = jCurrentTimeMillis;
                    a.getClass();
                    LIZJ(value);
                }
            } else if (Intrinsics.areEqual(key, "vv_today") && jCurrentTimeMillis >= value.LIZLLL) {
                value.LIZJ = 0;
                value.LIZIZ = 0;
                a.getClass();
                value.LIZLLL = LIZ();
                LIZJ(value);
            }
            value.LIZJ++;
            value.LIZIZ += i;
            if (i == 1) {
                a.getClass();
                LIZJ(value);
            }
        }
    }
}
