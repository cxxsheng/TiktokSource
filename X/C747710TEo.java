package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.api.VideoSyncApi;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.model.VideoSyncData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747710TEo {
    public final C747750TEs LIZ;
    public VideoSyncData LIZIZ;
    public final VideoSyncApi LIZJ;

    public C747710TEo() {
        C747750TEs c747750TEs = new C747750TEs();
        this.LIZ = c747750TEs;
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        Object objFromJson = null;
        this.LIZJ = (VideoSyncApi) CreativeNetworkFactory.LIZ(strLIZIZ, VideoSyncApi.class, 1321, null);
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LIMIT_APP_GROUPS");
        sb.append(C747750TEs.LIZ());
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        String string = c747750TEs.LIZ.getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() != 0) {
            try {
                objFromJson = gson.fromJson(string, VideoSyncData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid175.dat.rep.vid176", "<i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.LIZIZ = (VideoSyncData) objFromJson;
    }

    public final void LIZ(VideoSyncData videoSyncData) {
        this.LIZIZ = videoSyncData;
        C747750TEs c747750TEs = this.LIZ;
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), videoSyncData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        c747750TEs.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LIMIT_APP_GROUPS");
        sb.append(C747750TEs.LIZ());
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        c747750TEs.LIZ.storeString(key, json);
    }
}
