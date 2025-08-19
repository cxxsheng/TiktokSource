package X;

import com.byted.mgl.merge.service.api.platform.IGamePrefetchService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.minigame.merge.miniapp.prefetch.PrefetchDetail;
import java.io.File;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JTB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTB implements IGamePrefetchService {
    @Override // com.byted.mgl.merge.service.api.platform.IGamePrefetchService
    public final byte[] tryPrefetchResult(String appId, String url) {
        BdpDownloadResponse bdpDownloadResponse;
        File targetFile;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId == null) {
            return null;
        }
        PreTTRequestManager.LIZ.getClass();
        C0JTC c0jtcLJI = PreTTRequestManager.LJI(appContextByAppId, url);
        if (c0jtcLJI.LIZ != PrefetchDetail.PREFETCH_SUCCESS || (bdpDownloadResponse = c0jtcLJI.LIZLLL) == null || (targetFile = bdpDownloadResponse.getTargetFile()) == null || !targetFile.exists()) {
            return null;
        }
        return FilesKt__FileReadWriteKt.readBytes(targetFile);
    }
}
