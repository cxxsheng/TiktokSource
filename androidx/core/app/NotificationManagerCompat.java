package androidx.core.app;

import O.O;
import X.C2214801BfX;
import X.C2215281BgJ;
import X.C2215291BgK;
import X.C2215301BgL;
import X.C2215311BgM;
import X.C2215321BgN;
import X.C2215331BgO;
import X.C2215341BgP;
import X.C2215351BgQ;
import X.C2215361BgR;
import X.C2220891BpM;
import X.InterfaceC1791710wcI;
import X.ServiceConnectionC1791650wcC;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes43.dex */
public final class NotificationManagerCompat {
    public static final String OP_POST_NOTIFICATION = "OP_POST_NOTIFICATION";
    public static String sEnabledNotificationListeners;
    public static ServiceConnectionC1791650wcC sSideChannelManager;
    public final Context mContext;
    public final NotificationManager mNotificationManager;
    public static final Object sEnabledNotificationListenersLock = new Object();
    public static Set<String> sEnabledNotificationListenerPackages = new HashSet();
    public static final Object sLock = new Object();

    /* renamed from: androidx_core_app_NotificationManagerCompat_-181682982_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m74x6d8e9d44(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-181682982);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    /* renamed from: androidx_core_app_NotificationManagerCompat_-689626925_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m75x9f3834cd(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-689626925));
        extraInfo.setHashTokenValue(-689626925);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public void cancelAll() {
        this.mNotificationManager.cancelAll();
    }

    public List<StatusBarNotification> getActiveNotifications() {
        return C2214801BfX.LIZ(this.mNotificationManager);
    }

    public int getCurrentInterruptionFilter() {
        return C2214801BfX.LIZIZ(this.mNotificationManager);
    }

    public int getImportance() {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2215331BgO.LIZIZ(this.mNotificationManager);
        }
        return -1000;
    }

    public boolean canUseFullScreenIntent() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return true;
        }
        if (i < 34) {
            if (m75x9f3834cd(this.mContext, "android.permission.USE_FULL_SCREEN_INTENT") == 0) {
                return true;
            }
            return false;
        }
        return C2215351BgQ.LIZ(this.mNotificationManager);
    }

    public List<NotificationChannelGroup> getNotificationChannelGroups() {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2215291BgK.LJIIIZ(this.mNotificationManager);
        }
        return Collections.emptyList();
    }

    public List<NotificationChannel> getNotificationChannels() {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2215291BgK.LJIIJ(this.mNotificationManager);
        }
        return Collections.emptyList();
    }

    public List<C2220891BpM> getNotificationChannelsCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            List<NotificationChannel> notificationChannels = getNotificationChannels();
            if (!notificationChannels.isEmpty()) {
                ArrayList arrayList = new ArrayList(notificationChannels.size());
                Iterator<NotificationChannel> it = notificationChannels.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C2220891BpM(it.next()));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    public boolean areNotificationsEnabled() {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2215331BgO.LIZ(this.mNotificationManager);
        }
        Object systemService = this.mContext.getSystemService("appops");
        ApplicationInfo applicationInfo = this.mContext.getApplicationInfo();
        String packageName = this.mContext.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppOpsManager.class.getName());
            Class<?> cls = Integer.TYPE;
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("checkOpNoThrow", cls, cls, String.class), systemService, new Object[]{Integer.valueOf(((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField(OP_POST_NOTIFICATION).get(Integer.class)).intValue()), Integer.valueOf(i), packageName})).intValue() == 0) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public List<C2215281BgJ> getNotificationChannelGroupsCompat() {
        List<NotificationChannel> notificationChannels;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            List<NotificationChannelGroup> notificationChannelGroups = getNotificationChannelGroups();
            if (!notificationChannelGroups.isEmpty()) {
                if (i >= 28) {
                    notificationChannels = Collections.emptyList();
                } else {
                    notificationChannels = getNotificationChannels();
                }
                ArrayList arrayList = new ArrayList(notificationChannelGroups.size());
                for (NotificationChannelGroup notificationChannelGroup : notificationChannelGroups) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        arrayList.add(new C2215281BgJ(notificationChannelGroup));
                    } else {
                        arrayList.add(new C2215281BgJ(notificationChannelGroup, notificationChannels));
                    }
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    public static NotificationManagerCompat from(Context context) {
        return new NotificationManagerCompat(context);
    }

    public void createNotificationChannel(C2220891BpM c2220891BpM) {
        createNotificationChannel(c2220891BpM.LIZ());
    }

    public NotificationManagerCompat(Context context) {
        this.mContext = context;
        this.mNotificationManager = (NotificationManager) context.getSystemService("notification");
    }

    public void cancel(int i) {
        cancel(null, i);
    }

    public void createNotificationChannel(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LIZ(this.mNotificationManager, notificationChannel);
        }
    }

    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LIZIZ(this.mNotificationManager, notificationChannelGroup);
        }
    }

    public void createNotificationChannelGroups(List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LIZJ(this.mNotificationManager, list);
        }
    }

    public void createNotificationChannels(List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LIZLLL(this.mNotificationManager, list);
        }
    }

    public void deleteNotificationChannel(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LJ(this.mNotificationManager, str);
        }
    }

    public void deleteNotificationChannelGroup(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215291BgK.LJFF(this.mNotificationManager, str);
        }
    }

    public NotificationChannel getNotificationChannel(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2215291BgK.LJIIIIZZ(this.mNotificationManager, str);
        }
        return null;
    }

    public static boolean useSideChannelForNotification(Notification notification) {
        Bundle extras = NotificationCompat.getExtras(notification);
        if (extras != null && extras.getBoolean("android.support.useSideChannel")) {
            return true;
        }
        return false;
    }

    public void createNotificationChannelGroup(C2215281BgJ c2215281BgJ) {
        NotificationChannelGroup notificationChannelGroupLIZ;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            c2215281BgJ.getClass();
            notificationChannelGroupLIZ = null;
        } else {
            notificationChannelGroupLIZ = C2215301BgL.LIZ(c2215281BgJ.LIZ, c2215281BgJ.LIZIZ);
            if (i >= 28) {
                C2215321BgN.LIZJ(notificationChannelGroupLIZ, c2215281BgJ.LIZJ);
            }
        }
        createNotificationChannelGroup(notificationChannelGroupLIZ);
    }

    public C2220891BpM getNotificationChannelCompat(String str) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = getNotificationChannel(str)) != null) {
            return new C2220891BpM(notificationChannel);
        }
        return null;
    }

    public void notify(List<C2215361BgR> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).getClass();
            notify(null, 0, null);
        }
    }

    private void pushSideChannelQueue(InterfaceC1791710wcI interfaceC1791710wcI) {
        synchronized (sLock) {
            if (sSideChannelManager == null) {
                sSideChannelManager = new ServiceConnectionC1791650wcC(this.mContext.getApplicationContext());
            }
            sSideChannelManager.b.obtainMessage(0, interfaceC1791710wcI).sendToTarget();
        }
    }

    public void createNotificationChannelsCompat(List<C2220891BpM> list) {
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<C2220891BpM> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().LIZ());
            }
            C2215291BgK.LIZLLL(this.mNotificationManager, arrayList);
        }
    }

    public NotificationChannelGroup getNotificationChannelGroup(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return C2215341BgP.LIZ(this.mNotificationManager, str);
        }
        if (i >= 26) {
            for (NotificationChannelGroup notificationChannelGroup : getNotificationChannelGroups()) {
                if (C2215291BgK.LJII(notificationChannelGroup).equals(str)) {
                    return notificationChannelGroup;
                }
            }
        }
        return null;
    }

    public C2215281BgJ getNotificationChannelGroupCompat(String str) {
        NotificationChannelGroup notificationChannelGroup;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            NotificationChannelGroup notificationChannelGroup2 = getNotificationChannelGroup(str);
            if (notificationChannelGroup2 != null) {
                return new C2215281BgJ(notificationChannelGroup2);
            }
            return null;
        }
        if (i >= 26 && (notificationChannelGroup = getNotificationChannelGroup(str)) != null) {
            return new C2215281BgJ(notificationChannelGroup, getNotificationChannels());
        }
        return null;
    }

    public static Set<String> getEnabledListenerPackages(Context context) {
        Set<String> set;
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (sEnabledNotificationListenersLock) {
            if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
                if (!strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equals(sEnabledNotificationListeners)) {
                    String[] strArrSplit = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.split(Constants.COLON_SEPARATOR, -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(m74x6d8e9d44(componentNameUnflattenFromString));
                        }
                    }
                    sEnabledNotificationListenerPackages = hashSet;
                    sEnabledNotificationListeners = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                }
                set = sEnabledNotificationListenerPackages;
            } else {
                set = sEnabledNotificationListenerPackages;
            }
        }
        return set;
    }

    public void createNotificationChannelGroupsCompat(List<C2215281BgJ> list) {
        NotificationChannelGroup notificationChannelGroupLIZ;
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            for (C2215281BgJ c2215281BgJ : list) {
                int i = Build.VERSION.SDK_INT;
                if (i < 26) {
                    c2215281BgJ.getClass();
                    notificationChannelGroupLIZ = null;
                } else {
                    notificationChannelGroupLIZ = C2215301BgL.LIZ(c2215281BgJ.LIZ, c2215281BgJ.LIZIZ);
                    if (i >= 28) {
                        C2215321BgN.LIZJ(notificationChannelGroupLIZ, c2215281BgJ.LIZJ);
                    }
                }
                arrayList.add(notificationChannelGroupLIZ);
            }
            C2215291BgK.LIZJ(this.mNotificationManager, arrayList);
        }
    }

    public void deleteUnlistedNotificationChannels(Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (NotificationChannel notificationChannel : C2215291BgK.LJIIJ(this.mNotificationManager)) {
                if (!collection.contains(C2215291BgK.LJI(notificationChannel)) && (Build.VERSION.SDK_INT < 30 || !collection.contains(C2215311BgM.LIZIZ(notificationChannel)))) {
                    C2215291BgK.LJ(this.mNotificationManager, C2215291BgK.LJI(notificationChannel));
                }
            }
        }
    }

    public NotificationManagerCompat(NotificationManager notificationManager, Context context) {
        this.mContext = context;
        this.mNotificationManager = notificationManager;
    }

    public void cancel(String str, int i) {
        this.mNotificationManager.cancel(str, i);
    }

    public void notify(int i, Notification notification) {
        notify(null, i, notification);
    }

    public NotificationChannel getNotificationChannel(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C2215311BgM.LIZ(this.mNotificationManager, str, str2);
        }
        return getNotificationChannel(str);
    }

    public C2220891BpM getNotificationChannelCompat(String str, String str2) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = getNotificationChannel(str, str2)) != null) {
            return new C2220891BpM(notificationChannel);
        }
        return null;
    }

    public void notify(final String str, final int i, final Notification notification) {
        if (useSideChannelForNotification(notification)) {
            final String packageName = this.mContext.getPackageName();
            pushSideChannelQueue(new InterfaceC1791710wcI(packageName, i, str, notification) { // from class: X.0wcJ
                public final String LIZ;
                public final int LIZIZ;
                public final String LIZJ;
                public final Notification LIZLLL;

                public final String toString() {
                    return O.C("NotifyTask[packageName:", this.LIZ, ", id:", Integer.valueOf(this.LIZIZ), ", tag:", this.LIZJ, "]");
                }

                @Override // X.InterfaceC1791710wcI
                public final void LIZ(InterfaceC1791680wcF interfaceC1791680wcF) {
                    interfaceC1791680wcF.LLIZLLLIL(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
                }

                {
                    this.LIZ = packageName;
                    this.LIZIZ = i;
                    this.LIZJ = str;
                    this.LIZLLL = notification;
                }
            });
            this.mNotificationManager.cancel(str, i);
            return;
        }
        this.mNotificationManager.notify(str, i, notification);
    }
}
