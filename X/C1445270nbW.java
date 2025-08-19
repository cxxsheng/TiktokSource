package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445270nbW {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static long LJ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String LIZ() {
        if (new SSettingKey<Boolean>() { // from class: X.0OlY
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (TextUtils.isEmpty(LIZJ)) {
                return "camera";
            }
            return LIZJ;
        }
        String str = LIZLLL;
        switch (str.hashCode()) {
            case -1289597002:
                if (str.equals("homepage_familiar")) {
                    return "camera";
                }
                break;
            case -562830579:
                if (str.equals("personal_homepage")) {
                    return "camera";
                }
                break;
            case 954925063:
                if (str.equals("message")) {
                    return "camera";
                }
                break;
            case 1691937916:
                if (str.equals("homepage_hot")) {
                    return "camera";
                }
                break;
        }
        return LIZJ;
    }

    public static String LIZJ() {
        String str = LIZLLL;
        switch (str.hashCode()) {
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return "";
                }
                return "camera";
            case -562830579:
                if (!str.equals("personal_homepage")) {
                    return "";
                }
                return "camera";
            case 954925063:
                if (!str.equals("message")) {
                    return "";
                }
                return "camera";
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return "";
                }
                return "camera";
            default:
                return "";
        }
    }

    public static String LIZIZ(LiveMode liveMode) {
        if (TextUtils.isEmpty(LIZIZ)) {
            return LIZJ;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) LIZIZ, (CharSequence) "xigua", false, 2, (Object) null)) {
            if (LiveMode.SCREEN_RECORD == null) {
                if (liveMode == null) {
                    return "xigua_release";
                }
                int i = C1137204Qd.LIZ[liveMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return "xigua_release";
                    }
                    return "xigua_music";
                }
                return "xigua_game";
            }
            if (liveMode == null) {
                return "xigua_release";
            }
            int i2 = C1137204Qd.LIZ[liveMode.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    return "xigua_release";
                }
                return "xigua_release_music";
            }
            return "xigua_release_game";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) LIZIZ, (CharSequence) "toutiao", false, 2, (Object) null)) {
            if (liveMode != null && C1137204Qd.LIZ[liveMode.ordinal()] == 1) {
                return "toutiao_game";
            }
            return "toutiao_release";
        }
        return LIZIZ;
    }
}
