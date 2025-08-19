package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;

/* renamed from: X.0IKR, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IKR extends C0IKU {
    public int LJ;
    public String LJFF;
    public String LJI;
    public IVideoModel LJII;
    public VideoInfo LJIIIIZZ;
    public HashMap<String, Resolution> LJIIIZ;
    public final HashMap<String, String> LJIIJ = new HashMap<>();

    @Override // X.C0IKU, X.InterfaceC469260ILp
    public final boolean LIZLLL() {
        return true;
    }

    public C0IKR() {
    }

    public final void LJIIIZ(VideoInfo videoInfo) {
        this.LJIIIIZZ = videoInfo;
    }

    public final void LJIIJ(IVideoModel iVideoModel) {
        this.LJII = iVideoModel;
        this.LJI = iVideoModel.getVideoRefStr(218);
        this.LJFF = this.LJII.getVideoRefStr(217);
        this.LJ = this.LJII.getVideoRefInt(9);
        this.LJII.setUpResolution(this.LJIIIZ);
        this.LIZ = iVideoModel.getVideoRefStr(2);
    }

    public C0IKR(IVideoModel iVideoModel) {
        this.LJII = iVideoModel;
        this.LJI = iVideoModel.getVideoRefStr(218);
        this.LJFF = this.LJII.getVideoRefStr(217);
        this.LJ = this.LJII.getVideoRefInt(9);
        this.LJII.setUpResolution(this.LJIIIZ);
        this.LIZ = iVideoModel.getVideoRefStr(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set video model, fallback api:");
        sb.append(this.LJFF);
        sb.append(",keyseed:");
        sb.append(this.LJI);
        TTVideoEngineLog.i("VideoModelMediaSource", StringBuilderCache.release(sb));
    }
}
