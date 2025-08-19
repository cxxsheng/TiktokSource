package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.text.Charsets;

/* renamed from: X.0fvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150040fvL implements OnDataUpdateListener {
    public static final C1150040fvL a = new C1150040fvL();

    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
    public final void onDataUpdate(ISyncClient.Data data) {
        boolean z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("newpendant", "syncBiz: 收到推送");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteSync data = ");
        if (data.data != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        CrashlyticsWrapper.log("PendantStateSync", StringBuilderCache.release(sb));
        byte[] bArr = data.data;
        if (bArr != null) {
            try {
                PendantSyncData pendantSyncData = (PendantSyncData) C09E0.LIZ().fromJson(new String(bArr, Charsets.UTF_8), PendantSyncData.class);
                if (pendantSyncData == null) {
                    campaignLogger.d("newpendant", "syncBiz: 收到推送， 推送数据为空");
                    CrashlyticsWrapper.log("Byte", "handleByteSyncMessage: notice is null");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syncBiz: 收到推送， 推送数据： data = ");
                sb2.append(pendantSyncData);
                campaignLogger.d("newpendant", StringBuilderCache.release(sb2));
                C1117450f4m.LIZ(pendantSyncData);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.sy.PendantStateSync$Companion$syncBiz$1", "odu", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "newpendant");
                CrashlyticsWrapper.logException(th);
            }
        }
    }
}
