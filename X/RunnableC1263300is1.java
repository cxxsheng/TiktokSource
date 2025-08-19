package X;

import Y.ARunnableS363S0100000_27;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;
import com.ss.android.ugc.aweme.memory.MemoryStateUtils;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0is1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class RunnableC1263300is1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1263330is4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC1263300is1(int i, C1263330is4 c1263330is4, String str) {
        this.a = i;
        this.b = c1263330is4;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean zBooleanValue;
        Boolean bool;
        boolean z;
        int i = this.a;
        C1263330is4 c1263330is4 = this.b;
        String memoryInfo = this.c;
        C1263320is3 c1263320is3 = MemoryStateRig.LIZJ;
        if (c1263320is3 != null && c1263320is3.LIZLLL == i) {
            return;
        }
        C1263320is3 c1263320is3LIZIZ = C1263320is3.LIZIZ(c1263330is4);
        long j = i;
        c1263320is3LIZIZ.LIZLLL = j;
        c1263320is3LIZIZ.LIZJ = memoryInfo;
        if (MemoryStateRig.LIZLLL.add(Long.valueOf(j))) {
            c1263320is3LIZIZ.LJFF = true;
        }
        HashMap map = new HashMap();
        map.put("memory_info", memoryInfo);
        if (c1263320is3 != null) {
            map.put("memory_diff", c1263320is3LIZIZ.LIZ(c1263320is3.LIZ));
            map.put("last_memory_info", c1263320is3LIZIZ.LIZJ);
        }
        map.put("reportTimes", 0);
        MemoryStateRig.LJFF(ApplicationHolder.getApplication().getApplicationContext(), "prf_memory_page_diff_usage", c1263320is3LIZIZ, map);
        MemoryStateRig.LIZJ = c1263320is3LIZIZ;
        Intrinsics.checkNotNullParameter(c1263330is4, "<this>");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        if (c1263330is4.LJII == null) {
            Map<String, Integer> map2 = c1263330is4.LJI;
            if (map2 != null && !map2.isEmpty()) {
                for (Map.Entry<String, Integer> entry : map2.entrySet()) {
                    SecureRandom secureRandom = new SecureRandom();
                    Integer value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    if (secureRandom.nextInt(value.intValue()) == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(entry.getKey());
                    sb.append(':');
                    sb.append(z);
                    log.d("MemoryStateRig", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(entry.getKey(), "default")) {
                        c1263330is4.LJIIIIZZ = z;
                    } else {
                        HashMap<String, Boolean> map3 = c1263330is4.LJII;
                        if (map3 != null) {
                            map3.put(entry.getKey(), Boolean.valueOf(z));
                        }
                    }
                }
            } else {
                c1263330is4.LJII = new HashMap<>();
                c1263330is4.LJIIIIZZ = true;
            }
        }
        HashMap<String, Boolean> map4 = c1263330is4.LJII;
        if (map4 != null && (bool = map4.get(memoryInfo)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = c1263330is4.LJIIIIZZ;
        }
        if (!zBooleanValue) {
            return;
        }
        MemoryStateUtils.LIZ().postDelayed(new ARunnableS363S0100000_27(c1263320is3LIZIZ, 75), c1263330is4.LIZJ * 1000);
    }
}
