package X;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408020mdR {
    public static HashMap<String, String> LIZ;

    public static int LIZ(long j) {
        return j == 1 ? R.drawable.__res_0x7f086f75 : (j == 2 || j != 3) ? R.drawable.__res_0x7f086f77 : R.drawable.__res_0x7f086f76;
    }

    @JvmStatic
    public static final void LJ(final Context context, final NotificationSettingBottomDialog notificationSettingBottomDialog) {
        Intrinsics.checkNotNullParameter(notificationSettingBottomDialog, "notificationSettingBottomDialog");
        boolean zAreNotificationsEnabled = NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled();
        boolean zIsLivePushOpen = C1606010rmm.LIZIZ.LJIIL().isLivePushOpen();
        if (zAreNotificationsEnabled && zIsLivePushOpen) {
            C13472058x c13472058x = LiveDialogFragment.Companion;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            c13472058x.getClass();
            C13472058x.LIZ(fragmentActivityLIZIZ, notificationSettingBottomDialog);
            return;
        }
        if (zAreNotificationsEnabled && !zIsLivePushOpen) {
            C1606010rmm.LIZIZ.action().checkoutNotification(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7cd), C1621630sBy.LJJIII(R.string.__res_0x7f11a7c9), false, 0, C1621630sBy.LJJIII(R.string.__res_0x7f11a7cc), new InterfaceC940090aSi() { // from class: X.0mdS
                @Override // X.InterfaceC940090aSi
                public final void invoke(Object obj) {
                    C1606010rmm.LIZIZ.LJIIL().updateLivePushOpen();
                    C13472058x c13472058x2 = LiveDialogFragment.Companion;
                    FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context);
                    NotificationSettingBottomDialog notificationSettingBottomDialog2 = notificationSettingBottomDialog;
                    c13472058x2.getClass();
                    C13472058x.LIZ(fragmentActivityLIZIZ2, notificationSettingBottomDialog2);
                }
            });
        } else if (!zAreNotificationsEnabled && zIsLivePushOpen) {
            C1606010rmm.LIZIZ.action().checkoutNotification(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7cf), C1621630sBy.LJJIII(R.string.__res_0x7f11a7c9), true, 0, C1621630sBy.LJJIII(R.string.__res_0x7f11a7cb), new InterfaceC940090aSi() { // from class: X.0mdT
                @Override // X.InterfaceC940090aSi
                public final void invoke(Object obj) {
                    C13472058x c13472058x2 = LiveDialogFragment.Companion;
                    FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context);
                    NotificationSettingBottomDialog notificationSettingBottomDialog2 = notificationSettingBottomDialog;
                    c13472058x2.getClass();
                    C13472058x.LIZ(fragmentActivityLIZIZ2, notificationSettingBottomDialog2);
                }
            });
        } else {
            C1606010rmm.LIZIZ.action().checkoutNotification(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7ce), C1621630sBy.LJJIII(R.string.__res_0x7f11a7c9), true, 0, C1621630sBy.LJJIII(R.string.__res_0x7f11a7cb), new InterfaceC940090aSi() { // from class: X.0mdU
                @Override // X.InterfaceC940090aSi
                public final void invoke(Object obj) {
                    C13472058x c13472058x2 = LiveDialogFragment.Companion;
                    FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context);
                    NotificationSettingBottomDialog notificationSettingBottomDialog2 = notificationSettingBottomDialog;
                    c13472058x2.getClass();
                    C13472058x.LIZ(fragmentActivityLIZIZ2, notificationSettingBottomDialog2);
                }
            });
        }
    }

    public static void LIZLLL(String str, String str2, String str3) {
        String str4;
        String str5;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        HashMap map4 = new HashMap();
        map4.put("enter_from", str3);
        String str6 = null;
        if (str2 == null) {
            str2 = null;
        }
        map4.put("author_id", str2);
        map4.put("to_status", str);
        if (filter != null && (map3 = filter.getMap()) != null) {
            str4 = map3.get("enter_from_merge");
        } else {
            str4 = null;
        }
        map4.put("enter_from_merge", str4);
        if (filter != null && (map2 = filter.getMap()) != null) {
            str5 = map2.get("enter_method");
        } else {
            str5 = null;
        }
        map4.put("enter_method", str5);
        if (filter != null && (map = filter.getMap()) != null) {
            str6 = map.get("action_type");
        }
        map4.put("action_type", str6);
        HashMap<String, String> map5 = LIZ;
        if (map5 != null) {
            map4.putAll(map5);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_notification_switch", map4, new Object[0]);
    }

    public static void LIZIZ(Long l, String str, String str2) {
        String str3;
        String str4;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        HashMap map4 = new HashMap();
        map4.put("enter_from", str2);
        String str5 = null;
        if (str == null) {
            str = null;
        }
        map4.put("author_id", str);
        if (filter != null && (map3 = filter.getMap()) != null) {
            str3 = map3.get("enter_from_merge");
        } else {
            str3 = null;
        }
        map4.put("enter_from_merge", str3);
        if (filter != null && (map2 = filter.getMap()) != null) {
            str4 = map2.get("enter_method");
        } else {
            str4 = null;
        }
        map4.put("enter_method", str4);
        if (filter != null && (map = filter.getMap()) != null) {
            str5 = map.get("action_type");
        }
        map4.put("action_type", str5);
        HashMap<String, String> map5 = LIZ;
        if (map5 != null) {
            map4.putAll(map5);
        }
        if (l != null) {
            l.longValue();
            if (l.longValue() == 1) {
                map4.put("status", "on");
            } else if (l.longValue() == 2) {
                map4.put("status", "customized");
            } else if (l.longValue() == 3) {
                map4.put("status", "off");
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_notification_click", map4, new Object[0]);
    }

    public static void LIZJ(Long l, boolean z, String str, String str2) {
        String str3;
        String str4;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        if (z) {
            return;
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        HashMap map4 = new HashMap();
        map4.put("enter_from", str2);
        String str5 = null;
        if (str == null) {
            str = null;
        }
        map4.put("author_id", str);
        if (filter != null && (map3 = filter.getMap()) != null) {
            str3 = map3.get("enter_from_merge");
        } else {
            str3 = null;
        }
        map4.put("enter_from_merge", str3);
        if (filter != null && (map2 = filter.getMap()) != null) {
            str4 = map2.get("enter_method");
        } else {
            str4 = null;
        }
        map4.put("enter_method", str4);
        if (filter != null && (map = filter.getMap()) != null) {
            str5 = map.get("action_type");
        }
        map4.put("action_type", str5);
        HashMap<String, String> map5 = LIZ;
        if (map5 != null) {
            map4.putAll(map5);
        }
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue == 1) {
                map4.put("status", "on");
            } else if (jLongValue == 2) {
                map4.put("status", "customized");
            } else if (jLongValue == 3) {
                map4.put("status", "off");
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_notification_show", map4, new Object[0]);
    }
}
