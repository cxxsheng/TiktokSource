package X;

import android.text.TextUtils;
import android.util.Printer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486780IwD {
    public static volatile boolean LIZIZ;
    public static Printer LIZJ;
    public static final CopyOnWriteArrayList<Printer> LIZ = new CopyOnWriteArrayList<>();
    public static final C486770IwC LIZLLL = new Printer() { // from class: X.0IwC
        @Override // android.util.Printer
        public final void println(String x) {
            Printer printer;
            Intrinsics.checkNotNullParameter(x, "x");
            if (TextUtils.isEmpty(x)) {
                return;
            }
            try {
                Iterator<Printer> it = C486780IwD.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().println(x);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mon.MainMessageLoggerManager$sPrinter$1", "println", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("MainMessageLoggerManager", e);
            }
            if (!Intrinsics.areEqual(C486780IwD.LIZJ, this) && (printer = C486780IwD.LIZJ) != null) {
                printer.println(x);
            }
        }
    };
}
