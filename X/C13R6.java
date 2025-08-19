package X;

import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Map;

/* renamed from: X.13R6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13R6 implements C13RB {
    public C20042513Nk LIZ;
    public C13OG LIZIZ;
    public VideoModel LIZJ;
    public Resolution LIZLLL;
    public Map<Integer, String> LJ;
    public final /* synthetic */ SimVideoUrlModel LJFF;
    public final /* synthetic */ InterfaceC20047513Pi LJI;
    public final /* synthetic */ IVideoModel LJII;
    public final /* synthetic */ String LJIIIIZZ;
    public final /* synthetic */ EnginePreloader LJIIIZ;

    public C13R6(EnginePreloader enginePreloader, SimVideoUrlModel simVideoUrlModel, InterfaceC20047513Pi interfaceC20047513Pi, IVideoModel iVideoModel, String str) {
        this.LJIIIZ = enginePreloader;
        this.LJFF = simVideoUrlModel;
        this.LJI = interfaceC20047513Pi;
        this.LJII = iVideoModel;
        this.LJIIIIZZ = str;
    }
}
