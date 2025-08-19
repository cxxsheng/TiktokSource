package X;

import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IK9, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IK9 implements VideoSurface.OnDrawFrameListener {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final /* synthetic */ VideoSurface LIZLLL;
    public final /* synthetic */ C468760IJr LJ;

    @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
    public final void onDraw(long j) {
        this.LIZ++;
        C468760IJr c468760IJr = this.LJ;
        if (c468760IJr.o3.LJJ) {
            c468760IJr.Zd++;
            VideoSurface videoSurface = c468760IJr.Y8;
            if (videoSurface != null) {
                int intOption = videoSurface.getIntOption(6);
                int intOption2 = this.LJ.Y8.getIntOption(15);
                if (this.LIZIZ != intOption || this.LIZJ != intOption2) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d(this.LJ.LJ(), "[SRLog]using sr:" + intOption + " frameCount:" + this.LJ.Zd + "usingSharpe:" + intOption2);
                    }
                    this.LIZIZ = intOption;
                    this.LIZJ = intOption2;
                    C468760IJr c468760IJr2 = this.LJ;
                    if (c468760IJr2.LIZIZ(4005, c468760IJr2.ld) > 0) {
                        if (this.LIZIZ <= 0 && this.LIZJ <= 0) {
                            TTVideoEngineLog.d(this.LJ.LJ(), "non sr latency mode");
                            this.LJ.setIntOption(4006, 1);
                        } else {
                            TTVideoEngineLog.d(this.LJ.LJ(), "sr latency mode");
                            this.LJ.setIntOption(4006, 0);
                        }
                    }
                    this.LJ.D9.LJII(intOption, 0);
                }
            }
            C468760IJr c468760IJr3 = this.LJ;
            C469420IMf c469420IMf = c468760IJr3.h7;
            if (c469420IMf != null) {
                c469420IMf.onFrameDraw(c468760IJr3.Zd, null);
            }
        }
        C468760IJr c468760IJr4 = this.LJ;
        if (!c468760IJr4.a9 && c468760IJr4.o3.LJJ) {
            TTVideoEngineLog.d(c468760IJr4.LJ(), "recive first frame render from texture");
            this.LJ.a9 = true;
        }
        C468760IJr c468760IJr5 = this.LJ;
        C0IKE c0ike = c468760IJr5.o3;
        if (c0ike.LJIJ && !c0ike.LJIJI && c0ike.LJIJJ && c468760IJr5.LIZIZ(661, c468760IJr5.Z8) != 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d(this.LJ.LJ(), "render start by texture, state =" + this.LJ.n);
            }
            this.LJ.LJLZ();
        }
        if (this.LIZ == 2) {
            this.LJ.LLILZLL();
        }
        C468760IJr c468760IJr6 = this.LJ;
        if (c468760IJr6.o3.LJIJI) {
            if (c468760IJr6.LIZIZ(1601, c468760IJr6.Y6) > 0) {
                C0IK0 c0ik0 = this.LJ.D9;
                c0ik0.LIZ = new C0IN1() { // from class: X.0IKz
                    @Override // X.C0IN1
                    public final Object get() {
                        VideoSurface videoSurface2 = this.LIZ.LJ.Y8;
                        if (videoSurface2 == null) {
                            return 0;
                        }
                        return Integer.valueOf(videoSurface2.getIntOption(6));
                    }
                };
                c0ik0.LJIIIIZZ = true;
                if (this.LIZ >= 2) {
                    this.LIZLLL.setOnDrawFrameListener(null);
                    this.LJ.Te.set(true);
                }
                TTVideoEngineLog.d(this.LJ.LJ(), "unbind ondraw");
                return;
            }
            this.LJ.D9.LJIIIIZZ = false;
        }
    }

    public C0IK9(C468760IJr c468760IJr, VideoSurface videoSurface) {
        this.LJ = c468760IJr;
        this.LIZLLL = videoSurface;
    }
}
