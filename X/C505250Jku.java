package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505250Jku {
    public static final C505250Jku LIZ = new C505250Jku();
    public static final Map<String, C0KK7> LIZIZ = new ConcurrentHashMap();
    public static String LIZJ;

    public static C0KK7 LIZ(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        return (C0KK7) ((ConcurrentHashMap) LIZIZ).get(LIZIZ(themeId));
    }

    public static C0KK7 LIZLLL(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        String strLIZIZ = LIZIZ(themeId);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        C0KK7 c0kk7 = (C0KK7) concurrentHashMap.get(strLIZIZ);
        if (c0kk7 == null) {
            C0KK7 c0kk72 = new C0KK7(0);
            concurrentHashMap.put(strLIZIZ, c0kk72);
            return c0kk72;
        }
        return c0kk7;
    }

    public static String LIZIZ(String str) {
        String currentUserID = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).accountService().getCurrentUserID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(String str) {
        if (str == null) {
            Iterator it = ((ConcurrentHashMap) LIZIZ).entrySet().iterator();
            while (it.hasNext()) {
                ((C0KK7) ((Map.Entry) it.next()).getValue()).LIZIZ = null;
            }
            return;
        }
        LIZLLL(str).LIZIZ = null;
    }
}
