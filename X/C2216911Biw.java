package X;

import com.dragon.reader.lib.interfaces.IReaderConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Biw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216911Biw {
    public static final C2216971Bj2 LIZLLL = new C2216971Bj2();
    public int LIZ = 1352243609;
    public int LIZIZ = (int) 4294375158L;
    public int LIZJ = 1352243609;

    @JvmStatic
    public static final C2216911Biw LIZ(IReaderConfig iReaderConfig) {
        LIZLLL.getClass();
        int theme = iReaderConfig.getTheme();
        C2216911Biw c2216911Biw = new C2216911Biw();
        c2216911Biw.LIZIZ = iReaderConfig.getBackgroundColor();
        c2216911Biw.LIZ = C2216971Bj2.LIZ(theme);
        c2216911Biw.LIZJ = C2216971Bj2.LIZ(theme);
        return c2216911Biw;
    }
}
