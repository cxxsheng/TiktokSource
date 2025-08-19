package X;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.NotificationShowMonitor;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449670HdS implements InterfaceC449700HdV, Observer {
    public Context a;
    public boolean b;
    public boolean c;
    public Map<String, C449090HcW> d;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean j;
    public boolean k;
    public final Object e = new Object();
    public final AtomicBoolean i = new AtomicBoolean(false);

    public final LocalSettings LIZIZ() {
        return (LocalSettings) C0HTK.LIZ(this.a, LocalSettings.class);
    }

    public final boolean LIZ() {
        if (ContextCompat.checkSelfPermission(this.a, "android.permission.POST_NOTIFICATIONS") == 0) {
            C0HZA.LIZIZ("PushNotificationManager", "dynamicRequestNotificationPermission:cur has permission, do nothing");
            return false;
        }
        if (ActivityLifecycleObserver.getIns().isBackGround()) {
            C0HZA.LIZIZ("PushNotificationManager", "dynamicRequestNotificationPermission:cur is in background,do nothing");
            return false;
        }
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity != null) {
            C0HZA.LIZIZ("PushNotificationManager", "dynamicRequestNotificationPermission:cur not has permission, start request permission");
            ActivityCompat.requestPermissions(topActivity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 61519);
            return true;
        }
        C0HZA.LIZIZ("PushNotificationManager", "dynamicRequestNotificationPermission:topActivity is null,do nothing");
        return false;
    }

    public final void LIZJ(Context context) {
        boolean z;
        this.a = context;
        boolean z2 = true;
        if (context.getApplicationInfo().targetSdkVersion >= 33) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (Build.VERSION.SDK_INT < 33) {
            z2 = false;
        }
        this.c = z2;
        new ArrayList();
        if (this.c) {
            C0HBG.LIZ().addObserver(this);
        }
        C0HD7.LIZ(new Runnable() { // from class: X.0HdQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                C449670HdS c449670HdS = this.a;
                c449670HdS.g = ((PushOnlineSettings) C0HTK.LIZ(c449670HdS.a, PushOnlineSettings.class)).LJJIJIL();
                c449670HdS.k = ((PushOnlineSettings) C0HTK.LIZ(c449670HdS.a, PushOnlineSettings.class)).LJJJZ().LIZ;
                c449670HdS.f = c449670HdS.LIZIZ().LJII();
                boolean z4 = C448290HbE.LIZ().LIZ;
                c449670HdS.h = z4;
                if (!c449670HdS.c && !c449670HdS.g && !z4 && !c449670HdS.k) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                c449670HdS.j = z3;
                if (this.a.j) {
                    C0HZA.LIZIZ("PushNotificationManager", "start hook NotificationManager");
                    final C449670HdS c449670HdS2 = this.a;
                    c449670HdS2.getClass();
                    try {
                        if (!c449670HdS2.i.getAndSet(true)) {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.NotificationManager");
                            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sService");
                            declaredField.setAccessible(true);
                            if (Build.VERSION.SDK_INT >= 24) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getService", new Class[0]), null, new Object[0]);
                                final Object obj = declaredField.get(null);
                                declaredField.set(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.INotificationManager")}, new InvocationHandler(obj, c449670HdS2) { // from class: X.0HdR
                                    public final Object a;
                                    public final InterfaceC449700HdV b;

                                    {
                                        this.a = obj;
                                        this.b = c449670HdS2;
                                    }

                                    @Override // java.lang.reflect.InvocationHandler
                                    public final Object invoke(Object obj2, Method method, Object[] objArr) {
                                        InterfaceC449700HdV interfaceC449700HdV = this.b;
                                        Object obj3 = this.a;
                                        C449670HdS c449670HdS3 = (C449670HdS) interfaceC449700HdV;
                                        c449670HdS3.getClass();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("proxyMethodInvoke:");
                                        sb.append(method.getName());
                                        C0HZA.LIZIZ("PushNotificationManager", StringBuilderCache.release(sb));
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            if (TextUtils.equals(method.getName(), "createNotificationChannels")) {
                                                if (c449670HdS3.g) {
                                                    try {
                                                        Object obj4 = objArr[1];
                                                        for (NotificationChannel notificationChannel : (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj4.getClass().getDeclaredMethod("getList", new Class[0]), obj4, new Object[0])) {
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("create channel:");
                                                            sb2.append(notificationChannel.getId());
                                                            sb2.append(" ");
                                                            sb2.append((Object) notificationChannel.getName());
                                                            C0HZA.LIZIZ("PushNotificationManager", StringBuilderCache.release(sb2));
                                                            C0HZ3.LJIJJLI.LJI().LJIILLIIL(notificationChannel);
                                                        }
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.b.pus.no.PushNotificationManager", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                        C0HZA.LJFF("PushNotificationManager", "error when parse notification channel ", th);
                                                    }
                                                }
                                                if (c449670HdS3.c) {
                                                    boolean zAutoRequestNotificationPermission = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.autoRequestNotificationPermission();
                                                    if (c449670HdS3.b) {
                                                        if (zAutoRequestNotificationPermission && !c449670HdS3.LIZ()) {
                                                            c449670HdS3.LIZIZ().LJJJJL(true);
                                                        }
                                                    } else if (zAutoRequestNotificationPermission) {
                                                        C0HZA.LIZIZ("PushNotificationManager", "app allow request notification permission automatically, do nothing");
                                                    } else if (ToolUtils.LIZLLL(c449670HdS3.a) != 1 && !ToolUtils.LJIJJ(c449670HdS3.a) && !c449670HdS3.f) {
                                                        C0HZA.LIZIZ("PushNotificationManager", "app not has popped notification permission popup,so block channel create until app allow popup permission request");
                                                        try {
                                                            Object obj5 = objArr[1];
                                                            List<NotificationChannel> list = (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj5.getClass().getDeclaredMethod("getList", new Class[0]), obj5, new Object[0]);
                                                            synchronized (c449670HdS3.e) {
                                                                if (c449670HdS3.d == null) {
                                                                    c449670HdS3.d = c449670HdS3.LIZIZ().LLF();
                                                                }
                                                                for (NotificationChannel notificationChannel2 : list) {
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("add <");
                                                                    sb3.append(notificationChannel2.getId());
                                                                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                                    sb3.append((Object) notificationChannel2.getName());
                                                                    sb3.append("> to cache after app allow pop permission request window");
                                                                    C0HZA.LIZIZ("PushNotificationManager", StringBuilderCache.release(sb3));
                                                                    if (!c449670HdS3.d.containsKey(notificationChannel2.getId())) {
                                                                        c449670HdS3.d.put(notificationChannel2.getId(), new C449090HcW(notificationChannel2));
                                                                    }
                                                                }
                                                                c449670HdS3.LIZIZ().LJJIJ(c449670HdS3.d);
                                                            }
                                                            return null;
                                                        } catch (Throwable th2) {
                                                            CatcherTrace.reportThrowable(th2, "c.b.pus.no.PushNotificationManager", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                            C0HZA.LJFF("PushNotificationManager", "error when parse notification channel ", th2);
                                                            return null;
                                                        }
                                                    }
                                                }
                                            } else if (TextUtils.equals(method.getName(), "enqueueNotificationWithTag") && (c449670HdS3.h || c449670HdS3.k)) {
                                                try {
                                                    if (!NotificationShowMonitor.inst().onNotificationShow((String) objArr[2], ((Integer) objArr[3]).intValue(), (Notification) objArr[4])) {
                                                        return null;
                                                    }
                                                } catch (Throwable th3) {
                                                    CatcherTrace.reportThrowable(th3, "c.b.pus.no.PushNotificationManager", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                    C0HZA.LJFF("PushNotificationManager", "try  call monitor empty method in proxy error: ", th3);
                                                }
                                            }
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, objArr);
                                    }
                                }));
                                C0HZA.LIZIZ("PushNotificationManager", "success hook NotificationManager");
                            } else {
                                C0HZA.LIZIZ("PushNotificationManager", "hook notification manager failed because Build.VERSION.SDK_INT<Build.VERSION_CODES.N");
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.no.PushNotificationManager", "hookNotificationManager", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error when hook NotificationManager:");
                        sb.append(th.getMessage());
                        C0HZA.LJ("PushNotificationManager", StringBuilderCache.release(sb));
                        C441590HDe.LIZ(th, "error when hook NotificationManager");
                    }
                    NotificationShowMonitor.inst().init();
                }
            }
        });
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (!((Boolean) obj).booleanValue() && this.c && this.b && LIZIZ().LJJIIZI() && LIZ()) {
            LIZIZ().LJJJJL(false);
        }
    }
}
