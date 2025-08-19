package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.C0PV8;
import X.C0PYR;
import X.C0PYT;
import X.C0PYW;
import X.C0PYX;
import X.C0PZV;
import X.C650340PWb;
import X.C652110PbC;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LyricComponentListenerPresenter {
    public final C0PYR LIZ;
    public final C0PYX LIZIZ;
    public final C0PZV LIZJ;
    public final LyricsDisplayConfig LIZLLL;
    public final C0PYT LJ;
    public final KtvListenerLyricTimer LJFF;
    public C652110PbC LJI;
    public final HashSet<Integer> LJII;
    public C0PV8 LJIIIIZZ;
    public String LJIIIZ;

    @Deprecated(message = "不要使用")
    public final C652110PbC LIZ() {
        C652110PbC c652110PbCLIZ;
        C0PYW c0pywLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (c0pywLJIIIIZZ != null && (c652110PbCLIZ = c0pywLJIIIIZZ.LIZ("", "", "", this.LIZ.LJ())) != null) {
            c652110PbCLIZ.LJI = new ArrayList();
            return c652110PbCLIZ;
        }
        return null;
    }

    public final void LIZIZ() {
        this.LJFF.LJ();
        this.LJI = null;
        C0PYT c0pyt = this.LJ;
        if (c0pyt != null) {
            c0pyt.reset();
        }
        this.LJII.clear();
    }

    public final void LIZJ(int i) {
        if (i != 4) {
            if (i != 5) {
                if (i == 6) {
                    this.LJFF.LJ();
                    this.LJI = null;
                    return;
                }
                return;
            }
            KtvListenerLyricTimer.LIZJ(this.LJFF);
            return;
        }
        KtvListenerLyricTimer.LIZIZ(this.LJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x015d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0127 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C0PV8 r19) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyrics.LyricComponentListenerPresenter.LIZLLL(X.0PV8):void");
    }

    public LyricComponentListenerPresenter(C0PYR lyricComponent, C650340PWb lyricProgressListener) {
        Intrinsics.checkNotNullParameter(lyricComponent, "lyricComponent");
        Intrinsics.checkNotNullParameter(lyricProgressListener, "lyricProgressListener");
        this.LIZ = lyricComponent;
        this.LIZIZ = lyricProgressListener;
        this.LIZJ = lyricComponent.LIZLLL();
        this.LIZLLL = lyricComponent.LJ();
        this.LJ = lyricComponent.LIZIZ();
        KtvListenerLyricTimer ktvListenerLyricTimer = new KtvListenerLyricTimer();
        ktvListenerLyricTimer.LJI = "LyricComponentListenerPresenter";
        ktvListenerLyricTimer.LIZIZ = new ALambdaS899S0100000_15(this, 477);
        this.LJFF = ktvListenerLyricTimer;
        this.LJII = new HashSet<>();
    }
}
