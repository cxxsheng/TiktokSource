package X;

import android.content.Context;
import com.bytedance.android.livelinksdk.model.Config;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0Owd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639920Owd {
    public final String LIZ;
    public String LIZIZ;
    public Config.MixStreamType LIZJ;
    public final Context LIZLLL;
    public final WeakReference<LiveCore> LJ;
    public final int LJFF;
    public final int LJI;
    public boolean LJII;
    public final C640570Oxg LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final JSONObject LJIIJJI;

    public final LiveCore LIZ() {
        return this.LJ.get();
    }

    public final void LIZIZ() {
        List<String> urls;
        if (LIZ() != null && (urls = LIZ().getUrls()) != null && urls.size() >= 1) {
            this.LIZIZ = urls.get(0);
        }
    }

    public C639920Owd(LiveCore liveCore) {
        this.LJFF = 2;
        this.LJI = 44100;
        this.LJIIIIZZ = liveCore.getBuilder().getInteract();
        LiveCore.Builder builder = liveCore.getBuilder();
        this.LJ = new WeakReference<>(liveCore);
        this.LIZLLL = builder.getContext();
        this.LJFF = builder.getAudioChannel();
        this.LJI = builder.getAudioSampleHZ();
        this.LJIIJJI = builder.getDumpFrameParams();
        this.LIZ = liveCore.getBuilder().getStreamId();
        this.LIZIZ = "";
        LIZIZ();
    }
}
