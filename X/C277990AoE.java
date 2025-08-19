package X;

import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0AoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277990AoE {
    public static boolean LIZJ(Bundle bundle) {
        if (bundle == null || !LiveFlavorUtils.isDouyin) {
            return false;
        }
        if (bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) {
            return true;
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (enterLiveExtra == null || !enterLiveExtra.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (!bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false) && (enterLiveExtra == null || !enterLiveExtra.getBoolean("live.intent.extra.FROM_NEW_STYLE", false))) {
            return "";
        }
        String string = bundle.getString("live.intent.extra.FEED_URL", "");
        if (StringUtils.isEmpty(string)) {
            if (enterLiveExtra == null) {
                string = "";
            } else {
                string = enterLiveExtra.getString("live.intent.extra.FEED_URL", "");
            }
            if (StringUtils.isEmpty(string)) {
                return "";
            }
        }
        return string;
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        if (LiveFlavorUtils.isDouyin && dataCenter != null && ((Boolean) dataCenter.get("data_live_new_feed_style", (String) Boolean.FALSE)).booleanValue() && ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.getLong("live.intent.extra.LOAD_DURATION", 0L) > 0) {
            return true;
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (enterLiveExtra == null || enterLiveExtra.getLong("live.intent.extra.LOAD_DURATION", 0L) <= 0) {
            return false;
        }
        return true;
    }

    public static void LJI(Bundle bundle, boolean z) {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(Room.class);
        if (LIZJ(bundle) && filter != null) {
            String string = "full_screen";
            if (z && bundle.containsKey("live.intent.extra.WINDOW_MODE")) {
                string = bundle.getString("live.intent.extra.WINDOW_MODE", "full_screen");
            }
            filter.put("live_window_mode", string);
        }
    }

    public static String LIZ(String str, Map map) {
        if (map == null || StringUtils.isEmpty(str)) {
            return null;
        }
        String str2 = (String) map.get("req_param");
        if (StringUtils.isEmpty(str2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Uri uri = Uri.parse(str);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject.keys();
            if (StringUtils.isEmpty(uri.getQuery()) && itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!StringUtils.isEmpty(next) && !StringUtils.isEmpty(strOptString)) {
                    sb.append("?");
                    sb.append(next);
                    sb.append("=");
                    sb.append(strOptString);
                }
            }
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                String strOptString2 = jSONObject.optString(next2);
                if (!StringUtils.isEmpty(next2) && !StringUtils.isEmpty(strOptString2)) {
                    sb.append("&");
                    sb.append(next2);
                    sb.append("=");
                    sb.append(strOptString2);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.new65", "extp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab A[PHI: r4
      0x00ab: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:24:0x0053, B:28:0x005f, B:43:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.os.Bundle r9, com.bytedance.ies.sdk.widgets.DataCenter r10) {
        /*
            if (r9 == 0) goto Lc9
            if (r10 == 0) goto Lc9
            android.os.Bundle r8 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r9)
            java.lang.String r2 = "live.intent.extra.FROM_NEW_STYLE"
            r7 = 0
            boolean r0 = r9.getBoolean(r2, r7)
            if (r0 != 0) goto L23
            if (r8 == 0) goto L19
            boolean r0 = r8.getBoolean(r2, r7)
            if (r0 != 0) goto L23
        L19:
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 != 0) goto L23
            boolean r0 = X.C285200Azr.LIZ()
            if (r0 == 0) goto L24
        L23:
            r7 = 1
        L24:
            java.lang.String r1 = "enter_from_live_source"
            java.lang.String r5 = r9.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L36
            if (r8 == 0) goto L36
            java.lang.String r5 = r8.getString(r1)
        L36:
            if (r7 != 0) goto L39
            return
        L39:
            r9.putBoolean(r2, r7)
            r9.putString(r1, r5)
            if (r8 == 0) goto L47
            r8.putBoolean(r2, r7)
            r8.putString(r1, r5)
        L47:
            java.lang.String r6 = "live.intent.extra.FEED_URL"
            java.lang.String r0 = ""
            java.lang.String r4 = r9.getString(r6, r0)
            boolean r1 = com.bytedance.common.utility.StringUtils.isEmpty(r4)
            if (r1 == 0) goto Lab
            if (r8 == 0) goto Lc7
            java.lang.String r4 = r8.getString(r6, r0)
        L5b:
            boolean r1 = com.bytedance.common.utility.StringUtils.isEmpty(r4)
            if (r1 == 0) goto Lab
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r1 = r9.getString(r1)
            java.lang.String r2 = "push"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L7b
            java.lang.String r1 = "enter_method"
            java.lang.String r1 = r9.getString(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto La5
        L7b:
            X.0ofQ r1 = X.C1606010rmm.LIZIZ
            if (r1 == 0) goto La5
            X.0ofQ r1 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.business.IHostFeed r1 = r1.LJIJ()
            if (r1 == 0) goto La5
            X.0ofQ r1 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.business.IHostFeed r3 = r1.LJIJ()
            r1 = -1
            java.util.Map r3 = r3.getFeedTab(r1)
            if (r3 == 0) goto La5
            java.lang.String r2 = "feed_url"
            java.lang.Object r1 = r3.get(r2)
            boolean r1 = r1 instanceof java.lang.String
            if (r1 == 0) goto La5
            java.lang.Object r0 = r3.get(r2)
            java.lang.String r0 = (java.lang.String) r0
        La5:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto Lb3
        Lab:
            r9.putString(r6, r4)
            if (r8 == 0) goto Lb3
            r8.putString(r6, r4)
        Lb3:
            java.lang.String r1 = "data_live_new_feed_style"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r10.lambda$put$1(r1, r0)
            java.lang.String r0 = "data_live_first_enter_source"
            r10.lambda$put$1(r0, r5)
            java.lang.String r0 = "data_live_new_feed_url"
            r10.lambda$put$1(r0, r4)
            return
        Lc7:
            r4 = r0
            goto L5b
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C277990AoE.LJFF(android.os.Bundle, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
