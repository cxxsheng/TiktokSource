package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.abrmodule.ABRResult;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.ss.ttm.player.ABRStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0IKM, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IKM extends ABRStrategy {
    public final WeakReference<C468760IJr> LIZ;

    public C0IKM(C468760IJr c468760IJr) {
        this.LIZ = new WeakReference<>(c468760IJr);
    }

    @Override // com.ss.ttm.player.ABRStrategy
    public final String probeBitrate(String str) {
        DefaultABRModule defaultABRModule;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr != null && (defaultABRModule = c468760IJr.Pb) != null) {
            String predictByJsonParams = defaultABRModule.getPredictByJsonParams(str);
            if (!TextUtils.isEmpty(predictByJsonParams) && TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJFF = AbstractC468780IJt.LJFF(c468760IJr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ABR] predict next segment result:");
                sb.append(predictByJsonParams);
                sb.append(", this:");
                sb.append(c468760IJr);
                TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb));
            }
            return predictByJsonParams;
        }
        return null;
    }

    @Override // com.ss.ttm.player.ABRStrategy
    public final int probeBitrate(int i) {
        DefaultABRModule defaultABRModule;
        ABRResult predict;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr != null && (defaultABRModule = c468760IJr.Pb) != null && (predict = defaultABRModule.getPredict()) != null && predict.size() > 0) {
            int bitrate = (int) predict.get(0).getBitrate();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJFF = AbstractC468780IJt.LJFF(c468760IJr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ABR] predict next segment bitrate:");
                sb.append(bitrate);
                sb.append("bps, this:");
                sb.append(c468760IJr);
                TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb));
            }
            return bitrate;
        }
        return -1;
    }
}
