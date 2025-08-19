package X;

import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Se2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730310Se2 implements InterfaceC716880RxT<ClipCropDecoration> {
    public static final Pair<Float, Float> LIZ;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        LIZ = TuplesKt.to(fValueOf, fValueOf);
    }

    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    public static ClipCropDecoration LIZIZ(NLETrackSlot clip) {
        Pair<Float, Float> pair;
        Pair<Float, Float> pair2;
        Pair<Float, Float> pair3;
        Pair<Float, Float> pair4;
        Intrinsics.checkNotNullParameter(clip, "clip");
        Pair<Float, Float> pair5 = LIZ;
        NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(clip);
        if (nLESegmentVideoLIZ != null) {
            NLEStyClip clip2 = nLESegmentVideoLIZ.getClip();
            if (clip2 != null) {
                NLEPoint nLEPointLIZJ = clip2.LIZJ();
                if (nLEPointLIZJ == null || (pair2 = TuplesKt.to(Float.valueOf(C714040Rst.LIZJ(nLEPointLIZJ.LIZIZ())), Float.valueOf(C714040Rst.LIZLLL(nLEPointLIZJ.LIZJ())))) == null) {
                    pair2 = pair5;
                }
                NLEPoint nLEPointLIZIZ = clip2.LIZIZ();
                if (nLEPointLIZIZ == null || (pair3 = TuplesKt.to(Float.valueOf(C714040Rst.LIZJ(nLEPointLIZIZ.LIZIZ())), Float.valueOf(C714040Rst.LIZLLL(nLEPointLIZIZ.LIZJ())))) == null) {
                    pair3 = pair5;
                }
                NLEPoint nLEPointLJ = clip2.LJ();
                if (nLEPointLJ == null || (pair4 = TuplesKt.to(Float.valueOf(C714040Rst.LIZJ(nLEPointLJ.LIZIZ())), Float.valueOf(C714040Rst.LIZLLL(nLEPointLJ.LIZJ())))) == null) {
                    pair4 = pair5;
                }
                NLEPoint nLEPointLIZLLL = clip2.LIZLLL();
                if (nLEPointLIZLLL == null || (pair = TuplesKt.to(Float.valueOf(C714040Rst.LIZJ(nLEPointLIZLLL.LIZIZ())), Float.valueOf(C714040Rst.LIZLLL(nLEPointLIZLLL.LIZJ())))) == null) {
                    pair = pair5;
                }
            } else {
                pair = pair5;
                pair2 = pair5;
                pair3 = pair5;
                pair4 = pair5;
            }
            if (Intrinsics.areEqual(pair2, pair5) && Intrinsics.areEqual(pair3, pair5) && Intrinsics.areEqual(pair4, pair5) && Intrinsics.areEqual(pair, pair5)) {
                return null;
            }
            return new ClipCropDecoration(pair2, pair, pair3, pair4);
        }
        return null;
    }
}
