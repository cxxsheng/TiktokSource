package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1BFM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BFM {
    public static WeakReference<Activity> LIZLLL;
    public static Integer LJ;
    public static boolean LJFF;
    public static final TransmitHandler LJII;
    public static boolean LJIIIIZZ;
    public static final List<InterfaceC2206161BFz> LIZ = new ArrayList();
    public static final List<C1BFI> LIZIZ = new ArrayList();
    public static boolean LIZJ = true;
    public static final long LJI = 16;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SightGlobal_<clinit>_mainHandler");
        LJII = transmitHandler;
    }

    public static void LIZ(C1BFI c1bfi) {
        if (c1bfi != null) {
            ArrayList arrayList = (ArrayList) LIZIZ;
            if (!arrayList.contains(c1bfi)) {
                arrayList.add(c1bfi);
            }
        }
    }

    public static int LIZIZ(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                defaultDisplay.getRealMetrics(displayMetrics);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sight.SightGlobal", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
                defaultDisplay.getMetrics(displayMetrics);
            }
            return displayMetrics.heightPixels;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public static void LIZJ(boolean z) {
        if (LIZJ == z) {
            return;
        }
        LIZJ = z;
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((C1BFI) it.next()).LIZ(LIZJ);
        }
    }
}
