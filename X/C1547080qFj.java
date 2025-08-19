package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0qFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547080qFj {
    public static final C1547090qFk LIZ = C1547090qFk.LIZLLL;
    public static final Map<String, InterfaceC1547160qFr> LIZIZ = new LinkedHashMap();

    public static void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidateID [monitorId:");
        sb.append(str);
        sb.append(']');
        StringBuilderCache.release(sb);
        C1553440qPz.LIZLLL();
        LIZ.getClass();
        C1547090qFk.LIZ.remove(str);
        C1547090qFk.LIZIZ.remove(str);
    }

    public static void LIZ(String str, String str2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectBoolean [monitorId:");
        sb.append(str);
        sb.append("][field:");
        sb.append(str2);
        sb.append("][value:");
        sb.append(z);
        sb.append(']');
        StringBuilderCache.release(sb);
        C1553440qPz.LIZLLL();
        LIZLLL(str, str2, Boolean.valueOf(z));
    }

    public static void LIZIZ(String str, String str2, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectLong [monitorId:");
        sb.append(str);
        sb.append("][field:");
        sb.append(str2);
        sb.append("][value:");
        sb.append(j);
        sb.append(']');
        StringBuilderCache.release(sb);
        C1553440qPz.LIZLLL();
        LIZLLL(str, str2, Long.valueOf(j));
    }

    public static void LIZJ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectString [monitorId:");
        sb.append(str);
        sb.append("][field:");
        sb.append(str2);
        sb.append("][value:");
        sb.append(str3);
        sb.append(']');
        StringBuilderCache.release(sb);
        C1553440qPz.LIZLLL();
        LIZLLL(str, str2, str3);
    }

    public static void LIZLLL(String str, String str2, Object obj) {
        int iHashCode = str2.hashCode();
        if (iHashCode == -907987551 ? str2.equals("schema") : !(iHashCode == -245775970 ? !str2.equals("template_res_type") : iHashCode != 855478153 || !str2.equals("container_name"))) {
            LIZ.getClass();
            C1547090qFk.LIZ(str).put(str2, obj);
        } else {
            LIZ.getClass();
            C1547090qFk.LIZIZ(str).put(str2, obj);
        }
        LIZ.getClass();
        C1547150qFq c1547150qFq = (C1547150qFq) ((LinkedHashMap) C1547090qFk.LIZJ).get(str);
        if (c1547150qFq != null) {
            InterfaceC1547160qFr interfaceC1547160qFr = (InterfaceC1547160qFr) ((LinkedHashMap) LIZIZ).get(c1547150qFq.LIZIZ);
            if (interfaceC1547160qFr != null) {
                c1547150qFq.LIZ.get();
                interfaceC1547160qFr.LIZIZ();
            }
        }
    }
}
