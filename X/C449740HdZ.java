package X;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;

/* renamed from: X.0HdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449740HdZ implements InterfaceC449750Hda {
    public final BatteryManager LIZ;
    public final ActivityManager LIZIZ;
    public final NotificationManager LIZJ;
    public final Context LIZLLL;

    public C449740HdZ(Context context) {
        this.LIZLLL = context;
        this.LIZ = (BatteryManager) context.getSystemService("batterymanager");
        this.LIZIZ = (ActivityManager) context.getSystemService("activity");
        this.LIZJ = (NotificationManager) context.getSystemService("notification");
    }

    public static boolean LIZIZ(StatusBarNotification statusBarNotification) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C449760Hdb LIZ(boolean r18) {
        /*
            r17 = this;
            X.0Hdb r10 = new X.0Hdb
            r4 = r17
            android.os.BatteryManager r1 = r4.LIZ
            if (r1 == 0) goto L43
            r0 = 4
            int r12 = r1.getIntProperty(r0)
        Ld:
            android.os.BatteryManager r2 = r4.LIZ
            if (r2 == 0) goto L41
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r1 < r0) goto L41
            r0 = 6
            int r14 = r2.getIntProperty(r0)
        L1c:
            android.app.ActivityManager r0 = r4.LIZIZ
            if (r0 == 0) goto L3f
            android.app.ActivityManager$MemoryInfo r1 = new android.app.ActivityManager$MemoryInfo
            r1.<init>()
            android.app.ActivityManager r0 = r4.LIZIZ
            r0.getMemoryInfo(r1)
            long r2 = r1.totalMem
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L3f
            r5 = 100
            long r0 = r1.availMem
            long r0 = r0 * r5
            long r0 = r0 / r2
            int r15 = (int) r0
        L39:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            goto L45
        L3f:
            r15 = -1
            goto L39
        L41:
            r14 = -1
            goto L1c
        L43:
            r12 = -1
            goto Ld
        L45:
            android.app.NotificationManager r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L90
            android.service.notification.StatusBarNotification[] r5 = r0.getActiveNotifications()     // Catch: java.lang.Throwable -> L90
            int r3 = r5.length     // Catch: java.lang.Throwable -> L90
            r9 = 0
            r2 = 0
        L4e:
            if (r2 >= r3) goto Lab
            r8 = r5[r2]     // Catch: java.lang.Throwable -> L90
            boolean r0 = LIZIZ(r8)     // Catch: java.lang.Throwable -> L90
            if (r0 != 0) goto L8d
            java.lang.String r7 = r8.getOpPkg()     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = "unknown"
            android.app.Notification r0 = r8.getNotification()     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L69
            java.lang.String r1 = r0.getChannelId()     // Catch: java.lang.Throwable -> L90
        L69:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90
            r0.<init>()     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = ":"
            java.lang.String r1 = O.O.C(r7, r0, r1)     // Catch: java.lang.Throwable -> L90
            java.lang.Object r0 = r6.get(r1)     // Catch: java.lang.Throwable -> L90
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L90
            if (r0 != 0) goto L80
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L90
        L80:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L90
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L90
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> L90
        L8d:
            int r2 = r2 + 1
            goto L4e
        L90:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.pus.a.sta1.supporter.im.DeviceFeatureServiceImpl"
            java.lang.String r0 = "getNotificationInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.String r1 = "[getNotificationInfo]exception:"
            java.lang.String r0 = r5.getLocalizedMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "DeviceFeatureServiceImpl"
            X.C0HZA.LJ(r0, r1)
        Lab:
            java.lang.String r11 = X.C0HW1.LIZIZ(r6)
            com.bytedance.android.service.manager.PushServiceManager r0 = com.bytedance.android.service.manager.PushServiceManager.get()
            com.bytedance.android.service.manager.alive.monitor.AliveMonitorService r1 = r0.getAliveMonitorService()
            android.content.Context r0 = r4.LIZLLL
            boolean r16 = r1.curProcessIsFirstProcess(r0)
            r13 = r18
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449740HdZ.LIZ(boolean):X.0Hdb");
    }
}
