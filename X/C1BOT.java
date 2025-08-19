package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOT {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(str, "homepage_mall") || Intrinsics.areEqual(str, "homepage_familiar")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(MultiTabChangeEvent.Reason reason) {
        if (reason == null) {
            return false;
        }
        if (reason != MultiTabChangeEvent.Reason.MAIN_TAB_CONFIG && reason != MultiTabChangeEvent.Reason.MAIN_BOTTOM_TAB_CONFIG && reason != MultiTabChangeEvent.Reason.MAIN_TOP_BOTTOM_REPLACE && reason != MultiTabChangeEvent.Reason.MAIN_TAB_PIN_TOP) {
            return false;
        }
        return true;
    }

    public static Map LIZ(Bundle bundle) {
        String string;
        if (bundle == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(str, string);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final int LIZIZ(MultiTabChangeEvent.Reason reason) {
        if (reason != null) {
            switch (C1BOU.LIZ[reason.ordinal()]) {
                case 1:
                    return 1001;
                case 2:
                    return 1002;
                case 3:
                    return 1008;
                case 4:
                    return 1003;
                case 5:
                    return 1004;
                case 6:
                    return 1005;
                case 7:
                    return 1006;
                case 8:
                    return 1007;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return -1;
    }
}
