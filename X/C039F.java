package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.039F, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039F {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final String LIZ(Aweme aweme) {
        String aid;
        long jLongValue;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        Map<String, Long> map = LIZIZ;
        Long l = (Long) ((LinkedHashMap) map).get(aid);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String strValueOf = String.valueOf(jLongValue);
        map.put(aid, 0L);
        return strValueOf;
    }

    @JvmStatic
    public static final void LIZIZ(Aweme aweme) {
        String aid;
        long jLongValue;
        long jCurrentTimeMillis;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return;
        }
        Map<String, Long> map = LIZ;
        Long l = (Long) ((LinkedHashMap) map).get(aid);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Map<String, Long> map2 = LIZIZ;
        Long l2 = (Long) ((LinkedHashMap) map2).get(aid);
        if (l2 != null) {
            jCurrentTimeMillis = l2.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (jLongValue != -1) {
            jCurrentTimeMillis += System.currentTimeMillis() - jLongValue;
        }
        map.put(aid, -1L);
        map2.put(aid, Long.valueOf(jCurrentTimeMillis));
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme) {
        String aid;
        long jLongValue;
        long jCurrentTimeMillis;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return;
        }
        Map<String, Long> map = LIZ;
        Long l = (Long) ((LinkedHashMap) map).get(aid);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Map<String, Long> map2 = LIZIZ;
        Long l2 = (Long) ((LinkedHashMap) map2).get(aid);
        if (l2 != null) {
            jCurrentTimeMillis = l2.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (jLongValue != -1) {
            jCurrentTimeMillis += System.currentTimeMillis() - jLongValue;
        }
        map.put(aid, Long.valueOf(System.currentTimeMillis()));
        map2.put(aid, Long.valueOf(jCurrentTimeMillis));
    }
}
