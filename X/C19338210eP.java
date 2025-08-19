package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19338210eP {
    public static final Map<String, C19338110eO> LIZ = new LinkedHashMap();

    public static C19338110eO LIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Map<String, C19338110eO> map = LIZ;
        if (map.containsKey(eventType)) {
            C19338110eO c19338110eO = (C19338110eO) ((LinkedHashMap) map).get(eventType);
            if (c19338110eO != null) {
                c19338110eO.LIZIZ = aweme;
                return c19338110eO;
            }
            return new C19338110eO();
        }
        C19338110eO c19338110eO2 = new C19338110eO();
        c19338110eO2.LIZJ = eventType;
        c19338110eO2.LIZLLL = eventType;
        c19338110eO2.LIZIZ = aweme;
        map.put(eventType, c19338110eO2);
        return c19338110eO2;
    }
}
