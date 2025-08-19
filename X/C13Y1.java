package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.radar.ImageError;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import com.ss.android.ugc.playerkit.radar.analyzer.HideCoverTimeoutAnalyzer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Y1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Y1 implements C13Y2 {
    public final String LIZ;
    public final List<C13Y2> LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;

    @Override // X.C13Y2
    public final void LJ() {
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // X.C13Y2
    public final void LJFF() {
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    @Override // X.C13Y2
    public final void hideCover() {
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().hideCover();
        }
    }

    @Override // X.C13Y2
    public final void showCover() {
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().showCover();
        }
    }

    @Override // X.C13Y2
    public final void LIZJ() {
        String str = this.LIZLLL;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPlayEnd:");
            sb.append(this.LIZ);
            sb.append(',');
            sb.append(str);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C13Y2) it.next()).LIZJ();
        }
    }

    @Override // X.C13Y2
    public final void LIZLLL() {
        if (!this.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enginePause:");
            sb.append(this.LIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            Iterator<C13Y2> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZLLL();
            }
        }
        this.LJ = true;
    }

    @Override // X.C13Y2
    public final void LJI() {
        this.LJ = false;
        this.LJFF = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enginePlay:");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI();
        }
    }

    @Override // X.C13Y2
    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playFinish:");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.C13Y2
    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engineRelease:");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ();
        }
    }

    @Override // X.C13Y2
    public final void LJIIIZ() {
        if (!this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("engineStop:");
            sb.append(this.LIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            Iterator<C13Y2> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJIIIZ();
            }
        }
        this.LJFF = true;
    }

    @Override // X.C13Y2
    public final void onRenderFirstFrame() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame:");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame();
        }
    }

    public C13Y1(String sourceID) {
        Intrinsics.checkNotNullParameter(sourceID, "sourceID");
        this.LIZ = sourceID;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = -1;
        arrayList.add(new C13Y4(this) { // from class: X.13Y6
            public long LJ;
            public long LJFF;
            public String LJI;

            @Override // X.C13Y4, X.C13Y2
            public final void onRenderFirstFrame() {
                this.LJ = System.currentTimeMillis();
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJII() {
                String str = this.LJI;
                if (str != null && !LJIIL()) {
                    LJIIJJI(this.LIZJ, str);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZLLL() {
                if (this.LJ > 0 && LJIIL()) {
                    this.LJI = "Short-Pause";
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJIIIZ() {
                if (this.LJ > 0 && LJIIL()) {
                    LJIIJJI(this.LIZJ, "Short-Stop");
                }
            }

            public final boolean LJIIL() {
                if (System.currentTimeMillis() - this.LJFF < this.LIZIZ) {
                    return true;
                }
                return false;
            }

            @Override // X.C13Y2
            public final void LJ() {
                if (this.LJ > 0 && LJIIL()) {
                    C13Y4.LJIIJ("ShortPlayAnalyzer", new StartFailed("Short-Stop"), this.LIZJ);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJFF() {
                if (this.LJ > 0 && LJIIL()) {
                    C13Y4.LJIIJ("ShortPlayAnalyzer", new StartFailed("Short-Pause"), this.LIZJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playEvent");
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZIZ(boolean z) {
                this.LJFF = System.currentTimeMillis();
                this.LJ = 0L;
                this.LJI = null;
            }
        });
        arrayList.add(new HideCoverTimeoutAnalyzer(this));
        arrayList.add(new C13Y4(this) { // from class: X.13Y5
            public long LJ;
            public long LJFF;
            public String LJI;
            public boolean LJII;
            public boolean LJIIIIZZ;

            @Override // X.C13Y4, X.C13Y2
            public final void onRenderFirstFrame() {
                this.LJ = System.currentTimeMillis();
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZLLL() {
                if (LJIIL()) {
                    this.LJI = "Pause-B4-Render";
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJIIIZ() {
                if (LJIIL()) {
                    LJIIJJI(this.LIZJ, "Stop-B4-Render");
                }
            }

            public final boolean LJIIL() {
                if (this.LJFF > 0 && this.LJII && !this.LJIIIIZZ && this.LJ == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C13Y2
            public final void LJ() {
                if (LJIIL()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
                    StartFailed startFailed = new StartFailed("Stop-B4-Render");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("durationFromStart:");
                    sb.append(jCurrentTimeMillis);
                    C13Y4.LJIIJ("StartInterruptAnalyzer", startFailed, StringBuilderCache.release(sb), this.LIZJ);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJFF() {
                if (LJIIL()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
                    StartFailed startFailed = new StartFailed("Pause-B4-Render");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("durationFromStart:");
                    sb.append(jCurrentTimeMillis);
                    C13Y4.LJIIJ("StartInterruptAnalyzer", startFailed, StringBuilderCache.release(sb), this.LIZJ);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJII() {
                if (System.currentTimeMillis() - this.LJFF > this.LIZIZ) {
                    String str = this.LJI;
                    if (str != null) {
                        LJIIJJI(this.LIZJ, str);
                    }
                    if (this.LJ == 0 && !this.LJIIIIZZ && this.LJII) {
                        LJIIJJI(this.LIZJ, "Not-Render");
                    }
                }
                this.LJ = 0L;
                this.LJFF = 0L;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZ(String str) {
                this.LJII = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playEvent");
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZIZ(boolean z) {
                this.LJIIIIZZ = z;
                this.LJFF = System.currentTimeMillis();
            }
        });
        arrayList.add(new C13Y4(this) { // from class: X.13Y8
            public boolean LJ;
            public boolean LJFF;

            @Override // X.C13Y2
            public final void LJ() {
                if (!this.LJFF && !this.LJ) {
                    LJIIJJI(this.LIZJ, "IE-SurfaceNotSet");
                    C13Y4.LJIIJ("SurfaceAnalyzer", new ImageError("Need to set surface before playing."), this.LIZJ);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZ(String str) {
                this.LJ = true;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZIZ(boolean z) {
                this.LJFF = z;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playEvent");
            }
        });
        arrayList.add(new C13Y4(this) { // from class: X.13Y7
            public boolean LJ;
            public boolean LJFF;
            public boolean LJI;
            public boolean LJII;
            public boolean LJIIIIZZ;

            @Override // X.C13Y2
            public final void LJ() {
                this.LJII = true;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJFF() {
                this.LJIIIIZZ = true;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJII() {
                this.LJI = true;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJIIIIZZ() {
                this.LJ = false;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void onRenderFirstFrame() {
                this.LJ = true;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LJI() {
                this.LJIIIIZZ = false;
                this.LJII = false;
            }

            @Override // X.C13Y4, X.C13Y2
            public final void showCover() {
                if (!this.LJFF && this.LJ && !this.LJI && !this.LJII && !this.LJIIIIZZ) {
                    LJIIJJI(this.LIZJ, "IE-ShowCoverAfterRender");
                    C13Y4.LJIIJ("IllegalCoverShowAnalyzer", new ImageError("Showing the cover is prohibited during playing"), this.LIZJ);
                }
            }

            @Override // X.C13Y4, X.C13Y2
            public final void LIZIZ(boolean z) {
                this.LJFF = z;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playEvent");
            }
        });
    }

    @Override // X.C13Y2
    public final void LIZ(String str) {
        String str2 = this.LJI;
        if (str2 == null || Intrinsics.areEqual(str2, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("engineSetSurface:surface(");
            sb.append(str);
            sb.append(')');
            sb.append(this.LIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            Iterator<C13Y2> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(str);
            }
            this.LJI = str;
        }
    }

    @Override // X.C13Y2
    public final void LIZIZ(boolean z) {
        this.LJ = false;
        this.LJFF = false;
        this.LIZLLL = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startVideo(audio:");
        sb.append(z);
        sb.append("):");
        sb.append(this.LIZ);
        sb.append("----------------------------V");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null) {
            iRadarTransmitterLJIIIIZZ.startVideo(this.LIZ);
        }
        Iterator<C13Y2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "errorTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.LIZLLL = r2
            int r0 = r2.hashCode()
            switch(r0) {
                case -1739983850: goto L12;
                case -1472362992: goto L1d;
                case -782671117: goto L28;
                case -355504186: goto L33;
                case 16226426: goto L3e;
                case 313977769: goto L49;
                case 1503668517: goto L54;
                case 1909244093: goto L5f;
                case 2126688395: goto L6a;
                default: goto Le;
            }
        Le:
            r0 = -1
        Lf:
            r1.LIZJ = r0
            return
        L12:
            java.lang.String r0 = "Illegal-Video-Key"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 105(0x69, float:1.47E-43)
            goto Lf
        L1d:
            java.lang.String r0 = "Not-Render"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 104(0x68, float:1.46E-43)
            goto Lf
        L28:
            java.lang.String r0 = "Short-Stop"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 102(0x66, float:1.43E-43)
            goto Lf
        L33:
            java.lang.String r0 = "Stop-B4-Render"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 101(0x65, float:1.42E-43)
            goto Lf
        L3e:
            java.lang.String r0 = "Pause-B4-Render"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 100
            goto Lf
        L49:
            java.lang.String r0 = "IE-ShowCoverAfterRender"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 202(0xca, float:2.83E-43)
            goto Lf
        L54:
            java.lang.String r0 = "Short-Pause"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 103(0x67, float:1.44E-43)
            goto Lf
        L5f:
            java.lang.String r0 = "IE-HideCoverTimeout"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 200(0xc8, float:2.8E-43)
            goto Lf
        L6a:
            java.lang.String r0 = "IE-SurfaceNotSet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 201(0xc9, float:2.82E-43)
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13Y1.LJIIJ(java.lang.String):void");
    }
}
