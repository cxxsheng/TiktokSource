package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814480xD1 {
    public static final C1814480xD1 LIZ = new C1814480xD1();
    public static final Map<String, C1814490xD2> LIZIZ = new LinkedHashMap();

    public static void LIZJ(String str) {
        if (str == null) {
            return;
        }
        ((LinkedHashMap) LIZIZ).get(str);
    }

    public static void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        ((LinkedHashMap) LIZIZ).get(str);
    }

    public final synchronized void LJ(String str) {
        if (str == null) {
            return;
        }
        Map<String, C1814490xD2> map = LIZIZ;
        if (((C1814490xD2) ((LinkedHashMap) map).get(str)) != null) {
            return;
        }
        map.put(str, new C1814490xD2(str));
    }

    public final void LIZ(String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str == null) {
            return;
        }
        LJ(str);
        C1814490xD2 c1814490xD2 = (C1814490xD2) ((LinkedHashMap) LIZIZ).get(str);
        if (c1814490xD2 != null) {
            c1814490xD2.LIZIZ = true;
            C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClickAcceptJoinRoom enterFrom->");
            sb.append(enterFrom);
            String strRelease = StringBuilderCache.release(sb);
            c1814500xD3.getClass();
            c1814500xD3.LIZ.LJ("", "RoomSecurityModel", strRelease);
        }
    }

    public final void LIZIZ(String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str == null) {
            return;
        }
        LJ(str);
        C1814490xD2 c1814490xD2 = (C1814490xD2) ((LinkedHashMap) LIZIZ).get(str);
        if (c1814490xD2 != null) {
            c1814490xD2.LIZ = true;
            C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClickAcceptJoinRoom enterFrom->");
            sb.append(enterFrom);
            String strRelease = StringBuilderCache.release(sb);
            c1814500xD3.getClass();
            c1814500xD3.LIZ.LJ("", "RoomSecurityModel", strRelease);
        }
    }
}
