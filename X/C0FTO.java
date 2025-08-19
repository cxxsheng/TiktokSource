package X;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.graphics.Insets;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS481S0200000_8;

/* renamed from: X.0FTO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTO {
    public static final C0FTR LIZIZ(Insets insets) {
        return new C0FTR(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static final C0FTP LIZ(C0F5S c0f5s) {
        C0FTT c0ftt;
        c0f5s.LJIILJJIL(-282936756);
        c0f5s.LJIILJJIL(-1366542614);
        View view = (View) c0f5s.LJIILLIIL(AndroidCompositionLocals_androidKt.LJFF);
        WeakHashMap<View, C0FTT> weakHashMap = C0FTT.LJIJJ;
        synchronized (weakHashMap) {
            C0FTT c0ftt2 = weakHashMap.get(view);
            if (c0ftt2 == null) {
                c0ftt2 = new C0FTT(view);
                weakHashMap.put(view, c0ftt2);
            }
            c0ftt = c0ftt2;
        }
        C385290Ewu.LIZIZ(c0ftt, new ALambdaS481S0200000_8(c0ftt, view, 16), c0f5s);
        c0f5s.LJJIJIIJI();
        C0FTP c0ftp = c0ftt.LJI;
        c0f5s.LJJIJIIJI();
        return c0ftp;
    }
}
