package X;

import Y.ARunnableS371S0100000_35;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.bytedance.grecorder.muxer.AndroidMP4Muxer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import java.util.HashMap;

/* renamed from: X.0wos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799510wos implements IRecorderListener {
    public final /* synthetic */ C1799540wov LIZ;

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onResume() {
        BdpLogger.d("JavaGameRecorder", "onResume");
        HashMap map = new HashMap();
        map.put("state", "resume");
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onStart() {
        BdpLogger.d("JavaGameRecorder", "onStart");
        HashMap map = new HashMap();
        map.put("state", "start");
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onStop() {
        long videoPresentationTimeMs;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop - total duration: ");
        AndroidMP4Muxer androidMP4Muxer = this.LIZ.LIZIZ;
        if (androidMP4Muxer == null) {
            BdpLogger.e("JavaGameRecorder", "mMuxer is null");
            videoPresentationTimeMs = 0;
        } else {
            videoPresentationTimeMs = androidMP4Muxer.getVideoPresentationTimeMs();
        }
        sb.append(videoPresentationTimeMs / 1000.0f);
        sb.append(" s");
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("JavaGameRecorder", objArr);
        HashMap map = new HashMap();
        map.put("state", "stop");
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    public C1799510wos(C1799540wov c1799540wov) {
        this.LIZ = c1799540wov;
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onError(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recorder error - code: ");
        sb.append(i);
        sb.append(", msg: ");
        sb.append(str);
        BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb));
        if (i != 8 && i != 999) {
            UcMonitor.LIZIZ(this.LIZ.LJIJ.getAppInfo(), "GameRecorderFailed", null, null, null);
            C1799540wov c1799540wov = this.LIZ;
            C1799500wor c1799500wor = C1799500wor.LJIIL;
            c1799500wor.LIZIZ = str;
            c1799540wov.getClass();
            C1799540wov.LIZ(c1799500wor);
            return;
        }
        C1799540wov c1799540wov2 = this.LIZ;
        if (!c1799540wov2.LJIIIIZZ) {
            c1799540wov2.LJIIIIZZ = true;
            c1799540wov2.LJIILL.postDelayed(new ARunnableS371S0100000_35(this, 21), 100L);
            return;
        }
        c1799540wov2.LJII = c1799540wov2.LIZLLL.isStarted();
        if (this.LIZ.LJII) {
            return;
        }
        BdpLogger.e("JavaGameRecorder", "start record failed");
        UcMonitor.LIZIZ(this.LIZ.LJIJ.getAppInfo(), "GameRecorderStartFailed", null, null, null);
        C1799540wov c1799540wov3 = this.LIZ;
        C1799500wor c1799500wor2 = C1799500wor.LJI;
        c1799540wov3.getClass();
        C1799540wov.LIZ(c1799500wor2);
    }
}
