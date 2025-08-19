package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* renamed from: X.0SNK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SNK extends C0SNT {
    public final NLETrackSlot LIZ;
    public final int LIZIZ;
    public final Long LIZJ;

    public C0SNK(NLETrackSlot nLETrackSlot, int i, Long l, int i2) {
        i = (i2 & 4) != 0 ? 0 : i;
        l = (i2 & 8) != 0 ? null : l;
        this.LIZ = nLETrackSlot;
        this.LIZIZ = i;
        this.LIZJ = l;
    }
}
