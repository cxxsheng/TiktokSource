package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.1Gka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345331Gka {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Object LIZ(String str, String str2) {
        String str3;
        boolean z = true;
        switch (str.hashCode()) {
            case -1973463853:
                if (!str.equals("card_jump_to_detail")) {
                    return null;
                }
                break;
            case -1597897555:
                if (!str.equals("live_list_refresh")) {
                    return null;
                }
                break;
            case -978037320:
                if (!str.equals("live_list_open")) {
                    return null;
                }
                break;
            case -265577398:
                if (!str.equals("live_list_close")) {
                    return null;
                }
                break;
            case -7280828:
                if (!str.equals("showPopCard")) {
                    return null;
                }
                break;
            case 99891402:
                if (str.equals("show_dialog") && str2 != null) {
                    if (str2.length() <= 0) {
                        z = false;
                    }
                    if (!z) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        try {
                            return GsonUtil.fromJson(str2, ECDialogData.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.ato4", "paptob", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                            return null;
                        }
                    }
                }
                return null;
            case 347793079:
                if (!str.equals("pop_card_close")) {
                    return null;
                }
                break;
            case 778154636:
                if (!str.equals("card_jump_to_order")) {
                    return null;
                }
                break;
            case 973440748:
                if (!str.equals("live_report_log")) {
                    return null;
                }
                break;
            case 1126556261:
                if (!str.equals("show_toast")) {
                    return null;
                }
                break;
            case 1202449897:
                if (!str.equals("live_guide")) {
                    return null;
                }
                break;
            case 1812807262:
                if (!str.equals("pop_card_show")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        if (str2 != null) {
            if (str2.length() <= 0) {
                z = false;
            }
            if (z) {
                str3 = str2;
            } else {
                str3 = null;
            }
            if (str3 != null) {
                try {
                    return new JSONObject(str2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.eve.ato4", "pap", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e2);
                    return null;
                }
            }
        }
        return null;
    }
}
