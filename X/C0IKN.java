package X;

import Y.ARunnableS150S0200000_11;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IKN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKN {
    public final C0IL1 LIZ;
    public final C0IL1 LIZIZ;
    public final C0IL1 LIZJ;
    public final C0IO8 LIZLLL;
    public final C0IL1 LJ;
    public volatile boolean LJFF;
    public final C468890IKe LJI;

    public final int LIZJ() {
        return this.LIZ.LIZIZ();
    }

    public final long LIZIZ() {
        long jLIZIZ = this.LJ.LIZIZ();
        this.LJ.LIZ();
        return jLIZIZ;
    }

    public final void LIZ() {
        this.LIZ.LIZ();
        this.LIZIZ.LIZ();
        this.LIZJ.LIZ();
        this.LJ.LIZ();
    }

    public final void LIZLLL() {
        if (this.LJFF) {
            TTVideoEngineLog.i("PlayDurationManager", "Already started");
            return;
        }
        this.LJFF = true;
        this.LIZ.LIZJ();
        this.LJ.LIZJ();
        if (this.LIZLLL.LIZIZ()) {
            this.LIZIZ.LIZJ();
        } else if (this.LIZLLL.LIZJ()) {
            this.LIZJ.LIZJ();
        }
        TTVideoEngineLog.d("PlayDurationManager", "start play");
    }

    public final void LJ() {
        if (!this.LJFF) {
            TTVideoEngineLog.i("PlayDurationManager", "Already stopped");
            return;
        }
        this.LJFF = false;
        this.LIZ.LIZLLL();
        this.LJ.LIZLLL();
        if (this.LIZLLL.LIZIZ()) {
            this.LIZIZ.LIZLLL();
        }
        if (this.LIZLLL.LIZJ()) {
            this.LIZJ.LIZLLL();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("PlayDurationManager", String.format("stop: play duration: %s, wiredDuration: %s, wirelessDuration: %s", Integer.valueOf(this.LIZ.LIZIZ()), Integer.valueOf(this.LIZIZ.LIZIZ()), Integer.valueOf(this.LIZJ.LIZIZ())));
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0IKe, java.lang.Object] */
    public C0IKN(C0IO8 c0io8) {
        ?? r3 = new InterfaceC469490IMm() { // from class: X.0IKe
            @Override // X.InterfaceC469490IMm
            public final void LIZ(boolean z, boolean z2) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onHeadsetStateChanged: ");
                    sb.append(z);
                    sb.append(", ");
                    sb.append(z2);
                    TTVideoEngineLog.d("PlayDurationManager", StringBuilderCache.release(sb));
                }
                if (!z) {
                    this.LIZ.LIZIZ.LIZLLL();
                    this.LIZ.LIZJ.LIZLLL();
                } else if (z2) {
                    if (this.LIZ.LJFF) {
                        this.LIZ.LIZJ.LIZJ();
                        this.LIZ.LIZIZ.LIZLLL();
                    }
                } else if (this.LIZ.LJFF) {
                    this.LIZ.LIZIZ.LIZJ();
                    this.LIZ.LIZJ.LIZLLL();
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("PlayDurationManager", String.format("wiredDuration: %s, wirelessDuration: %s", Integer.valueOf(this.LIZ.LIZIZ.LIZIZ()), Integer.valueOf(this.LIZ.LIZJ.LIZIZ())));
                }
            }
        };
        this.LJI = r3;
        this.LIZLLL = c0io8;
        this.LIZ = new C0IL1();
        this.LIZIZ = new C0IL1();
        this.LIZJ = new C0IL1();
        this.LJ = new C0IL1();
        C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, r3, 24));
    }
}
