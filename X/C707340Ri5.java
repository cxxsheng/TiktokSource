package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ri5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707340Ri5 {
    public static SlipBottomStatus LIZ = SlipBottomStatus.GONE;
    public static int LIZIZ = 4;
    public static int LIZJ = 4;
    public static long LIZLLL = -1;
    public static long LJ = -1;
    public static long LJFF = -1;
    public static final Map<String, Pair<Boolean, Long>> LJI = new LinkedHashMap();
    public static final Map<String, String> LJII = new LinkedHashMap();

    public static C707360Ri7 LIZ() {
        return new C707360Ri7(null, null, false, false);
    }

    public static void LIZIZ() {
        ((LinkedHashMap) LJI).clear();
        ((LinkedHashMap) LJII).clear();
        LIZIZ = 4;
        LIZJ = 4;
        LIZLLL = -1L;
        LJ = -1L;
        LJFF = -1L;
        LIZ = SlipBottomStatus.GONE;
    }

    public static void LIZJ(SlipBottomStatus slipBottomStatus) {
        Intrinsics.checkNotNullParameter(slipBottomStatus, "<set-?>");
        LIZ = slipBottomStatus;
    }
}
