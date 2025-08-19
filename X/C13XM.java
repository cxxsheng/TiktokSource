package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13XM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XM {
    public static final C13XM LIZ = new C13XM();
    public static final Map<String, C13Y1> LIZIZ = Collections.synchronizedMap(new LimitSizeLinkedHashMap(100));
    public static String LIZJ;

    public static void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null) {
            iRadarTransmitterLJIIIIZZ.tag(tag);
        }
    }

    public static void LIZLLL(String str) {
        C13Y1 c13y1LIZ = LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJIIJ("Illegal-Video-Key");
        }
    }

    public static C13Y1 LIZ(String str) {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null && iRadarTransmitterLJIIIIZZ.analyzerEnabled() && !TextUtils.isEmpty(str) && !Intrinsics.areEqual("null", str)) {
            Map<String, C13Y1> map = LIZIZ;
            C13Y1 c13y1 = map.get(str);
            if (c13y1 == null) {
                Intrinsics.checkNotNull(str);
                C13Y1 c13y12 = new C13Y1(str);
                map.put(str, c13y12);
                return c13y12;
            }
            return c13y1;
        }
        return null;
    }

    public static void LIZJ(String str, boolean z) {
        C13Y1 c13y1LIZ = LIZ(LIZJ);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJII();
        }
        LIZJ = str;
        C13Y1 c13y1LIZ2 = LIZ(str);
        if (c13y1LIZ2 != null) {
            c13y1LIZ2.LIZIZ(z);
        }
    }
}
