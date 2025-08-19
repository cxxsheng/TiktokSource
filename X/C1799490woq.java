package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridge;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;

/* renamed from: X.0woq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799490woq implements InterfaceC1793700wfV {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C1799540wov LIZIZ;

    public final void LIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clip success, outputPath: ");
        sb.append(str);
        sb.append(", time cost: ");
        sb.append(jCurrentTimeMillis - this.LIZ);
        sb.append(" ms");
        BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb));
        this.LIZIZ.getClass();
        HashMap map = new HashMap();
        map.put("state", "clip_video");
        C1799500wor c1799500wor = C1799500wor.LIZJ;
        map.put("errCode", 0);
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, c1799500wor.LIZIZ);
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    public C1799490woq(C1799540wov c1799540wov, long j) {
        this.LIZIZ = c1799540wov;
        this.LIZ = j;
    }
}
