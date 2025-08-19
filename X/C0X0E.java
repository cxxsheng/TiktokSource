package X;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0X0E, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0E {
    public static volatile C0X0E LIZJ;
    public static volatile SparseArray<String> LIZLLL = new SparseArray<>();
    public static volatile Map<String, Integer> LJ;
    public final SparseArray<Typeface> LIZ = new SparseArray<>();
    public final Map<String, String> LIZIZ = new HashMap();

    static {
        LIZLLL.put(1, FontName.REGULAR);
        LIZLLL.put(2, FontName.BOLD);
        LIZLLL.put(3, "boldItalic");
        LIZLLL.put(4, "italic");
        LIZLLL.put(5, "light");
        LIZLLL.put(6, "lightItalic");
        LIZLLL.put(7, FontName.MEDIUM);
        LIZLLL.put(8, "mediumItalic");
        LJ = new HashMap();
        LJ.put(FontName.REGULAR, 1);
        LJ.put(FontName.BOLD, 2);
        LJ.put("boldItalic", 3);
        LJ.put("italic", 4);
        LJ.put("light", 5);
        LJ.put("lightItalic", 6);
        LJ.put(FontName.MEDIUM, 7);
        LJ.put("mediumItalic", 8);
    }
}
