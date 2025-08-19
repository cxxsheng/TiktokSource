package X;

import com.bytedance.ies.nle.editor_jni.NLEPreMvp;
import com.bytedance.ies.nle.editor_jni.NLESegmentPreMvp;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714030Rss implements InterfaceC716880RxT<ClipPreMvpDecoration> {
    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    public static ClipPreMvpDecoration LIZIZ(NLETrackSlot clip) {
        float fLJ;
        float fLIZJ;
        float fLIZLLL;
        float fLIZJ2;
        boolean z;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI2;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI3;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI4;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI5;
        Intrinsics.checkNotNullParameter(clip, "clip");
        long jLJJLJLI = clip.LJJLJLI();
        long jLJJJZ = clip.LJJJZ();
        float fLJIIIIZZ = clip.LJIIIIZZ();
        float fLJII = clip.LJII();
        NLEPreMvp nLEPreMvpLJJLIIIJL = clip.LJJLIIIJL();
        float fLIZLLL2 = 0.0f;
        if (nLEPreMvpLJJLIIIJL != null && (nLESegmentPreMvpLJJJI5 = nLEPreMvpLJJLIIIJL.LJJJI()) != null) {
            fLJ = (float) nLESegmentPreMvpLJJJI5.LJ();
        } else {
            fLJ = 0.0f;
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL2 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL2 != null && (nLESegmentPreMvpLJJJI4 = nLEPreMvpLJJLIIIJL2.LJJJI()) != null) {
            fLIZJ = (float) nLESegmentPreMvpLJJJI4.LIZJ();
        } else {
            fLIZJ = 0.0f;
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL3 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL3 != null && (nLESegmentPreMvpLJJJI3 = nLEPreMvpLJJLIIIJL3.LJJJI()) != null) {
            fLIZLLL = (float) nLESegmentPreMvpLJJJI3.LIZLLL();
        } else {
            fLIZLLL = 1.0f;
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL4 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL4 != null && (nLESegmentPreMvpLJJJI2 = nLEPreMvpLJJLIIIJL4.LJJJI()) != null) {
            fLIZJ2 = C713950Rsk.LIZJ(((float) nLESegmentPreMvpLJJJI2.LIZ()) * 2.0f);
        } else {
            fLIZJ2 = 0.0f;
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL5 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL5 != null && (nLESegmentPreMvpLJJJI = nLEPreMvpLJJLIIIJL5.LJJJI()) != null) {
            fLIZLLL2 = C713950Rsk.LIZLLL(-(((float) nLESegmentPreMvpLJJJI.LIZIZ()) * 2.0f));
        }
        if (clip.LJJLIIIJL() != null) {
            z = true;
        } else {
            z = false;
        }
        return new ClipPreMvpDecoration(jLJJLJLI, jLJJJZ, fLJIIIIZZ, fLJII, fLJ, fLIZJ, fLIZLLL, fLIZJ2, fLIZLLL2, z);
    }
}
