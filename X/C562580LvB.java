package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSettingV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0LvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562580LvB {
    @JvmStatic
    public static void LIZ(int i, int i2, int i3, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        try {
            IMDBReconstructSettingV2 iMDBReconstructSettingV2 = IMDBReconstructSettingV2.INSTANCE;
            boolean zIgnoreIntervalToRepairDB = iMDBReconstructSettingV2.ignoreIntervalToRepairDB();
            boolean zCleanDiskAndRestartApp = iMDBReconstructSettingV2.cleanDiskAndRestartApp();
            jSONObject2.putOpt("ignore_interval", Boolean.valueOf(zIgnoreIntervalToRepairDB));
            jSONObject2.putOpt("clean_disk_and_restart_app", Boolean.valueOf(zCleanDiskAndRestartApp));
            jSONObject2.putOpt("repair_activity_version", 2);
            jSONObject2.put("action", i).put("when", i2).put("status", i3);
            IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairPageV2 action=" + i + " whenDo=" + i2 + " status=" + i3 + " ignoreInterval=" + zIgnoreIntervalToRepairDB + " restart=" + zCleanDiskAndRestartApp, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd15", "lact", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_msg_db_reconstruct", jSONObject2, "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2", "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$Companion", "logAction", "(IIILorg/json/JSONObject;)V", "0");
    }
}
