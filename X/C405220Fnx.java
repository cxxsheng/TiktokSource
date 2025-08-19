package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SegmentJump;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Fnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405220Fnx {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        Boolean bool = (Boolean) ((LinkedHashMap) LIZJ).get(aweme.getAid());
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @JvmStatic
    public static final String LIZJ(Aweme aweme) {
        SegmentJump segmentJump;
        String text;
        if (aweme != null && (segmentJump = aweme.getSegmentJump()) != null && (text = segmentJump.getText()) != null && text.length() != 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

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
    public static final void LIZLLL(Aweme aweme) {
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
        LIZJ.put(aid, Boolean.FALSE);
    }

    @JvmStatic
    public static final void LJ(Aweme aweme) {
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
        LIZJ.put(aid, Boolean.TRUE);
    }
}
