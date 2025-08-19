package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.0cpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031260cpl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String str, String str2) {
        if (!ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            return;
        }
        C1289540jYL c1289540jYL = new C1289540jYL();
        if (str == null) {
            str = "";
        }
        c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, str);
        c1289540jYL.LIZ(Integer.valueOf(i), "stage");
        c1289540jYL.LIZ(Long.valueOf(j), "duration");
        if (str2 != null) {
            c1289540jYL.LIZIZ(MiPushCommandMessage.KEY_REASON, str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_hprof_dump", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofStageReporter", "com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofStageReporter", "report", "(Ljava/lang/String;IJLjava/lang/String;)V", "0");
    }
}
