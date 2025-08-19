package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* renamed from: X.0SL2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SL2 {
    public final NLETrackSlot LIZ;
    public final String LIZIZ;

    public C0SL2(NLETrackSlot nLETrackSlot) {
        Long lValueOf;
        this.LIZ = nLETrackSlot;
        if (nLETrackSlot != null) {
            C721520SBv.LJIJ(nLETrackSlot);
            lValueOf = Long.valueOf(nLETrackSlot.getId());
        } else {
            lValueOf = null;
        }
        this.LIZIZ = String.valueOf(lValueOf);
    }
}
