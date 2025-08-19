package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.LocalFrequencySettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C449380Hcz extends C447820HaT {
    public List<NotificationChannel> LIZIZ;

    @Override // X.C447820HaT, X.InterfaceC447900Hab
    public final JSONArray LIZJ(Context context) {
        List<NotificationChannel> listLJFF = LJFF(context);
        JSONArray jSONArray = new JSONArray();
        if (listLJFF != null) {
            Iterator<NotificationChannel> it = listLJFF.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(new C449400Hd1(it.next()).LIZ());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.no.NotificationCompat$OImpl", "serializeNotificationChannelsToJson", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONArray;
    }

    public final List<NotificationChannel> LJFF(Context context) {
        List<NotificationChannel> list = this.LIZIZ;
        if (list == null || list.isEmpty()) {
            try {
                this.LIZIZ = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationChannels();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationCompat$OImpl", "getAllChannels", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                this.LIZIZ = Collections.emptyList();
            }
        }
        return this.LIZIZ;
    }

    public static void LJ(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        try {
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationCompat$OImpl", "createChannel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C447820HaT, X.InterfaceC447900Hab
    public final void LIZIZ(Context context, C449400Hd1 c449400Hd1) {
        if (this.LIZ == null) {
            this.LIZ = (NotificationManager) context.getSystemService("notification");
        }
        NotificationManager notificationManager = this.LIZ;
        if (notificationManager == null || TextUtils.isEmpty(c449400Hd1.LIZJ) || notificationManager.getNotificationChannel(c449400Hd1.LIZJ) == null) {
            return;
        }
        notificationManager.deleteNotificationChannel(c449400Hd1.LIZJ);
    }

    public static boolean LJI(List<NotificationChannel> list, Map<String, C449400Hd1> map) {
        if (list.size() != map.size()) {
            return false;
        }
        for (NotificationChannel notificationChannel : list) {
            C449400Hd1 c449400Hd1 = map.get(notificationChannel.getId());
            if (c449400Hd1 == null || c449400Hd1.LJ != notificationChannel.getImportance() || c449400Hd1.LJI != notificationChannel.getLockscreenVisibility() || c449400Hd1.LJFF != notificationChannel.canBypassDnd() || c449400Hd1.LJII != notificationChannel.shouldShowLights() || c449400Hd1.LJIIIIZZ != notificationChannel.shouldVibrate()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    @Override // X.C447820HaT, X.InterfaceC447900Hab
    public final boolean LIZ(int i, Context context) {
        ?? map;
        if (super.LIZ(i, context)) {
            return true;
        }
        try {
            List<NotificationChannel> listLJFF = LJFF(context);
            String strLJLIL = ((LocalFrequencySettings) C0HTK.LIZ(context, LocalFrequencySettings.class)).LJLIL();
            if (TextUtils.isEmpty(strLJLIL)) {
                if (listLJFF != null && !listLJFF.isEmpty()) {
                    return true;
                }
                return false;
            }
            JSONArray jSONArray = new JSONArray(strLJLIL);
            if (jSONArray.length() == 0) {
                map = Collections.emptyMap();
            } else {
                map = new HashMap(jSONArray.length());
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    map.put(jSONObjectOptJSONObject.optString("id"), new C449400Hd1(jSONObjectOptJSONObject));
                }
            }
            return true ^ LJI(listLJFF, map);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.no.NotificationCompat$OImpl", "checkNotificationChannelChanged", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // X.C447820HaT, X.InterfaceC447900Hab
    public final void LIZLLL(Context context, C449400Hd1 c449400Hd1) {
        C448470HbW c448470HbW;
        if (this.LIZ == null) {
            this.LIZ = (NotificationManager) context.getSystemService("notification");
        }
        NotificationManager notificationManager = this.LIZ;
        if (notificationManager == null || TextUtils.isEmpty(c449400Hd1.LIZJ) || TextUtils.isEmpty(c449400Hd1.LIZLLL) || notificationManager.getNotificationChannel(c449400Hd1.LIZJ) != null) {
            return;
        }
        int i = c449400Hd1.LJ;
        if (i < 0 || i > 5) {
            i = 3;
        }
        NotificationChannel notificationChannel = new NotificationChannel(c449400Hd1.LIZJ, c449400Hd1.LIZLLL, i);
        notificationChannel.setShowBadge(c449400Hd1.LJIIIZ);
        notificationChannel.setDescription(c449400Hd1.LIZ);
        notificationChannel.enableVibration(c449400Hd1.LJIIIIZZ);
        notificationChannel.setBypassDnd(c449400Hd1.LJFF);
        notificationChannel.enableLights(c449400Hd1.LJII);
        notificationChannel.setLockscreenVisibility(c449400Hd1.LJI);
        Iterator<String> itKeys = c449400Hd1.LJIIJJI.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = c449400Hd1.LJIIJJI.opt(next);
            if (objOpt != null) {
                Method method = C02ZK.LIZ;
                try {
                    Field fieldLJI = C02ZK.LJI(notificationChannel.getClass(), next);
                    fieldLJI.setAccessible(true);
                    fieldLJI.set(notificationChannel, objOpt);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "sefieva", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        String str = c449400Hd1.LJIIJ;
        C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
        if (c447790HaQLIZJ != null) {
            c448470HbW = c447790HaQLIZJ.LJJIII;
        } else {
            c448470HbW = null;
        }
        if (!C449390Hd0.LIZ(context, c448470HbW, str, notificationChannel.getId(), new C449420Hd3(this, notificationChannel, context, notificationManager))) {
            if (c447790HaQLIZJ != null) {
                int iLIZIZ = C449390Hd0.LIZIZ(notificationChannel.getId(), str, c447790HaQLIZJ.LJJIIJ);
                if (iLIZIZ != -1) {
                    notificationChannel.setSound(C449390Hd0.LIZJ(iLIZIZ, context), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    LJ(notificationManager, notificationChannel);
                    return;
                }
            }
            LJ(notificationManager, notificationChannel);
        }
    }
}
