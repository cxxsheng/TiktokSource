package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$2;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21556319Hq extends AbstractC21556819Hv {
    public static AdDownloadInfo LIZ(AdIpcDownloadModel adIpcDownloadModel) {
        long j = adIpcDownloadModel.d;
        return new AdDownloadInfo(j, Math.max(adIpcDownloadModel.c, Math.max(j, 1L)));
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public final void download(final Context context, String str, final BaseAd baseAd) throws JSONException {
        final JSONObject json;
        final JSONObject jSONObjectLIZ = C21556219Hp.LIZ(baseAd);
        if (baseAd.getDownloadEvent() != null) {
            json = baseAd.getDownloadEvent().toJson();
        } else {
            json = null;
        }
        BdpLogger.d("TTAdUtils", json);
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tt.ad.key.auto.open", baseAd.getAutoOpen());
            jSONObject.put("tt.ad.key.download.mode", baseAd.getDownloadMode());
            jSONObject.put("tt.ad.key.is.enable.back.dialog", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.uti.tta", "budowecon25j", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BdpLogger.d("TTAdUtils", jSONObject);
        Activity activityLIZJ = C21556219Hp.LIZJ(context);
        IPrivacyPermission permissionDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate();
        if (Build.VERSION.SDK_INT < 33 && activityLIZJ != null && !permissionDelegate.hasPermission(activityLIZJ, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
            permissionDelegate.requestPermissions(activityLIZJ, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sto.ad"), linkedHashSet, new AbsPermitListener(this, jSONObjectLIZ, json, jSONObject, baseAd, context) { // from class: X.19Hs
                public final /* synthetic */ JSONObject LIZ;
                public final /* synthetic */ JSONObject LIZIZ;
                public final /* synthetic */ JSONObject LIZJ;
                public final /* synthetic */ BaseAd LIZLLL;
                public final /* synthetic */ Context LJ;

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onDenied(List<PermitResult> list) {
                }

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onGranted() {
                    BdpPool.execute(BdpTask.TaskType.IO, new AdIpcBridge$2(this.LIZ, this.LIZIZ, this.LIZJ, new C21479618v1(this.LIZLLL, this.LJ)));
                }

                {
                    this.LIZ = jSONObjectLIZ;
                    this.LIZIZ = json;
                    this.LIZJ = jSONObject;
                    this.LIZLLL = baseAd;
                    this.LJ = context;
                }
            });
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new AdIpcBridge$2(jSONObjectLIZ, json, jSONObject, new C21479618v1(baseAd, context)));
    }
}
