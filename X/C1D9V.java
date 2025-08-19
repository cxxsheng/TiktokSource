package X;

import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1D9V, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D9V {
    public static final int LIZ = C787002vZ.LIZ().LIZIZ();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"hard_ad", "soft_ad", "m2", "high_level_commerce", "ecom", "local", "system_origin_122", "system_origin_other", "clue_ad", "download_ad", "landing_type_other", "live_ad", "image_mode_other"});
    public static final Map<String, C407760Fs3> LIZJ = new LinkedHashMap();
    public static final String LIZLLL = "- qi_market_log";

    public static int LIZ(String str, boolean z, C1D9W c1d9w, Set set) {
        Integer numValueOf;
        int iIntValue;
        Map<String, C407760Fs3> map = LIZJ;
        C407760Fs3 c407760Fs3 = (C407760Fs3) ((LinkedHashMap) map).get(str);
        String str2 = null;
        if (c407760Fs3 != null) {
            numValueOf = Integer.valueOf(c407760Fs3.LIZIZ);
            str2 = c407760Fs3.LIZ;
        } else {
            numValueOf = null;
        }
        int i = -1;
        if (c407760Fs3 != null) {
            if (set.contains(str2)) {
                Log.d(LIZLLL, "check set contains last");
                int i2 = c1d9w.LIZIZ;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                i = (i2 - iIntValue) - 1;
            } else if (set.size() >= LIZ) {
                Log.d(LIZLLL, "not contains and max count, gap: -100");
                i = -100;
            } else {
                Log.d(LIZLLL, "real not find, gap: -1");
            }
        }
        if (z) {
            C407760Fs3 c407760Fs32 = new C407760Fs3(c1d9w.LIZ, c1d9w.LIZIZ);
            String str3 = LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need update: ");
            sb.append(z);
            sb.append(", update info: ");
            sb.append(c407760Fs32);
            Log.d(str3, StringBuilderCache.release(sb));
            map.put(str, c407760Fs32);
        }
        String str4 = LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("type: ");
        sb2.append(str);
        sb2.append(", last info ");
        sb2.append(c407760Fs3);
        sb2.append(", gap: ");
        sb2.append(i);
        Log.d(str4, StringBuilderCache.release(sb2));
        return i;
    }
}
