package X;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504310JjO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String optAction) {
        Intrinsics.checkNotNullParameter(optAction, "optAction");
        int i = 3;
        Pair[] pairArr = new Pair[3];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("type", str);
        pairArr[1] = TuplesKt.to("opt_type", String.valueOf(0));
        int iHashCode = optAction.hashCode();
        if (iHashCode != 669881) {
            if (iHashCode != 900599) {
                if (iHashCode == 98586933 && optAction.equals("fmp结束")) {
                    i = 0;
                }
            } else if (optAction.equals("滑动")) {
                i = 2;
            }
        } else if (optAction.equals("兜底")) {
            i = 1;
        }
        pairArr[2] = TuplesKt.to("opt_action", String.valueOf(i));
        C1015280cPz.LIZJ("POI_VIEW_LAZY_LOAD", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
