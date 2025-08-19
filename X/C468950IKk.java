package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.cacheModule.CacheModule;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C468950IKk {
    public static final String LIZ = C468950IKk.class.getSimpleName();
    public static boolean LIZIZ = false;

    public static void LIZ(MediaPlayer mediaPlayer) {
        int i = DataLoaderHelper.LJJLIL;
        int iLJJJJ = C0IQ1.LIZ.LJJJJ(9016);
        String str = LIZ;
        if (iLJJJJ == 0) {
            LIZIZ = false;
            TTVideoEngineLog.i(str, "tryRegisterHlsProxyHandle, dataloader hlsproxy disabled:");
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRegisterHlsProxyHandle, player type:");
            sb.append(mediaPlayer.getPlayerType());
            TTVideoEngineLog.i(str, StringBuilderCache.release(sb));
        }
        if (!LIZIZ && mediaPlayer.getPlayerType() == 1) {
            long hlsProxyProtocol = CacheModule.getHlsProxyProtocol();
            if (hlsProxyProtocol != -1) {
                mediaPlayer.setLongOption(502, hlsProxyProtocol);
                LIZIZ = true;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get HlsProxyHandle: ");
                sb2.append(hlsProxyProtocol);
                TTVideoEngineLog.i(str, StringBuilderCache.release(sb2));
            }
        }
    }
}
