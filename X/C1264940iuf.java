package X;

import com.bytedance.crash.CrashType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0iuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264940iuf {
    public static InterfaceC1264960iuh LIZ;
    public static final HashMap<String, C1264950iug> LIZIZ = new HashMap<>();

    public static void LIZIZ() {
        if (LIZJ()) {
            LIZ.flush();
        }
    }

    public static boolean LIZJ() {
        InterfaceC1264960iuh interfaceC1264960iuh = LIZ;
        if (interfaceC1264960iuh != null && interfaceC1264960iuh.isInit()) {
            return true;
        }
        return false;
    }

    public static List<String> LIZ(long j, String str) {
        if (LIZJ()) {
            return LIZ.LIZ(j, str);
        }
        return null;
    }

    public static void LIZLLL(String str, long j, long j2, CrashType crashType) {
        HashMap<String, C1264950iug> map = LIZIZ;
        synchronized (map) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(j);
            C1264950iug c1264950iug = map.get(StringBuilderCache.release(sb));
            if (c1264950iug == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(j);
                map.put(StringBuilderCache.release(sb2), new C1264950iug(j2, crashType, str));
            } else {
                ((ArrayList) c1264950iug.LIZIZ).add(Long.valueOf(j2));
                if (crashType == CrashType.LAUNCH) {
                    c1264950iug.LIZJ = true;
                }
            }
        }
    }
}
