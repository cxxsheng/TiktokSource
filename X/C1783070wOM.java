package X;

import android.media.MediaMetadataRetriever;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditor;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;

/* renamed from: X.0wOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783070wOM {
    public final String LIZ;
    public final SparseArray<BdpGameVideoEditor> LIZIZ = new SparseArray<>();

    public C1783070wOM() {
        String path = MglStorageUtils.getExtCacheDir(HostAppInfoUtil.getHostApplication(), "VideoEdit").getPath();
        this.LIZ = path;
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static int LIZ(String str) throws IllegalArgumentException {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.med.im.med53", "gmeddu", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("MediaEditImpl", "", e);
            return 0;
        }
    }
}
