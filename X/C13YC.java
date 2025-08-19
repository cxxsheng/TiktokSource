package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.UnknownError;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.List;

/* renamed from: X.13YC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PrepareData a;
    public final /* synthetic */ SimPlayer b;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        try {
            Session session = this.b.LJIIL;
            if (session == null) {
                str = "";
            } else {
                str = session.sourceId;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source_id:");
            sb.append(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current_video_width:");
            sb2.append(this.a.LJJJJZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("current_video_height:");
            sb3.append(this.a.LJJJJZI);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("uri:");
            sb4.append(this.a.LJJ);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("url:");
            sb5.append(this.a.LJJIIJZLJL.LIZ);
            SimRadar.keyScan("SimPlayer", "prepareInfo", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5));
            List<SimBitRate> bitRate = this.b.LIZLLL.getBitRate();
            StringBuilder sb6 = new StringBuilder("[");
            for (int i = 0; i < bitRate.size(); i++) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("");
                sb7.append(bitRate.get(i).getUrlKey());
                sb7.append(";");
                sb6.append(StringBuilderCache.release(sb7));
            }
            sb6.append("]");
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("source_id:");
            sb8.append(str);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("size:");
            sb9.append(bitRate.size());
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("all_video_info:");
            sb10.append((Object) sb6);
            SimRadar.keyScan("SimPlayer", "resolutionInfo", StringBuilderCache.release(sb8), StringBuilderCache.release(sb9), StringBuilderCache.release(sb10));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.SimPlayer$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan("SimPlayer", "prepareInfo", new UnknownError(e), new Object[0]);
        }
    }

    public C13YC(SimPlayer simPlayer, PrepareData prepareData) {
        this.b = simPlayer;
        this.a = prepareData;
    }
}
