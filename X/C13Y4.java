package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.radar.RadarException;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Y4, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13Y4 implements C13Y2 {
    public final C13Y1 LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public String LIZLLL;

    @Override // X.C13Y2
    public void LIZ(String str) {
    }

    @Override // X.C13Y2
    public void LIZIZ(boolean z) {
    }

    @Override // X.C13Y2
    public void LIZJ() {
    }

    @Override // X.C13Y2
    public void LIZLLL() {
    }

    @Override // X.C13Y2
    public void LJFF() {
    }

    @Override // X.C13Y2
    public void LJI() {
    }

    @Override // X.C13Y2
    public void LJII() {
    }

    @Override // X.C13Y2
    public void LJIIIIZZ() {
    }

    @Override // X.C13Y2
    public void LJIIIZ() {
    }

    @Override // X.C13Y2
    public void hideCover() {
    }

    @Override // X.C13Y2
    public void onRenderFirstFrame() {
    }

    @Override // X.C13Y2
    public void showCover() {
    }

    public C13Y4(C13Y1 playEvent) {
        Intrinsics.checkNotNullParameter(playEvent, "playEvent");
        this.LIZ = playEvent;
        this.LIZIZ = TimeUnit.SECONDS.toMillis(1L);
        this.LIZJ = playEvent.LIZ;
        this.LIZLLL = "";
    }

    public final void LJIIJJI(String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (C13Y0.LIZ(tag) > C13Y0.LIZ(this.LIZLLL)) {
            this.LIZLLL = tag;
            this.LIZ.LJIIJ(tag);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postTag:[");
            sb.append(tag);
            sb.append(',');
            sb.append(str);
            sb.append(']');
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
            if (iRadarTransmitterLJIIIIZZ != null) {
                iRadarTransmitterLJIIIIZZ.tag(tag);
            }
        }
    }

    public static void LJIIJ(String analyzerName, RadarException radarException, Object... extra) {
        Intrinsics.checkNotNullParameter(analyzerName, "analyzerName");
        Intrinsics.checkNotNullParameter(radarException, "radarException");
        Intrinsics.checkNotNullParameter(extra, "extra");
        SimRadar.errorScan("Analyzer", analyzerName, radarException, Arrays.copyOf(extra, extra.length));
    }
}
