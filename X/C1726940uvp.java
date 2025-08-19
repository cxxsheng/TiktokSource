package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivitySwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0uvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726940uvp {
    public static C1726990uvu LIZ;
    public static boolean LIZIZ;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_group_activity_repo");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static void LIZJ() {
        if (!((Boolean) ImGroupActivitySwitchSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        Task.call(new Callable() { // from class: X.0uvr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                try {
                    Keva kevaLIZIZ = C1726940uvp.LIZIZ();
                    if (kevaLIZIZ != null) {
                        string = kevaLIZIZ.getString("im_group_activity_data_key", "");
                    } else {
                        string = null;
                    }
                    C1726940uvp.LIZ = (C1726990uvu) GsonUtil.LJ(C1726990uvu.class, string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.gr.groupactivity.GroupActivityStateSaver$initData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.i("initData error " + e);
                }
                C1726940uvp.LIZIZ = true;
                return Unit.INSTANCE;
            }
        }, ImThreadManager.LJFF());
    }

    public static boolean LIZLLL(String str) {
        if (LIZ(str) != null) {
            return true;
        }
        return false;
    }

    public static C1726920uvn LIZ(String str) {
        Map<String, C1726920uvn> mapLIZ;
        if (str == null) {
            return null;
        }
        if (!LIZIZ) {
            LIZJ();
            return null;
        }
        C1726990uvu c1726990uvu = LIZ;
        if (c1726990uvu == null || (mapLIZ = c1726990uvu.LIZ()) == null) {
            return null;
        }
        return mapLIZ.get(str);
    }

    public static void LJFF(String str) {
        C1726920uvn c1726920uvnLIZ;
        if (str != null && (c1726920uvnLIZ = LIZ(str)) != null && !c1726920uvnLIZ.LJFF()) {
            c1726920uvnLIZ.LJIIJ();
            LJ(str);
        }
    }

    public static void LJ(String str) {
        C1726920uvn c1726920uvnLIZ;
        Map<String, C1726920uvn> mapLIZ;
        if (str != null && LIZ != null && (c1726920uvnLIZ = LIZ(str)) != null) {
            C1726990uvu c1726990uvu = LIZ;
            if (c1726990uvu != null && (mapLIZ = c1726990uvu.LIZ()) != null) {
                mapLIZ.put(str, c1726920uvnLIZ);
            }
            String strLJIIJJI = GsonUtil.LJIIJJI(LIZ);
            Keva kevaLIZIZ = LIZIZ();
            if (kevaLIZIZ != null) {
                kevaLIZIZ.storeString("im_group_activity_data_key", strLJIIJJI);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storeData ");
            sb.append(strLJIIJJI);
            StringBuilderCache.release(sb);
        }
    }
}
