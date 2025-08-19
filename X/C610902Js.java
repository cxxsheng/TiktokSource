package X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.02Js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C610902Js {
    public static final HashMap<String, HashMap<String, Object>> LIZ = new HashMap<>();
    public static final HashMap<String, List<String>> LIZIZ = new HashMap<>();
    public static final HashSet<String> LIZJ = new HashSet<>();
    public static volatile boolean LIZLLL = false;

    public static List<String> LIZ(String str) {
        if (!LIZLLL) {
            synchronized (C610902Js.class) {
                if (!LIZLLL) {
                    LIZLLL = true;
                }
            }
        }
        return LIZIZ.get(str);
    }

    public static HashMap<String, Object> LIZIZ(String str) {
        if (!LIZLLL) {
            synchronized (C610902Js.class) {
                if (!LIZLLL) {
                    LIZLLL = true;
                }
            }
        }
        return LIZ.get(str);
    }

    public static boolean LIZJ(String str) {
        if (!LIZLLL) {
            synchronized (C610902Js.class) {
                if (!LIZLLL) {
                    LIZLLL = true;
                }
            }
        }
        return LIZJ.contains(str);
    }
}
