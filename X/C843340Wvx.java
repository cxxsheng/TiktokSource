package X;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Wvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843340Wvx {
    public static volatile C843340Wvx LIZJ;
    public static volatile SparseArray<String> LIZLLL = new SparseArray<>();
    public static volatile Map<String, Integer> LJ;
    public final SparseArray<Typeface> LIZ = new SparseArray<>();
    public final Map<String, String> LIZIZ = new HashMap();

    static {
        LIZLLL.put(1, "regular");
        LIZLLL.put(2, "bold");
        LIZLLL.put(3, "boldItalic");
        LIZLLL.put(4, "italic");
        LIZLLL.put(5, "light");
        LIZLLL.put(6, "lightItalic");
        LIZLLL.put(7, "medium");
        LIZLLL.put(8, "mediumItalic");
        LJ = new HashMap();
        LJ.put("regular", 1);
        LJ.put("bold", 2);
        LJ.put("boldItalic", 3);
        LJ.put("italic", 4);
        LJ.put("light", 5);
        LJ.put("lightItalic", 6);
        LJ.put("medium", 7);
        LJ.put("mediumItalic", 8);
    }
}
