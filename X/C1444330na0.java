package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0na0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444330na0 {
    public static AbstractC1444290nZw LIZ(LiveMode from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = C1133904Ow.LIZ[from.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return C1444360na3.LIZJ;
                        }
                        return C1444320nZz.LIZJ;
                    }
                    return C1444310nZy.LIZJ;
                }
                return C1444300nZx.LIZJ;
            }
            return C1444340na1.LIZJ;
        }
        return C1444360na3.LIZJ;
    }

    public static AbstractC1444290nZw LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        switch (name.hashCode()) {
            case -1352853628:
                if (!name.equals("SCREEN_RECORD")) {
                    return null;
                }
                return C1444300nZx.LIZJ;
            case -786382386:
                if (!name.equals("THIRD_PARTY")) {
                    return null;
                }
                return C1444310nZy.LIZJ;
            case 62628790:
                if (!name.equals("AUDIO")) {
                    return null;
                }
                return C1444340na1.LIZJ;
            case 64808441:
                if (!name.equals("DAILY")) {
                    return null;
                }
                return C1444350na2.LIZJ;
            case 73234372:
                if (!name.equals("MEDIA")) {
                    return null;
                }
                return C1444320nZz.LIZJ;
            case 81665115:
                if (!name.equals("VIDEO")) {
                    return null;
                }
                return C1444360na3.LIZJ;
            default:
                return null;
        }
    }
}
