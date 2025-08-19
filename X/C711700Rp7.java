package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711700Rp7 {
    public static final /* synthetic */ int LIZ = 0;

    public static NLETrackSlot LIZ(NLEEditor nLEEditor) {
        Iterator<NLETrack> it = nLEEditor.LJIIIZ().LJJLIIIJL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.EFFECT) {
                Iterator<NLETrackSlot> it2 = next.LJJLIIIJLLLLLLLZ().iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    if (NLESegmentTimeEffect.LIZ(next2.LJJLIIIJILLIZJL()) != null) {
                        return next2;
                    }
                }
            }
        }
        return null;
    }

    public static long LIZJ(long j, NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrackSlot nLETrackSlotLIZ = LIZ(nleEditor);
        if (nLETrackSlotLIZ == null) {
            return j;
        }
        int iLIZJ = (int) NLESegmentTimeEffect.LIZ(nLETrackSlotLIZ.LJJLIIIJILLIZJL()).LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ != 3) {
                return j;
            }
            return j - ((long) (nLETrackSlotLIZ.getDuration() * 0.5f));
        }
        return j - ((nLETrackSlotLIZ.getDuration() / 3) * 2);
    }

    public static long LIZIZ(long j, NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrackSlot nLETrackSlotLIZ = LIZ(nleEditor);
        if (nLETrackSlotLIZ == null) {
            return j;
        }
        NLESegmentTimeEffect nLESegmentTimeEffectLIZ = NLESegmentTimeEffect.LIZ(nLETrackSlotLIZ.LJJLIIIJILLIZJL());
        long jLJIIJJI = nLETrackSlotLIZ.LJIIJJI();
        int iLIZJ = (int) nLESegmentTimeEffectLIZ.LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ == 3 && j > jLJIIJJI) {
                float f = jLJIIJJI;
                if (j <= (nLETrackSlotLIZ.getDuration() * 0.5f) + f) {
                    return (long) (f + ((j - jLJIIJJI) / 0.5f));
                }
                return j + ((long) (nLETrackSlotLIZ.getDuration() * 0.5f));
            }
            return j;
        }
        long j2 = 3;
        if (j > jLJIIJJI + (nLETrackSlotLIZ.getDuration() / j2)) {
            return j + ((nLETrackSlotLIZ.getDuration() / j2) * 2);
        }
        return j;
    }

    public static long LIZLLL(long j, NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrackSlot nLETrackSlotLIZ = LIZ(nleEditor);
        if (nLETrackSlotLIZ == null) {
            return j;
        }
        NLESegmentTimeEffect nLESegmentTimeEffectLIZ = NLESegmentTimeEffect.LIZ(nLETrackSlotLIZ.LJJLIIIJILLIZJL());
        long jLJIIJJI = nLETrackSlotLIZ.LJIIJJI();
        int iLIZJ = (int) nLESegmentTimeEffectLIZ.LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ == 3 && j > jLJIIJJI) {
                if (j <= nLETrackSlotLIZ.LIZIZ()) {
                    return (long) (jLJIIJJI + ((j - jLJIIJJI) * 0.5f));
                }
                return j - ((long) (nLETrackSlotLIZ.getDuration() * 0.5f));
            }
            return j;
        }
        if (j > jLJIIJJI) {
            if (j <= nLETrackSlotLIZ.LIZIZ()) {
                return ((j - jLJIIJJI) % (nLETrackSlotLIZ.getDuration() / 3)) + jLJIIJJI;
            }
            return j - ((nLETrackSlotLIZ.getDuration() / 3) * 2);
        }
        return j;
    }
}
