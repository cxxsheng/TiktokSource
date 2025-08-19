package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C431801fN {
    public static final Map<C01JW, C431701fM> LIZ = new LinkedHashMap();

    public static long LIZIZ(int i, String str) {
        if (str != null) {
            C431701fM c431701fM = (C431701fM) ((LinkedHashMap) LIZ).get(new C01JW(str, i));
            if (c431701fM != null) {
                return c431701fM.LIZLLL;
            }
            return 0L;
        }
        return 0L;
    }

    public static C431701fM LIZ(int i, String str) {
        if (str == null) {
            return null;
        }
        C01JW c01jw = new C01JW(str, i);
        Map<C01JW, C431701fM> map = LIZ;
        if (map.containsKey(c01jw)) {
            return (C431701fM) ((LinkedHashMap) map).get(c01jw);
        }
        C431701fM c431701fM = new C431701fM(new C01JW(str, i));
        map.put(c431701fM.LIZ, c431701fM);
        return c431701fM;
    }

    public static void LIZJ(String str, SearchVideoPlayExperienceState state, HashMap map) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        switch (C1191500h0D.LIZ[state.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i = 2;
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                i = 1;
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case 21:
                i = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (str != null) {
            C431701fM c431701fM = (C431701fM) ((LinkedHashMap) LIZ).get(new C01JW(str, i));
            if (c431701fM != null) {
                if (map != null && !map.isEmpty()) {
                    c431701fM.LIZIZ.putAll(map);
                }
                switch (C1191490h0C.LIZ[state.ordinal()]) {
                    case 1:
                        c431701fM.LIZIZ.put("play_duration", String.valueOf(System.currentTimeMillis() - c431701fM.LIZLLL));
                        c431701fM.LIZ();
                        return;
                    case 2:
                        c431701fM.LIZ();
                        LIZ.remove(c431701fM.LIZ);
                        return;
                    case 3:
                        c431701fM.LIZ();
                        LIZ.remove(c431701fM.LIZ);
                        return;
                    case 4:
                        c431701fM.LIZJ = System.currentTimeMillis();
                        return;
                    case 5:
                    default:
                        return;
                    case 6:
                        c431701fM.LIZIZ.put("transition_duration", String.valueOf(System.currentTimeMillis() - c431701fM.LIZJ));
                        return;
                    case 7:
                        c431701fM.LIZ();
                        LIZ.remove(c431701fM.LIZ);
                        return;
                    case 8:
                        c431701fM.LIZ();
                        LIZ.remove(c431701fM.LIZ);
                        return;
                    case 9:
                        c431701fM.LIZ();
                        return;
                }
            }
        }
    }
}
