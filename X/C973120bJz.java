package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.gateway.ColdLaunchLandingTabMonitorData;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973120bJz {
    public static boolean LIZ;

    public static void LIZJ() {
        if (LIZ) {
            return;
        }
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL != null && !iRouteMonitorApiLJJJJLL.isColdBoot()) {
            C1BN2.LIZIZ.LIZLLL("TabColdLandingErrorMonitor", "skip triggerVerify: isColdBoot");
            return;
        }
        LIZ = true;
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC973140bK1 interfaceC973140bK1 = (InterfaceC973140bK1) C788130Up6.LJFF(InterfaceC973140bK1.class, mainActivityLifecycleOwner);
            if (interfaceC973140bK1 != null) {
                interfaceC973140bK1.BL(new C973130bK0());
            }
        }
    }

    public static void LIZIZ(List list) {
        String s;
        Keva keva = C2208331BOi.LIZ;
        try {
            GsonUtil.LIZ.getClass();
            s = GsonUtil.LIZIZ(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gateway.TabColdLandingErrorMonitor", "saveColdLandingTabInfoList", "java/lang/Throwable", ProfileManager.VERSION);
            s = "";
        }
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            C2208331BOi.LIZ.storeString("key_cold_landing_tab_info_list", s);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.tab.dat.hom15", "saveColdLandingTabInfoList", "java/lang/Throwable", ProfileManager.VERSION);
            C806920VeJ.LIZIZ.LIZIZ("HomeTabDataStore", "saveColdLandingTabInfoList error", th2);
        }
    }

    public static List LIZ(int i, List list) {
        float fLIZLLL = C1312880k9z.LIZIZ.LIZLLL() / 3600000.0f;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : list) {
            if (z) {
                arrayList.add(obj);
            } else if (fLIZLLL - (((ColdLaunchLandingTabMonitorData) obj).getRecordTimeS() / 3600.0f) <= i) {
                arrayList.add(obj);
                z = true;
            }
        }
        return arrayList;
    }
}
