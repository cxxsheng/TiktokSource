package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0wxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804890wxY {
    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? "setting_back" : "update_guide" : "game_auto" : "user" : "api";
    }

    public static void LJIIIIZZ(BdpAppContext bdpAppContext) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_micro_apk_dialog_show");
        }
        new BdpAppEvent.Builder("mp_micro_apk_dialog_show", bdpAppContext.getAppInfo()).build().flush();
    }

    public static void LIZJ(BdpAppContext bdpAppContext, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_select_option");
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_select_option", bdpAppContext.getAppInfo());
        builder.kv("select_option", str);
        builder.build().flush();
    }

    public static void LJFF(BdpAppContext bdpAppContext, boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_micro_apk_dialog_agreement_check");
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_micro_apk_dialog_agreement_check", bdpAppContext.getAppInfo());
        builder.kv("is_checked", Integer.valueOf(z ? 1 : 0));
        builder.build().flush();
    }

    public static void LJI(BdpAppContext bdpAppContext, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_micro_apk_dialog_click");
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_micro_apk_dialog_click", bdpAppContext.getAppInfo());
        builder.kv("select_option", str);
        builder.build().flush();
    }

    public static void LJII(BdpAppContext bdpAppContext, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_micro_apk_dialog_result");
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_micro_apk_dialog_result", bdpAppContext.getAppInfo());
        builder.kv("result_type", str);
        builder.build().flush();
    }

    public static void LIZLLL(BdpAppContext bdpAppContext, String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_download_result", "params", str);
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_download_result", bdpAppContext.getAppInfo());
        builder.kv("result_type", str);
        builder.kv("trigger_by", str2);
        builder.build().flush();
    }

    public static void LJ(BdpAppContext bdpAppContext, String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_install_result", "params", str);
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_install_result", bdpAppContext.getAppInfo());
        builder.kv("result_type", str);
        builder.kv("trigger_by", str2);
        builder.build().flush();
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, String str, String str2, boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_click", "params", str);
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_click", bdpAppContext.getAppInfo());
        builder.kv("desktop_type", str2);
        builder.kv("trigger_by", str);
        builder.kv("is_downgrade", Integer.valueOf(z ? 1 : 0));
        builder.build().flush();
    }

    public static void LJIIJ(BdpAppContext bdpAppContext, String str, String str2, String str3, boolean z, boolean z2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success");
            sb.append(Constants.COLON_SEPARATOR);
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_click_result", "params", StringBuilderCache.release(sb), str);
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_click_result", bdpAppContext.getAppInfo());
        builder.kv("desktop_type", str3);
        builder.kv("result_type", "success");
        builder.kv("error_msg", str);
        builder.kv("trigger_by", str2);
        builder.kv("is_downgrade", Integer.valueOf(z ? 1 : 0));
        builder.kv("can_ignore", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("is_check", 1);
        builder.build().flush();
    }

    public static void LJIIIZ(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            BdpLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_click_result", "params", StringBuilderCache.release(sb), str2);
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_click_result", bdpAppContext.getAppInfo());
        builder.kv("desktop_type", str4);
        builder.kv("result_type", str);
        builder.kv("error_msg", str2);
        builder.kv("trigger_by", str3);
        builder.kv("is_downgrade", Integer.valueOf(z ? 1 : 0));
        builder.kv("can_ignore", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("is_check", 0);
        builder.build().flush();
    }
}
