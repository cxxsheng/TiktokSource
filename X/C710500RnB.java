package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710500RnB {
    public static final NLETrackType LIZ(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackTypeLJJJZ = nLETrack.LJJJZ();
        NLETrackType nLETrackType = NLETrackType.NONE;
        if (nLETrackTypeLJJLJ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJLJ);
            return nLETrackTypeLJJLJ;
        }
        if (nLETrackTypeLJJJZ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJJZ);
            return nLETrackTypeLJJJZ;
        }
        return nLETrackType;
    }
}
