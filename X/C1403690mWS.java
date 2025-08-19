package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403690mWS {
    public static long LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static InterfaceC1400690mRc LJII;
    public static InterfaceC1404020mWz LJIIIIZZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(String stage) {
        Boolean boolValueOf;
        String strLIZ;
        Aweme awemeLJII;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (LIZ == 0) {
            return;
        }
        switch (stage.hashCode()) {
            case -479354912:
                if (stage.equals("state_image_load_complete")) {
                    if (!LIZLLL) {
                        LIZLLL = true;
                        break;
                    } else {
                        return;
                    }
                }
                break;
            case -2032668:
                if (stage.equals("state_fragment_on_attach")) {
                    if (!LJI) {
                        LJI = true;
                        break;
                    } else {
                        return;
                    }
                }
                break;
            case 1366179595:
                if (stage.equals("state_data_load_complete")) {
                    if (!LJ) {
                        LJ = true;
                        break;
                    } else {
                        return;
                    }
                }
                break;
            case 1568560583:
                if (stage.equals("state_cache_load_complete")) {
                    if (!LJFF) {
                        LJFF = true;
                        break;
                    } else {
                        return;
                    }
                }
                break;
        }
        InterfaceC1404020mWz interfaceC1404020mWz = LJIIIIZZ;
        if (interfaceC1404020mWz != null) {
            interfaceC1404020mWz.LIZ(stage);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stage", stage);
        String str = LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        InterfaceC1400690mRc interfaceC1400690mRc = LJII;
        if (interfaceC1400690mRc != null && (awemeLJII = interfaceC1400690mRc.LJII()) != null) {
            boolValueOf = Boolean.valueOf(C1403060mVR.LIZJ(awemeLJII));
        } else {
            boolValueOf = null;
        }
        linkedHashMap.put("is_data_cached", String.valueOf(boolValueOf));
        linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - LIZ));
        String str3 = LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("enter_type", str3);
        InterfaceC1400690mRc interfaceC1400690mRc2 = LJII;
        if (interfaceC1400690mRc2 != null && (strLIZ = C1402540mUb.LIZ(interfaceC1400690mRc2)) != null) {
            str2 = strLIZ;
        }
        linkedHashMap.put("content_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_feed_load_track", linkedHashMap, "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentTrackMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentTrackMonitor", "trackMonitor", "(Ljava/lang/String;)V", "0");
    }
}
