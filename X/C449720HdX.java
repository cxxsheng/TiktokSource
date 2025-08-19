package X;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449720HdX extends BaseJson {
    public final JSONObject LJJ(Bundle bundle) throws JSONException {
        Set<String> setKeySet;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str : setKeySet) {
                Object obj = bundle.get(str);
                if (obj instanceof Intent) {
                    add(jSONObject, str, LJJ(((Intent) obj).getExtras()));
                } else {
                    add(jSONObject, str, String.valueOf(obj));
                }
            }
        }
        return jSONObject;
    }

    public final boolean LJJII(StatusBarNotification statusBarNotification) {
        String tag = statusBarNotification.getTag();
        if (!TextUtils.isEmpty(tag) && tag.contains("ranker_group")) {
            return true;
        }
        Notification notification = statusBarNotification.getNotification();
        if (notification != null) {
            String group = notification.getGroup();
            if (!TextUtils.isEmpty(group) && group.contains("ranker_group")) {
                return true;
            }
        }
        Bundle bundle = statusBarNotification.getNotification().extras;
        if (bundle != null) {
            if (TextUtils.equals(bundle.getString("android.title"), "GroupSummary") || TextUtils.equals(bundle.getString("android.text"), "GroupSummary")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJI(final int i, final String str, final String str2) throws JSONException {
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[clearItemNotification]notificationId:");
        sb.append(i);
        sb.append(" tag:");
        sb.append(str2);
        C0HZA.LIZIZ("NotificationClearServiceImpl", StringBuilderCache.release(sb));
        final NotificationManager notificationManager = (NotificationManager) C0HAY.LIZ.getSystemService("notification");
        final JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, "tag", str2);
            notificationManager.cancel(str2, i);
        } else {
            notificationManager.cancel(i);
        }
        try {
            Method declaredMethod = notificationManager.getClass().getDeclaredMethod("cancelAsPackage", String.class, String.class, Integer.TYPE);
            if (declaredMethod != null) {
                C0HZA.LIZIZ("NotificationClearServiceImpl", "[clearItemNotification]invoke cancelAsPackage");
                Object[] objArr = new Object[3];
                objArr[0] = C0HAY.LIZ.getPackageName();
                if (TextUtils.isEmpty(str2)) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                objArr[1] = str3;
                objArr[2] = Integer.valueOf(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, notificationManager, objArr);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.NotificationClearServiceImpl", "clearItemNotification", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[clearItemNotification]exception:");
            sb2.append(th.getLocalizedMessage());
            C0HZA.LJ("NotificationClearServiceImpl", StringBuilderCache.release(sb2));
        }
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HdY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                int length = activeNotifications.length;
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    StatusBarNotification statusBarNotification = activeNotifications[i2];
                    if (statusBarNotification.getId() == i && TextUtils.equals(statusBarNotification.getTag(), str2)) {
                        if (this.f.LJJII(statusBarNotification)) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                }
                z = true;
                this.f.add(jSONObject, "id", i);
                this.f.add(jSONObject, "tag", str2);
                this.f.add(jSONObject, "clear_reason", str);
                this.f.add(jSONObject, "clear_result", z);
                PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_clear_notification", jSONObject);
            }
        }, 2000L);
    }
}
