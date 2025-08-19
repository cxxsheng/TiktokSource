package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.push.notification.NotificationShowMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449590HdK extends BaseJson {
    public final Notification a;
    public final int b;
    public final ComponentName c;
    public boolean f;
    public String g;
    public String h;
    public List<String> i;
    public String j;
    public boolean e = true;
    public final long d = System.currentTimeMillis();

    public final Map<String, Object> LJJ() throws SecurityException {
        Object obj;
        Field[] declaredFields = this.a.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("\n");
        for (Field field : declaredFields) {
            if (!Modifier.isFinal(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                if (TextUtils.equals(field.getName(), "extras")) {
                    Bundle bundle = this.a.extras;
                    if (bundle != null) {
                        for (String str : bundle.keySet()) {
                            List<String> list = this.i;
                            if (list != null && list.contains(str)) {
                                C0HZA.LIZIZ("NotificationEvent", String.format("filter filed extras.%s", str));
                            } else {
                                Object[] objArr = new Object[3];
                                objArr[0] = str;
                                objArr[1] = bundle.get(str);
                                if (bundle.get(str) != null) {
                                    obj = bundle.get(str).getClass();
                                } else {
                                    obj = "null";
                                }
                                objArr[2] = obj;
                                sb.append(String.format("extra.%s:%s:%s\n", objArr));
                                map.put(String.format("extra.%s", str), bundle.get(str));
                            }
                        }
                    }
                } else {
                    List<String> list2 = this.i;
                    if (list2 != null && list2.contains(field.getName())) {
                        C0HZA.LIZIZ("NotificationEvent", String.format("filter filed %s", field.getName()));
                    } else {
                        sb.append(String.format("%s:%s:%s\n", field.getName(), field.get(this.a), field.getType()));
                        map.put(field.getName(), field.get(this.a));
                    }
                }
            }
        }
        C0HZA.LIZIZ("NotificationEvent", sb.toString());
        return map;
    }

    public final JSONObject LJJI() {
        String strValueOf;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "client_time", this.d);
        add(jSONObject, "notification_type", this.b);
        ComponentName componentName = this.c;
        if (componentName == null) {
            add(jSONObject, "component", "null");
        } else {
            add(jSONObject, "component", componentName.toShortString());
        }
        if (!TextUtils.isEmpty(this.g)) {
            add(jSONObject, "target_text_reg", this.g);
        }
        if (!TextUtils.isEmpty(this.j)) {
            add(jSONObject, "op_pkg", this.j);
        }
        NotificationManager notificationManager = (NotificationManager) C0HAY.LIZ.getSystemService("notification");
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(this.a.getChannelId());
            if (notificationChannel == null) {
                add(jSONObject, "channel_is_open", false);
            } else {
                if (notificationChannel.getImportance() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                add(jSONObject, "channel_is_open", z);
                add(jSONObject, "channel_importance", notificationChannel.getImportance());
            }
        }
        if (ToolUtils.LIZLLL(C0HAY.LIZ) <= 0) {
            z2 = false;
        }
        add(jSONObject, "push_is_open", z2);
        add(jSONObject, "is_valid", this.e);
        add(jSONObject, "is_target_notification", this.f);
        add(jSONObject, "stack", this.h);
        add(jSONObject, "process", ToolUtils.LJIIJ(C0HAY.LIZ));
        try {
            HashSet hashSet = new HashSet();
            for (Map.Entry entry : ((HashMap) LJJ()).entrySet()) {
                if (entry.getValue() == null) {
                    strValueOf = "null";
                } else if (entry.getValue() instanceof PendingIntent) {
                    PendingIntent pendingIntent = (PendingIntent) entry.getValue();
                    strValueOf = NotificationShowMonitor.inst().getContentIntentFromPendingIntent(pendingIntent);
                    if (!TextUtils.isEmpty(strValueOf)) {
                        hashSet.add(pendingIntent);
                    } else {
                        strValueOf = String.valueOf(entry.getValue());
                    }
                } else {
                    strValueOf = String.valueOf(entry.getValue());
                }
                add(jSONObject, (String) entry.getKey(), strValueOf);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                NotificationShowMonitor.inst().removeContentIntent((PendingIntent) it.next());
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.no.not36", "tj", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public C449590HdK(Notification notification, ComponentName componentName, List list) {
        this.b = 1;
        this.a = notification;
        this.b = 2;
        this.c = componentName;
        this.i = list;
    }

    public C449590HdK(Notification notification, int i, List<String> list) {
        this.b = 1;
        this.a = notification;
        this.b = i;
        this.i = list;
    }
}
