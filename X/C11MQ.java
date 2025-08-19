package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11MQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11MQ extends C11MR {
    public final JSONObject a;
    public boolean b;
    public boolean c;
    public boolean d;

    public C11MQ(JSONObject reportParams) {
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        this.a = reportParams;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws JSONException {
        if (!this.c) {
            LIZ(1);
            C11MW.LIZ("onDownloadFinished");
            this.c = true;
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        int i;
        IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
        if (iGameCPBridge != null) {
            if (downloadShortInfo != null) {
                i = downloadShortInfo.status;
            } else {
                i = 5;
            }
            iGameCPBridge.LJI(downloadShortInfo, i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws JSONException {
        if (!this.d) {
            LIZ(2);
            C11MW.LIZ("onInstalled");
            this.d = true;
        }
    }

    public final void LIZ(int i) throws JSONException {
        try {
            if (GameCenterBase.LJIIIIZZ().LJI != null) {
                IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
                JSONObject jSONObject = this.a;
                jSONObject.putOpt("status", Integer.valueOf(i));
                iGameCPBridge.updateDownloadStatus(jSONObject);
                return;
            }
            C11MW.LIZ("reportDownloadStatusListener is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ord20", "rdowsta", "java/lang/Exception", ProfileManager.VERSION);
            C11MW.LIZ("reportDownloadStatus exception = " + e);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
        if (iGameCPBridge != null) {
            iGameCPBridge.LJIILLIIL(downloadShortInfo);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        int i2;
        IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
        if (iGameCPBridge != null) {
            if (downloadShortInfo != null) {
                i2 = downloadShortInfo.status;
            } else {
                i2 = 2;
            }
            iGameCPBridge.LJI(downloadShortInfo, i2);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) throws JSONException {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        if (!this.b) {
            LIZ(0);
            C11MW.LIZ("onDownloadStart");
            this.b = true;
        }
    }
}
