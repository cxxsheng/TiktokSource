package X;

import Y.ARunnableS159S0200000_25;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1116820f3l {
    public static final /* synthetic */ int LJ = 0;
    public final C1116650f3U LIZ;
    public final TransmitHandler LIZIZ;
    public final RunnableC1116840f3n LIZJ;
    public final C1116830f3m LIZLLL;

    public final void LIZJ() {
        QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZJ);
        InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w != null) {
            interfaceC1116930f3w.LJII();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0f3n] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0f3m] */
    public C1116820f3l(C1116650f3U config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XiaomiPermissionWidgetStrategy_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0f3n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
                if (interfaceC1116930f3w != null && (boolValueOf = Boolean.valueOf(interfaceC1116930f3w.isWidgetInstalled(this.a.LIZ.LIZIZ))) != null) {
                    if (boolValueOf.booleanValue()) {
                        this.a.LIZJ();
                        return;
                    }
                    Context context = C1110460etV.LIZLLL;
                    if (context != null && C439260H4f.LIZ(context)) {
                        C0HZA.LJI("XiaomiPermissionWidgetStrategy", "runnable: checkShortcutPermission success");
                        C1116820f3l c1116820f3l = this.a;
                        c1116820f3l.LIZLLL(C1110460etV.LIZLLL, c1116820f3l.LIZ.LIZIZ);
                        this.a.LIZJ();
                        return;
                    }
                    this.a.LIZIZ.postDelayed(this, 1000L);
                }
            }
        };
        this.LIZLLL = new InterfaceC1112780exF() { // from class: X.0f3m
            @Override // X.InterfaceC1112780exF
            public final void onEnterBackground() {
            }

            @Override // X.InterfaceC1112780exF
            public final void onEnterForeground() {
                boolean zIsWidgetInstalled;
                long jLIZIZ;
                InterfaceC1116930f3w interfaceC1116930f3w;
                InterfaceC1116930f3w interfaceC1116930f3w2 = C1110460etV.LIZIZ;
                if (interfaceC1116930f3w2 != null) {
                    interfaceC1116930f3w2.LJI(this);
                }
                Context context = C1110460etV.LIZLLL;
                if (context != null && (interfaceC1116930f3w = C1110460etV.LIZIZ) != null) {
                    interfaceC1116930f3w.LIZJ(context);
                }
                C1116820f3l c1116820f3l = this.LIZ;
                if (c1116820f3l.LIZ.LIZ) {
                    c1116820f3l.LIZJ();
                    boolean zLIZ = C439260H4f.LIZ(context);
                    InterfaceC1116930f3w interfaceC1116930f3w3 = C1110460etV.LIZIZ;
                    boolean z = false;
                    if (interfaceC1116930f3w3 == null) {
                        zIsWidgetInstalled = false;
                    } else {
                        zIsWidgetInstalled = interfaceC1116930f3w3.isWidgetInstalled(this.LIZ.LIZ.LIZIZ);
                    }
                    if (zLIZ && !zIsWidgetInstalled) {
                        C1116820f3l c1116820f3l2 = this.LIZ;
                        c1116820f3l2.LIZLLL(C1110460etV.LIZLLL, c1116820f3l2.LIZ.LIZIZ);
                    }
                    C1116820f3l c1116820f3l3 = this.LIZ;
                    Context context2 = C1110460etV.LIZLLL;
                    c1116820f3l3.getClass();
                    if (context2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC1116930f3w interfaceC1116930f3w4 = C1110460etV.LIZIZ;
                        if (interfaceC1116930f3w4 == null) {
                            jLIZIZ = 0;
                        } else {
                            jLIZIZ = interfaceC1116930f3w4.LIZIZ();
                        }
                        long j = jCurrentTimeMillis - jLIZIZ;
                        if (j < 180000) {
                            z = true;
                        }
                        C0HZA.LJI("XiaomiPermissionWidgetStrategy", Intrinsics.stringPlus("checkTimeAndHandleResult: result: ", Boolean.valueOf(z)));
                        if (j < 180000) {
                            c1116820f3l3.LIZIZ.postDelayed(new ARunnableS159S0200000_25(c1116820f3l3, context2, 2), 100L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean zLIZ2 = C439260H4f.LIZ(context);
                C0HZA.LJI("XiaomiPermissionWidgetStrategy", Intrinsics.stringPlus("User shortcut permissions: ", Boolean.valueOf(zLIZ2)));
                if (!zLIZ2) {
                    return;
                }
                this.LIZ.LIZIZ(700L, null, context);
            }
        };
    }

    public final void LIZLLL(Context context, String key) {
        Class<?> clsLJIIIIZZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intent intent = new Intent();
        intent.setAction("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED");
        int i = Build.VERSION.SDK_INT;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w != null && (clsLJIIIIZZ = interfaceC1116930f3w.LJIIIIZZ(key)) != null && context != null) {
            if (i >= 26) {
                try {
                    AppWidgetManager.getInstance(context).requestPinAppWidget(new ComponentName(context, clsLJIIIIZZ), null, broadcast);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.w.gu.xiaomi.XiaomiPermissionWidgetStrategy", "tryRequestPinWidget", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            InterfaceC1116860f3p interfaceC1116860f3p = this.LIZ.LJIIIZ;
            if (interfaceC1116860f3p != null) {
                interfaceC1116860f3p.LIZLLL();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ");
        sb.append(key);
        sb.append(" widget provider failed. provider not registered.");
        C0HZA.LJI("XiaomiPermissionWidgetStrategy", StringBuilderCache.release(sb));
    }

    public final void LIZ(Context context, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            InterfaceC1116860f3p interfaceC1116860f3p = this.LIZ.LJIIIZ;
            if (interfaceC1116860f3p != null) {
                interfaceC1116860f3p.LIZJ();
            }
            ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this, context, 20);
            String str = this.LIZ.LJIIIIZZ;
            if (str.length() == 0) {
                aLambdaS550S0200000_25.invoke();
                return;
            }
            InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
            if (interfaceC1116930f3w == null) {
                return;
            }
            interfaceC1116930f3w.LJ(context, str, new ALambdaS856S0100000_25(aLambdaS550S0200000_25, (Function0<Unit>) 88));
            return;
        }
        InterfaceC1116860f3p interfaceC1116860f3p2 = this.LIZ.LJIIIZ;
        if (interfaceC1116860f3p2 == null) {
            return;
        }
        interfaceC1116860f3p2.LIZIZ();
    }

    public final void LIZIZ(long j, Bundle bundle, Context context) {
        if (context == null) {
            return;
        }
        LIZLLL(context, this.LIZ.LIZIZ);
        C0HZA.LJI("XiaomiPermissionWidgetStrategy", Intrinsics.stringPlus("tryRequestPinWidget: config: ", this.LIZ));
        this.LIZIZ.postDelayed(new ARunnableS159S0200000_25(context, bundle, this, 3), j);
    }
}
