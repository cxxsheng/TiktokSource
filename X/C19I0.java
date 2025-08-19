package X;

import X.C0JLR;
import X.C19IH;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$1;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$2;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$4;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19I0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19I0 implements IMergeMiniGameTTDownloaderIpcService {
    public final Map<String, AdDownloadModel> LIZ = Collections.synchronizedMap(new HashMap());

    public static DownloadShortInfo LIZ(AdIpcDownloadModel adIpcDownloadModel) {
        DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
        if (adIpcDownloadModel != null) {
            downloadShortInfo.currentBytes = adIpcDownloadModel.d;
            downloadShortInfo.failStatus = adIpcDownloadModel.f;
            downloadShortInfo.fileName = adIpcDownloadModel.e;
            downloadShortInfo.id = adIpcDownloadModel.a;
            downloadShortInfo.onlyWifi = adIpcDownloadModel.g;
            downloadShortInfo.status = adIpcDownloadModel.b;
            downloadShortInfo.totalBytes = adIpcDownloadModel.c;
        }
        return downloadShortInfo;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public final void cancel(String str, boolean z) throws JSONException {
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        final JSONObject json = adDownloadModel.toJson();
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$3
            public CallbackRunnable _d_p;
            public final /* synthetic */ C19IH b = null;

            @Override // java.lang.Runnable
            public final void run() {
                C0JLR.LIZ().cancelAdDownload(json, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$3.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str2, AdIpcDownloadModel adIpcDownloadModel) {
                        C19IH c19ih = AdIpcBridge$3.this.b;
                        if (c19ih != null) {
                            if (i == 8) {
                                c19ih.onIpcSuccess();
                            } else {
                                c19ih.onIpcFailure();
                            }
                        }
                    }
                });
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public final void unbind(String str, int i) throws JSONException {
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        this.LIZ.remove(str);
        BdpPool.execute(BdpTask.TaskType.IO, new AdIpcBridge$4(adDownloadModel.toJson(), i, null));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public final void bind(Context context, int i, final DownloadStatusChangeListener downloadStatusChangeListener, final DownloadModel downloadModel) throws JSONException {
        if (!(downloadModel instanceof AdDownloadModel)) {
            return;
        }
        Map<String, AdDownloadModel> mDownloadModelMap = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(mDownloadModelMap, "mDownloadModelMap");
        AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
        mDownloadModelMap.put(adDownloadModel.getDownloadUrl(), downloadModel);
        BdpPool.execute(BdpTask.TaskType.IO, new AdIpcBridge$1(i, new C19IE() { // from class: X.11d7
            @Override // X.C19IE
            public final void onIdle() {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onIdle();
                }
            }

            @Override // X.C19IE
            public final void onDownloadStart() {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onDownloadStart(downloadModel, null);
                }
            }

            @Override // X.C19IE
            public final void LIZIZ(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onIdle();
                }
            }

            @Override // X.C19IE
            public final void LIZJ(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadFailed(C19I0.LIZ(adIpcDownloadModel));
                }
            }

            @Override // X.C19IE
            public final void LIZLLL(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onInstalled(C19I0.LIZ(adIpcDownloadModel));
                }
            }

            @Override // X.C19IE
            public final void LIZ(AdIpcDownloadModel adIpcDownloadModel, int i2) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadActive(C19I0.LIZ(adIpcDownloadModel), i2);
                }
            }

            @Override // X.C19IE
            public final void LJ(AdIpcDownloadModel adIpcDownloadModel, int i2) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadPaused(C19I0.LIZ(adIpcDownloadModel), i2);
                }
            }
        }, null, adDownloadModel.toJson()));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) throws JSONException {
        JSONObject json;
        JSONObject jSONObject;
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        if (downloadEventConfig != null) {
            ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
            builder.setClickButtonTag(downloadEventConfig.getClickButtonTag());
            builder.setClickItemTag(downloadEventConfig.getClickItemTag());
            builder.setClickStartLabel(downloadEventConfig.getClickStartLabel());
            builder.setClickPauseLabel(downloadEventConfig.getClickPauseLabel());
            builder.setClickContinueLabel(downloadEventConfig.getClickContinueLabel());
            builder.setClickInstallLabel(downloadEventConfig.getClickInstallLabel());
            builder.setIsEnableClickEvent(downloadEventConfig.isEnableClickEvent());
            builder.setIsEnableV3Event(downloadEventConfig.isEnableV3Event());
            builder.setExtraEventObject(downloadEventConfig.getExtraEventObject());
            json = builder.build().toJson();
        } else {
            json = null;
        }
        if (downloadController != null) {
            jSONObject = new JSONObject();
            jSONObject.put("tt.ad.key.auto.open", downloadController.getLinkMode());
            jSONObject.put("tt.ad.key.download.mode", downloadController.getDownloadMode());
            jSONObject.put("tt.ad.key.is.enable.back.dialog", downloadController.isEnableBackDialog());
        } else {
            jSONObject = null;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new AdIpcBridge$2(adDownloadModel.toJson(), json, jSONObject, null));
    }
}
