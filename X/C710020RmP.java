package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710020RmP {
    @JvmStatic
    public static boolean LIZ(NLETrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        NLETrackType nLETrackTypeLJJLJ = track.LJJLJ();
        NLETrackType nLETrackType = NLETrackType.EFFECT;
        if (nLETrackTypeLJJLJ == nLETrackType || track.LJJJZ() == nLETrackType) {
            return true;
        }
        String strLJIJI = C712030Rpe.LJIJI(track);
        if (strLJIJI != null) {
            int iHashCode = strLJIJI.hashCode();
            if (iHashCode != 2251950) {
                if (iHashCode != 2571565) {
                    if (iHashCode != 69775675 || !strLJIJI.equals("IMAGE")) {
                        return false;
                    }
                } else if (!strLJIJI.equals("TEXT")) {
                    return false;
                }
            } else if (!strLJIJI.equals("INFO")) {
                return false;
            }
            return true;
        }
        return false;
    }
}
