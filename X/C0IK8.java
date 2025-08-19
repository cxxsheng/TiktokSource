package X;

import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IK8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IK8 implements VideoSurface.OnDrawFrameListener {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final /* synthetic */ VideoSurface LIZLLL;
    public final /* synthetic */ TTVideoEngineImpl LJ;

    @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
    public final void onDraw(long j) {
        this.LIZ++;
        TTVideoEngineImpl tTVideoEngineImpl = this.LJ;
        if (tTVideoEngineImpl.r9) {
            tTVideoEngineImpl.Fe++;
            VideoSurface videoSurface = tTVideoEngineImpl.m9;
            if (videoSurface != null) {
                int intOption = videoSurface.getIntOption(6);
                int intOption2 = this.LJ.m9.getIntOption(15);
                if (this.LIZIZ != intOption || this.LIZJ != intOption2) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d(this.LJ.LJ(), "[SRLog]using sr:" + intOption + " frameCount:" + this.LJ.Fe + "usingSharpe:" + intOption2);
                    }
                    this.LIZIZ = intOption;
                    this.LIZJ = intOption2;
                    TTVideoEngineImpl tTVideoEngineImpl2 = this.LJ;
                    if (tTVideoEngineImpl2.LIZIZ(4005, tTVideoEngineImpl2.Nd) > 0) {
                        if (this.LIZIZ <= 0 && this.LIZJ <= 0) {
                            TTVideoEngineLog.d(this.LJ.LJ(), "non sr latency mode");
                            this.LJ.setIntOption(4006, 1);
                        } else {
                            TTVideoEngineLog.d(this.LJ.LJ(), "sr latency mode");
                            this.LJ.setIntOption(4006, 0);
                        }
                    }
                    this.LJ.X9.LJII(intOption, 0);
                }
            }
            TTVideoEngineImpl tTVideoEngineImpl3 = this.LJ;
            C469420IMf c469420IMf = tTVideoEngineImpl3.k7;
            if (c469420IMf != null) {
                c469420IMf.onFrameDraw(tTVideoEngineImpl3.Fe, null);
            }
        }
        TTVideoEngineImpl tTVideoEngineImpl4 = this.LJ;
        if (!tTVideoEngineImpl4.o9 && tTVideoEngineImpl4.r9) {
            TTVideoEngineLog.d(tTVideoEngineImpl4.LJ(), "recive first frame render from texture");
            this.LJ.o9 = true;
        }
        TTVideoEngineImpl tTVideoEngineImpl5 = this.LJ;
        if (tTVideoEngineImpl5.p9) {
            C0IKE c0ike = tTVideoEngineImpl5.o3;
            if (!c0ike.LJIJI && c0ike.LJIJJ && tTVideoEngineImpl5.LIZIZ(661, tTVideoEngineImpl5.n9) != 1) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d(this.LJ.LJ(), "render start by texture, state =" + this.LJ.n);
                }
                this.LJ.LJZ();
            }
        }
        if (this.LIZ == 2) {
            TTVideoEngineImpl tTVideoEngineImpl6 = this.LJ;
            if (tTVideoEngineImpl6.Sd.LIZIZ()) {
                tTVideoEngineImpl6.Sd.LJII(422, 0, 0, tTVideoEngineImpl6.Qd);
            } else {
                tTVideoEngineImpl6.k7.onVideoSecondFrame(tTVideoEngineImpl6.Ig);
            }
        }
        TTVideoEngineImpl tTVideoEngineImpl7 = this.LJ;
        if (tTVideoEngineImpl7.o3.LJIJI) {
            if (tTVideoEngineImpl7.LIZIZ(1601, tTVideoEngineImpl7.a7) > 0) {
                C0IK0 c0ik0 = this.LJ.X9;
                c0ik0.LIZ = new C0IN1() { // from class: X.0IKy
                    @Override // X.C0IN1
                    public final Object get() {
                        VideoSurface videoSurface2 = this.LIZ.LJ.m9;
                        if (videoSurface2 == null) {
                            return 0;
                        }
                        return Integer.valueOf(videoSurface2.getIntOption(6));
                    }
                };
                c0ik0.LJIIIIZZ = true;
                if (this.LIZ >= 2) {
                    this.LIZLLL.setOnDrawFrameListener(null);
                    this.LJ.Af.set(true);
                }
                TTVideoEngineLog.d(this.LJ.LJ(), "unbind ondraw");
                return;
            }
            this.LJ.X9.LJIIIIZZ = false;
        }
    }

    public C0IK8(TTVideoEngineImpl tTVideoEngineImpl, VideoSurface videoSurface) {
        this.LJ = tTVideoEngineImpl;
        this.LIZLLL = videoSurface;
    }
}
