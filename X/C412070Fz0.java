package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412070Fz0 {
    public final String LIZ;
    public final ConcurrentHashMap<String, C412080Fz1> LIZIZ;

    public static String LIZ() {
        return AccountProxyService.userService().getCurUserId();
    }

    public final void LIZJ() {
        Set<Map.Entry<String, ?>> setEntrySet;
        Integer num;
        if (this.LIZIZ.containsKey(LIZ())) {
            return;
        }
        ConcurrentHashMap<String, C412080Fz1> concurrentHashMap = this.LIZIZ;
        String strLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(LIZ());
        C412080Fz1 c412080Fz1 = new C412080Fz1(StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, ?> all = Keva.getRepo(c412080Fz1.LIZ).getAll();
            if (all != null && (setEntrySet = all.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object value = entry.getValue();
                    if ((value instanceof Integer) && (num = (Integer) value) != null) {
                        linkedHashMap.put(entry.getKey(), Integer.valueOf(num.intValue()));
                    }
                }
            }
            c412080Fz1.LIZIZ.putAll(linkedHashMap);
            linkedHashMap.clear();
        }
        concurrentHashMap.put(strLIZ, c412080Fz1);
    }

    public static boolean LIZIZ(C412070Fz0 c412070Fz0) {
        c412070Fz0.getClass();
        return c412070Fz0.LIZIZ.containsKey(LIZ());
    }

    public C412070Fz0(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = repoName;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final void LJ(int i, String str) {
        if (str == null) {
            return;
        }
        LIZJ();
        C412080Fz1 c412080Fz1 = this.LIZIZ.get(LIZ());
        if (c412080Fz1 != null) {
            c412080Fz1.LIZIZ.put(str, Integer.valueOf(i));
            Keva.getRepo(c412080Fz1.LIZ).storeInt(str, i);
        }
    }

    public static int LIZLLL(C412070Fz0 c412070Fz0, String str, int i) {
        C412080Fz1 c412080Fz1 = c412070Fz0.LIZIZ.get(LIZ());
        if (c412080Fz1 != null) {
            if (str == null) {
                str = "";
            }
            Integer num = (Integer) ((LinkedHashMap) c412080Fz1.LIZIZ).get(str);
            if (num != null) {
                return num.intValue();
            }
            return i;
        }
        return i;
    }
}
