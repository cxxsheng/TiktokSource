package X;

import bolts.Task;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.0pdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523190pdC {
    public static final C1523190pdC LIZ = new C1523190pdC();
    public static Long LIZIZ;

    static {
        Task.callInBackground(new Callable() { // from class: X.0pdH
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1523190pdC c1523190pdC = C1523190pdC.LIZ;
                BulletLogger.INSTANCE.onLog("BulletByteSyncManager： initByteSync", LogLevel.I);
                SyncBiz.Builder builder = new SyncBiz.Builder(39L);
                builder.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0pdG
                    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                    public final void onDataUpdate(ISyncClient.Data data) {
                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BulletByteSyncManager： receive message : ");
                        sb.append(data.data);
                        String str = null;
                        bulletLogger.onLog(StringBuilderCache.release(sb), LogLevel.I);
                        byte[] bArr = data.data;
                        if (bArr != null) {
                            str = new String(bArr, Charsets.UTF_8);
                        }
                        C1523190pdC c1523190pdC2 = C1523190pdC.LIZ;
                        int iOptInt = new JSONObject(str).optInt("sync_type");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("BulletByteSyncManager： dealWithUpdate type : ");
                        sb2.append(iOptInt);
                        bulletLogger.onLog(StringBuilderCache.release(sb2), LogLevel.I);
                        if (iOptInt == 1) {
                            long j = data.LIZJ;
                            Long l = C1523190pdC.LIZIZ;
                            if (l != null && j > l.longValue()) {
                                bulletLogger.onLog("BulletByteSyncManager：checkUpdate", LogLevel.I);
                                IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                                if (iBulletSettingsService != null) {
                                    iBulletSettingsService.checkUpdate();
                                }
                            }
                        }
                    }
                });
                SyncSDK.registerBusiness(builder.build());
                return Unit.INSTANCE;
            }
        });
    }
}
