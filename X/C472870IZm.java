package X;

import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import org.json.JSONObject;

/* renamed from: X.0IZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472870IZm implements BdpCloudSyncService {
    @Override // com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService
    public final JSONObject getUpdateRecord() {
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getUpdateRecord();
        }
        return null;
    }
}
