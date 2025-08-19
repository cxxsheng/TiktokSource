package X;

import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;

/* renamed from: X.0haU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213990haU implements C1HOB {
    public static final C1213990haU LIZ = new C1213990haU();
    public static boolean LIZIZ;

    @Override // X.C1HOB
    public final void onShow() {
        LIZIZ = true;
    }

    @Override // X.C1HOB
    public final void onDismiss() {
        LIZIZ = false;
        String first = C781560UeV.LIZ.getFirst();
        String strLIZJ = C781560UeV.LIZJ(C781560UeV.LIZ.getFirst());
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ss_path", strLIZJ);
        C781560UeV.LIZ = TuplesKt.to(first, linkedHashMap);
        ScreenshotBitmapEditor.INSTANCE.release();
        EcomScreenshotPanelEditor.LIZIZ();
        C1213780ha9.LJIILJJIL.getClass();
        C1213780ha9.LJIIZILJ = null;
    }
}
