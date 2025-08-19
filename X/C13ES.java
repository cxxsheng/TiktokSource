package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ES, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ES implements InterfaceC19936012sd {
    public static final C13ES a = new C13ES();
    public static boolean b;
    public static int c;
    public static boolean d;

    public static boolean LIZ() {
        if (!b && !d && c < C13EU.LIZJ && !LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivity).fl1("USER") == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZJ() {
        if (LIZIZ()) {
            return;
        }
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_my_tab_preload");
        if (service != null) {
            service.LIZLLL("callPreloadEnvDelay", null);
        }
        Task.delay(C13EU.LIZ).continueWith(new C13ER(1));
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && !AppMonitor.INSTANCE.isAppBackground()) {
            if (LIZ()) {
                Task.delay(C13EU.LIZ).continueWith(new C13ER(3));
            } else {
                SmartServiceManager.Companion.instance().LIZLLL("app_background", this);
            }
        }
    }
}
