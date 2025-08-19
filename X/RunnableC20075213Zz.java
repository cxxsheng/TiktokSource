package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class RunnableC20075213Zz implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        HashMap<String, JSONObject> mapLIZ;
        Boolean bool;
        C20075313a0 c20075313a0 = (C20075313a0) C20077913aQ.LIZ();
        for (String str : c20075313a0.LJ.keySet()) {
            ISimAntiLostService iSimAntiLostServiceLIZIZ = c20075313a0.LIZIZ(str);
            if (iSimAntiLostServiceLIZIZ != null || (PlayerSettingCenter.INSTANCE.getEnableAntiLostWriteLast() && (iSimAntiLostServiceLIZIZ = c20075313a0.LJFF(str)) != null)) {
                if (iSimAntiLostServiceLIZIZ.LIZIZ(ISimAntiLostService.Status.VALID_STATUS) && (mapLIZ = c20075313a0.LIZ(str)) != null && !mapLIZ.isEmpty()) {
                    for (String str2 : mapLIZ.keySet()) {
                        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
                        if (playerSettingCenter.getEnableAntiLostWriteLast() || !ISimConvergeService.EventName.VIDEO_REQUEST.name().equals(str2)) {
                            JSONObject jSONObject = mapLIZ.get(str2);
                            if (jSONObject != null && jSONObject.length() != 0) {
                                new StringBuilder();
                                String strC = O.C(str, "_", str2);
                                if (TextUtils.isEmpty(strC) || !c20075313a0.LJFF.containsKey(strC) || (bool = c20075313a0.LJFF.get(strC)) == null || !bool.booleanValue()) {
                                    if (!TextUtils.isEmpty(strC)) {
                                        c20075313a0.LJFF.put(strC, Boolean.TRUE);
                                    }
                                    if (playerSettingCenter.getAddSaveTag()) {
                                        try {
                                            jSONObject.put("isSaveTag", ProfileManager.VERSION);
                                            iSimAntiLostServiceLIZIZ.LIZ(str, str2, jSONObject);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim46", "salefove", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } else {
                                        iSimAntiLostServiceLIZIZ.LIZ(str, str2, jSONObject);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
