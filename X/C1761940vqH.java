package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEReactSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;

/* renamed from: X.0vqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761940vqH extends C1761960vqJ {
    public static final String LJIILIIL = C1761960vqJ.class.getSimpleName();
    public final VEReactSettings LJIIL;

    @Override // X.C1761960vqJ
    public final void LJII(String str, String str2) {
    }

    @Override // X.C1761960vqJ
    public final int[] LJIIIZ() {
        return new int[]{2, 1, 0};
    }

    @Override // X.C1761960vqJ
    public final void LJIIJJI() {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.filterName = "canvas blend";
        vEVideoTransformFilterParam.scaleFactor = 1.0f;
        vEVideoTransformFilterParam.transX = 0.0f;
        vEVideoTransformFilterParam.alpha = 1.0f;
        int i = this.LJIIIZ;
        if (i >= 0) {
            updateTrackFilterParam(i, vEVideoTransformFilterParam);
        } else {
            this.LJIIIZ = addTrackFilter(0, 0, vEVideoTransformFilterParam, -1, -1);
        }
        VECanvasFilterParam vECanvasFilterParam = new VECanvasFilterParam();
        vECanvasFilterParam.filterName = "canvas wrap";
        VESize vESize = this.LJ;
        vECanvasFilterParam.width = vESize.width;
        vECanvasFilterParam.height = vESize.height;
        vECanvasFilterParam.color = -65536;
        vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.VIDEOFRAME.ordinal();
        int i2 = this.LJIIIIZZ;
        if (i2 >= 0) {
            updateTrackFilterParam(i2, vECanvasFilterParam);
        } else {
            this.LJIIIIZZ = addTrackFilter(0, 0, vECanvasFilterParam, -1, -1);
        }
    }

    @Override // X.C1761960vqJ, X.InterfaceC1762730vrY
    public final void onCreate() {
        this.LIZIZ.addRecorderStateListener(this);
        TERecorder tERecorder = this.LIZIZ;
        VESize vESize = this.LJ;
        tERecorder.changeVideoOutputSize(vESize.width, vESize.height);
        String reactAudioPath = this.LJIIL.getReactAudioPath();
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(reactAudioPath);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        VETrackParams.TrackPriority trackPriority = VETrackParams.TrackPriority.External;
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.h = trackPriority;
        int iLIZLLL = this.LIZIZ.LIZLLL(1, vETrackParams, true);
        this.LJI = iLIZLLL;
        this.LIZIZ.seekTrack(iLIZLLL, 1, 0L);
        String str = LJIILIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add aTrack: ");
        sb.append(this.LJI);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        String reactVideoPath = this.LJIIL.getReactVideoPath();
        C1759790vmo c1759790vmo2 = new C1759790vmo();
        c1759790vmo2.LIZ(reactVideoPath);
        c1759790vmo2.LIZLLL();
        c1759790vmo2.LJ();
        c1759790vmo2.LJFF(-1);
        int i = LJIIIZ()[1];
        VETrackParams vETrackParams2 = c1759790vmo2.LIZ;
        vETrackParams2.g = i;
        vETrackParams2.h = trackPriority;
        int iLIZLLL2 = this.LIZIZ.LIZLLL(0, vETrackParams2, true);
        this.LJII = iLIZLLL2;
        this.LIZIZ.seekTrack(iLIZLLL2, 0, 0L);
        LJIIL(this.LJII);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add vTrack: ");
        sb2.append(this.LJII);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb2));
        LJIILIIL();
        LJIILJJIL();
    }

    @Override // X.C1761960vqJ
    public final void LJIIL(int i) {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.filterName = "canvas blend";
        vEVideoTransformFilterParam.scaleFactor = 0.35f;
        vEVideoTransformFilterParam.transX = -0.23f;
        vEVideoTransformFilterParam.transY = -0.23f;
        vEVideoTransformFilterParam.alpha = 1.0f;
        int i2 = this.LJIIJ;
        if (i2 >= 0) {
            updateTrackFilterParam(i2, vEVideoTransformFilterParam);
        } else {
            this.LJIIJ = addTrackFilter(0, i, vEVideoTransformFilterParam, -1, -1);
        }
    }

    public C1761940vqH(TERecorder tERecorder, VEReactSettings vEReactSettings, VESize vESize) {
        this.LJIIL = vEReactSettings;
        this.LIZIZ = tERecorder;
        this.LIZLLL = vESize;
        this.LJ = vESize;
    }
}
