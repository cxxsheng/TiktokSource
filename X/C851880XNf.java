package X;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayCollector;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.ReplayIO;
import com.bytedance.android.replay.business.screencapter.ScreenCaptureHelper;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.ReplayViewNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851880XNf {
    public static final C851880XNf LIZJ = new C851880XNf();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final ConcurrentLinkedQueue<C0XNU> LIZIZ = new ConcurrentLinkedQueue<>();

    public static void LIZ(C0XNU collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        if (LIZ.get()) {
            ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = ReplayCollector.LIZ;
            ReplayCollector.LIZ(collector);
        } else {
            LIZIZ.add(collector);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [X.0XNk, android.content.BroadcastReceiver] */
    public static void LJ(C851900XNh replayConfig) {
        String str;
        int i;
        Unit unit;
        boolean z;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(replayConfig, "replayConfig");
        if (!LIZ.compareAndSet(false, true)) {
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = replayConfig.LIZLLL;
            if (function3 != null) {
                function3.invoke(4, "ReplayAndroid", "Replay init starts error , has init");
                return;
            }
            return;
        }
        Application application = ReplayContext.LIZ;
        ReplayContext.LIZ = replayConfig.LIZ;
        ReplayContext.LIZJ = replayConfig.LIZJ;
        Function3<? super Integer, ? super String, ? super String, Unit> function32 = replayConfig.LIZLLL;
        if (function32 != null) {
            ReplayContext.LIZLLL = function32;
        }
        Function0<Boolean> function0 = replayConfig.LJ;
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        ReplayContext.LJ = function0;
        Function0<Boolean> function02 = replayConfig.LIZIZ;
        Intrinsics.checkNotNullParameter(function02, "<set-?>");
        ReplayContext.LIZIZ = function02;
        C0XNM c0xnm = replayConfig.LJFF;
        Intrinsics.checkNotNullParameter(c0xnm, "<set-?>");
        ReplayContext.LJFF = c0xnm;
        C851910XNi c851910XNi = replayConfig.LJI;
        Intrinsics.checkNotNullParameter(c851910XNi, "<set-?>");
        ReplayContext.LJI = c851910XNi;
        C0XNT c0xnt = replayConfig.LJII;
        Intrinsics.checkNotNullParameter(c0xnt, "<set-?>");
        ReplayContext.LJII = c0xnt;
        if (ReplayContext.LJI.LIZ) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init registerShot");
            if (ScreenCaptureHelper.LIZ.get()) {
                ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "register failed! hasRegisterShot");
            } else {
                Application application2 = ReplayContext.LIZ;
                if (application2 == null) {
                    ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "register failed! context is null");
                } else {
                    if (Build.VERSION.SDK_INT > 28) {
                        z = true;
                    } else {
                        z = false;
                    }
                    try {
                        ContentResolver contentResolver = application2.getContentResolver();
                        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        Intrinsics.checkNotNullExpressionValue(uri2, "MediaStore.Images.Media.EXTERNAL_CONTENT_URI");
                        ScreenCaptureHelper.LIZ(contentResolver, uri, z, new C0IJX(uri2));
                        ContentResolver contentResolver2 = application2.getContentResolver();
                        Uri uri3 = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
                        Uri uri4 = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
                        Intrinsics.checkNotNullExpressionValue(uri4, "MediaStore.Images.Media.INTERNAL_CONTENT_URI");
                        ScreenCaptureHelper.LIZ(contentResolver2, uri3, z, new C0IJX(uri4));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.rep2.bu.screencapter.ScreenCaptureHelper", "registerShot", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("register failed! ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        function33.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb));
                    }
                    ScreenCaptureHelper.LIZ.set(true);
                }
            }
        }
        if (ReplayContext.LJI.LIZIZ) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init registerRecord");
            if (!ScreenCaptureHelper.LIZIZ.get()) {
                try {
                    Application application3 = ReplayContext.LIZ;
                    if (ReplayContext.LJI.LJ.LIZ && Build.VERSION.SDK_INT >= 30 && !C468620IJd.LIZIZ() && !C468620IJd.LIZ()) {
                        DisplayManager displayManager = (DisplayManager) ScreenCaptureHelper.LIZJ.getValue();
                        if (displayManager != null) {
                            C468700IJl c468700IJl = ScreenCaptureHelper.LJIIIIZZ;
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "ScreenCaptureHelper_registerRecord");
                            displayManager.registerDisplayListener(c468700IJl, transmitHandler);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                    } else {
                        ScreenCaptureHelper.LIZJ(application3);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.rep2.bu.screencapter.ScreenCaptureHelper", "registerRecord", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                ScreenCaptureHelper.LIZIZ.set(true);
            }
        }
        if (ReplayContext.LJI.LIZJ) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init OPPOFeedbackTrigger");
            C851940XNl c851940XNl = C851940XNl.LJ;
            Application application4 = ReplayContext.LIZ;
            if (application4 != null && (str = Build.MANUFACTURER) != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
                String upperCase = str.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "OPPO", false, 2, (Object) null)) {
                    synchronized (c851940XNl) {
                        if (C851940XNl.LIZIZ == null) {
                            IntentFilter intentFilter = new IntentFilter("com.oplus.ACTION_LOG_COLLECT_STATE_CHANGE");
                            try {
                                ?? r8 = new BroadcastReceiver() { // from class: X.0XNk
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context, Intent intent) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(intent);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
                                    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public static void LIZ(android.content.Intent r12) {
                                        /*
                                            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r12)
                                            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r12)
                                            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                            boolean r0 = r0.isAppBackground()
                                            if (r0 != 0) goto L6d
                                            if (r12 == 0) goto L70
                                            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                                            java.lang.String r0 = r12.getAction()
                                            boolean r0 = r1.contains(r0)
                                            if (r0 != 0) goto L27
                                            java.lang.String r0 = "onBroadcastReceiverReceive"
                                            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                                            if (r0 == 0) goto L27
                                            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
                                        L27:
                                            java.lang.String r2 = r12.getAction()
                                            if (r2 == 0) goto L70
                                            int r1 = r2.hashCode()
                                            r0 = 404869733(0x1821d265, float:2.0914984E-24)
                                            if (r1 != r0) goto L70
                                            java.lang.String r0 = "com.oplus.ACTION_LOG_COLLECT_STATE_CHANGE"
                                            boolean r0 = r2.equals(r0)
                                            if (r0 == 0) goto L70
                                            java.lang.String r0 = "state"
                                            java.lang.String r2 = r12.getStringExtra(r0)
                                            if (r2 == 0) goto L60
                                            int r1 = r2.hashCode()
                                            r0 = 2527(0x9df, float:3.541E-42)
                                            if (r1 == r0) goto L61
                                            r0 = 78159(0x1314f, float:1.09524E-40)
                                            if (r1 != r0) goto L60
                                            java.lang.String r0 = "OFF"
                                            boolean r0 = r2.equals(r0)
                                            if (r0 == 0) goto L60
                                            X.0XNl r0 = X.C851940XNl.LJ
                                            r0.LIZ()
                                        L60:
                                            return
                                        L61:
                                            java.lang.String r0 = "ON"
                                            boolean r0 = r2.equals(r0)
                                            if (r0 == 0) goto L60
                                            X.0XNl r4 = X.C851940XNl.LJ
                                            monitor-enter(r4)
                                            goto L76
                                        L6d:
                                            if (r12 == 0) goto L70
                                            goto L27
                                        L70:
                                            if (r12 == 0) goto L60
                                            r12.getAction()
                                            return
                                        L76:
                                            boolean r0 = X.C851940XNl.LIZ     // Catch: java.lang.Throwable -> La8
                                            if (r0 != 0) goto La6
                                            r0 = 1
                                            X.C851940XNl.LIZ = r0     // Catch: java.lang.Throwable -> La8
                                            X.0XNf r0 = X.C851880XNf.LIZJ     // Catch: java.lang.Throwable -> La8
                                            X.0XNY r5 = new X.0XNY     // Catch: java.lang.Throwable -> La8
                                            X.0XNn r6 = X.C851960XNn.LIZ     // Catch: java.lang.Throwable -> La8
                                            r7 = 1
                                            r8 = 0
                                            r9 = 0
                                            r12 = 28
                                            r11 = r8
                                            r5.<init>(r6, r7, r8, r9, r11, r12)     // Catch: java.lang.Throwable -> La8
                                            X.C851880XNf.LIZJ(r0, r5)     // Catch: java.lang.Throwable -> La8
                                            X.0XNm r1 = X.C851940XNl.LIZLLL     // Catch: java.lang.Throwable -> La8
                                            if (r1 == 0) goto L99
                                            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C851940XNl.LIZJ     // Catch: java.lang.Throwable -> La8
                                            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)     // Catch: java.lang.Throwable -> La8
                                        L99:
                                            X.0XNm r3 = X.RunnableC851950XNm.a     // Catch: java.lang.Throwable -> La8
                                            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = X.C851940XNl.LIZJ     // Catch: java.lang.Throwable -> La8
                                            X.0XNi r0 = com.bytedance.android.replay.ReplayContext.LJI     // Catch: java.lang.Throwable -> La8
                                            long r0 = r0.LIZLLL     // Catch: java.lang.Throwable -> La8
                                            r2.postDelayed(r3, r0)     // Catch: java.lang.Throwable -> La8
                                            X.C851940XNl.LIZLLL = r3     // Catch: java.lang.Throwable -> La8
                                        La6:
                                            monitor-exit(r4)
                                            return
                                        La8:
                                            r0 = move-exception
                                            monitor-exit(r4)
                                            throw r0
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C851930XNk.LIZ(android.content.Intent):void");
                                    }
                                };
                                int i2 = Build.VERSION.SDK_INT;
                                if (i2 >= 26) {
                                    ContextWrapper contextWrapper = new ContextWrapper(application4);
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "OppoBroadcastHelper_register");
                                    TransmitHandler transmitHandler3 = transmitHandler2;
                                    if (i2 >= 33) {
                                        i = 2;
                                    } else {
                                        i = 0;
                                    }
                                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(contextWrapper, r8, intentFilter, "com.oplus.permission.safe.LOG", transmitHandler3, i);
                                }
                                C851940XNl.LIZIZ = r8;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.rep2.uti.OppoBroadcastHelper", "reg", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        }
        if (ReplayContext.LJFF.LIZIZ) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init TouchEventCollector");
            ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = ReplayCollector.LIZ;
            ReplayCollector.LIZ(C0XNL.LIZLLL);
        }
        if (ReplayContext.LJFF.LIZ) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init ReplayViewCollector");
            ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue2 = ReplayCollector.LIZ;
            ReplayCollector.LIZ(new C0XNU() { // from class: X.0XNH
                @Override // X.C0XNU
                public final boolean LIZ(C0XNY param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    return false;
                }

                @Override // X.C0XNU
                public final String LJFF() {
                    return "ViewInfo";
                }

                @Override // X.C0XNU
                public final List<CustomLogDetailInfo> LJI() {
                    return null;
                }

                @Override // X.C0XNU
                public final boolean LJII() {
                    return true;
                }

                @Override // X.C0XNU
                public final boolean LJIIJJI(C0XNV param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    return true;
                }

                @Override // X.C0XNU
                public final boolean LJIIL(C0XNY param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    return true;
                }

                @Override // X.C0XNU
                public final List<CustomStateDetailInfo> LJIIIIZZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    Method method;
                    Object obj;
                    Object obj2 = null;
                    if (C0XNI.LIZIZ == null || C0XNI.LIZ == null) {
                        try {
                            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
                            C0XNI.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null || (method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0])) == null) {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                            } else {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                            }
                            C0XNI.LIZIZ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (ClassNotFoundException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.rep2.bu.viewinfo.rep13", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "android.view.WindowManagerGlobal not found");
                            Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("error: ");
                            sb2.append(e2.getMessage());
                            function34.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb2));
                        } catch (NoSuchMethodException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.rep2.bu.viewinfo.rep13", "in", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "WindowManagerGlobal no such method matched getInstance");
                            Function3<? super Integer, ? super String, ? super String, Unit> function35 = ReplayContext.LIZLLL;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("error: ");
                            sb3.append(e3.getMessage());
                            function35.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb3));
                        } catch (SecurityException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.rep2.bu.viewinfo.rep13", "in", "java/lang/SecurityException", ProfileManager.VERSION);
                            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "WindowManagerGlobal no such method matched getInstance");
                            Function3<? super Integer, ? super String, ? super String, Unit> function36 = ReplayContext.LIZLLL;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("error: ");
                            sb4.append(e4.getMessage());
                            function36.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb4));
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Class<?> cls = C0XNI.LIZ;
                    if (cls != null && (obj = C0XNI.LIZIZ) != null) {
                        try {
                            Field declaredField = cls.getDeclaredField("mViews");
                            declaredField.setAccessible(true);
                            Object obj3 = declaredField.get(obj);
                            if (obj3 instanceof List) {
                                obj2 = obj3;
                            }
                            List list = (List) obj2;
                            if (list != null) {
                                arrayList2.addAll(list);
                            }
                        } catch (NoSuchFieldException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.a.rep2.bu.viewinfo.rep13", "dumwin2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "WindowManagerGlobal no such field'mViews'");
                            Function3<? super Integer, ? super String, ? super String, Unit> function37 = ReplayContext.LIZLLL;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("error: ");
                            sb5.append(e5.getMessage());
                            function37.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb5));
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C0X6K((View) it.next()));
                    }
                    StringBuilder sb6 = new StringBuilder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C0X6K c0x6k = (C0X6K) it2.next();
                        sb6.append(c0x6k.toString());
                        sb6.append("\n");
                        Iterator it3 = ((ArrayList) c0x6k.LIZ).iterator();
                        while (it3.hasNext()) {
                            sb6.append(((ReplayViewNode) it3.next()).toString());
                        }
                        sb6.append("\n");
                    }
                    String string = sb6.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
                    return CollectionsKt__CollectionsJVMKt.listOf(new CustomStateDetailInfo("current_window", string));
                }

                @Override // X.C0XNU
                public final void LJ(C0XNY param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Application application5 = ReplayContext.LIZ;
                    ReplayContext.LIZLLL.invoke(4, "ReplayViewCollector", "enterHighValueSignal viewInfo");
                }

                @Override // X.C0XNU
                public final void LJIIIZ(C0XNY param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Application application5 = ReplayContext.LIZ;
                    ReplayContext.LIZLLL.invoke(4, "ReplayViewCollector", "leaveHighValueSignal viewInfo");
                }
            });
        }
        if (ReplayContext.LJFF.LJII) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay init ReplayViewActionCollector");
            ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue3 = ReplayCollector.LIZ;
            ReplayCollector.LIZ(C0XNK.LJII);
        }
        ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue4 = LIZIZ;
        if (!concurrentLinkedQueue4.isEmpty()) {
            List<C0XNU> list = CollectionsKt___CollectionsKt.toList(concurrentLinkedQueue4);
            concurrentLinkedQueue4.clear();
            for (C0XNU it : list) {
                ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue5 = ReplayCollector.LIZ;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                ReplayCollector.LIZ(it);
            }
        }
    }

    public static void LIZJ(C851880XNf c851880XNf, final C0XNY param) {
        Object objCreateFailure;
        c851880XNf.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Replay collect info starts by ");
        sb.append(param.LIZ);
        sb.append(' ');
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(' ');
        sb.append(Looper.myLooper());
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        synchronized (ReplayCollector.LJI) {
            if (ReplayContext.LJ.invoke().booleanValue() && ReplayContext.LIZ != null) {
                ReplayCollector.LJFF = Math.max(ReplayCollector.LJFF, param.LIZ.getPriority());
                if (C437320Gyd.LIZ()) {
                    ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay is low memory");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - ReplayCollector.LIZLLL < PageSessionHandleDelay.DEFAULT) {
                    ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay just collectInfo 3s ago");
                    return;
                }
                ReplayCollector.LIZLLL = jCurrentTimeMillis;
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    ((Handler) ReplayCollector.LIZJ.getValue()).post(new Runnable() { // from class: X.0XNZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure2;
                            Application application = ReplayContext.LIZ;
                            try {
                                ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = ReplayCollector.LIZ;
                                ReplayCollector.LIZIZ(param);
                                objCreateFailure2 = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.rep2.ReplayCollector$collectInfo$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                            }
                            Result.m1873isSuccessimpl(objCreateFailure2);
                        }
                    });
                } else {
                    try {
                        ReplayCollector.LIZIZ(param);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.rep2.ReplayCollector", "col1i", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                    }
                    Result.m1873isSuccessimpl(objCreateFailure);
                }
                return;
            }
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay is not enabled");
        }
    }

    public static void LIZLLL(final C0XNV param, final InterfaceC851860XNd interfaceC851860XNd) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(param, "param");
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Replay dump starts by ");
        sb.append(param.LIZ);
        sb.append(' ');
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(' ');
        sb.append(Looper.myLooper());
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        synchronized (ReplayCollector.LJI) {
            if (ReplayContext.LJ.invoke().booleanValue() && ReplayContext.LIZ != null) {
                if (param.LIZ.getPriority() < ReplayCollector.LJFF) {
                    Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("优先级低， trigger = ");
                    sb2.append(param.LIZ.getTag());
                    sb2.append(' ');
                    sb2.append(param.LIZ.getPriority());
                    function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
                    return;
                }
                ReplayCollector.LJFF = -1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - ReplayCollector.LJ < PageSessionHandleDelay.DEFAULT) {
                    ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay just dumped 3s ago");
                    if (interfaceC851860XNd != null) {
                        interfaceC851860XNd.LIZ(new C502040Jfj("Replay just dumped 3s ago", null, false, 6));
                    }
                    return;
                }
                ReplayCollector.LJ = jCurrentTimeMillis;
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    ((Handler) ReplayCollector.LIZJ.getValue()).post(new Runnable() { // from class: X.0XNb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure2;
                            Application application = ReplayContext.LIZ;
                            try {
                                ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = ReplayCollector.LIZ;
                                ReplayCollector.LIZJ(param, interfaceC851860XNd);
                                objCreateFailure2 = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.rep2.ReplayCollector$dump$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                            }
                            Result.m1873isSuccessimpl(objCreateFailure2);
                        }
                    });
                } else {
                    try {
                        ReplayCollector.LIZJ(param, interfaceC851860XNd);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.rep2.ReplayCollector", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                    }
                    Result.m1873isSuccessimpl(objCreateFailure);
                }
                return;
            }
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "Replay is not enabled");
            if (interfaceC851860XNd != null) {
                interfaceC851860XNd.LIZ(new C502040Jfj("Replay is not enabled", null, false, 6));
            }
        }
    }

    public final void LIZIZ(final C0KUW uploadType, InterfaceC851870XNe trigger, Set collectors, final String uploadId) {
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(collectors, "collectors");
        Intrinsics.checkNotNullParameter(uploadId, "uploadId");
        C0XNY c0xny = new C0XNY(trigger, false, null, 0L, collectors, 12);
        LIZJ(this, c0xny);
        final C0XNV c0xnv = new C0XNV(c0xny.LIZ, c0xny.LIZJ, null, c0xny.LIZLLL, 4);
        LIZLLL(c0xnv, new InterfaceC851860XNd() { // from class: X.0XNg
            public final /* synthetic */ String LIZLLL = "";

            @Override // X.InterfaceC851860XNd
            public final void LIZ(C502040Jfj result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC851860XNd
            public final void LIZIZ(C502040Jfj result) {
                boolean z;
                Function2<? super String, ? super Map<String, String>, Unit> function2;
                Intrinsics.checkNotNullParameter(result, "result");
                ArrayList arrayList = new ArrayList();
                File file = result.LIZIZ;
                if (file != null) {
                    arrayList.add(file);
                }
                C0KUW uploadType2 = uploadType;
                InterfaceC851870XNe trigger2 = c0xnv.LIZ;
                String uploadId2 = uploadId;
                String extra = this.LIZLLL;
                Intrinsics.checkNotNullParameter(uploadType2, "uploadType");
                Intrinsics.checkNotNullParameter(trigger2, "trigger");
                Intrinsics.checkNotNullParameter(uploadId2, "uploadId");
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (ReplayContext.LIZ == null) {
                    ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay upload failed because of applicationContext is null");
                    return;
                }
                C0XNT c0xnt = ReplayContext.LJII;
                int i = c0xnt.LIZ;
                String str = c0xnt.LIZIZ;
                long j = c0xnt.LIZJ;
                String str2 = c0xnt.LIZLLL;
                int i2 = c0xnt.LJ;
                ArrayList arrayList2 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadReplayDataByFiles starts, uploadType=");
                sb.append(uploadType2);
                sb.append(", trigger=");
                sb.append(trigger2);
                sb.append(", clientType=");
                sb.append(i);
                sb.append(", files=");
                sb.append(arrayList);
                sb.append(", did=");
                sb.append(str);
                sb.append(", uploadId=");
                sb.append(uploadId2);
                sb.append(", updateVersionCode=");
                sb.append(j);
                sb.append(", channel=");
                sb.append(str2);
                sb.append(", cpu=");
                sb.append(i2);
                sb.append(", extra=");
                sb.append(extra);
                function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((z || j == 0) && (function2 = ReplayContext.LIZJ) != null) {
                    function2.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("upload_type", uploadType2.getTypeName()), TuplesKt.to("trigger", trigger2.getTag()), TuplesKt.to("enter_from", "by_file"), TuplesKt.to("result", "not init")));
                }
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    if (file2.exists() && !linkedHashSet.contains(file2)) {
                        linkedHashSet.add(file2);
                        arrayList2.add(new C851920XNj(file2, "", i3));
                        i3++;
                    }
                }
                if (arrayList2.isEmpty()) {
                    ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay matchReplayData failed: no valid files found");
                    Function2<? super String, ? super Map<String, String>, Unit> function22 = ReplayContext.LIZJ;
                    if (function22 == null) {
                        return;
                    }
                    function22.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("trigger", trigger2.getTag()), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("trigger", trigger2.getTag()), TuplesKt.to("upload_type", uploadType2.getTypeName()), TuplesKt.to("enter_from", "by_file"), TuplesKt.to("replay_count", String.valueOf(arrayList2.size())), TuplesKt.to("result", "failed_no_file")));
                    return;
                }
                try {
                    try {
                        C851990XNq.LIZ(new C851980XNp(i, uploadId2, uploadType2, trigger2, str, j, str2, i2, extra, arrayList2), "by_file");
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.a.rep2.ReplayService", "uploadReplayDataByFiles", "java/lang/Exception", ProfileManager.VERSION);
                        Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Replay upload failed because of ");
                        sb2.append(e.getMessage());
                        function32.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb2));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        });
    }

    public static boolean LJFF(C0KUW uploadType, InterfaceC851870XNe trigger, List fileList, String uploadId) {
        boolean z;
        File file;
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(uploadId, "uploadId");
        if (ReplayContext.LIZ == null) {
            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay upload failed because of applicationContext is null");
            return false;
        }
        C0XNT c0xnt = ReplayContext.LJII;
        int i = c0xnt.LIZ;
        String str = c0xnt.LIZIZ;
        long j = c0xnt.LIZJ;
        String str2 = c0xnt.LIZLLL;
        int i2 = c0xnt.LJ;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && j != 0) {
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadReplayDataByFileNames starts, uploadType=");
            sb.append(uploadType);
            sb.append(", trigger=");
            sb.append(trigger);
            sb.append(", clientType=");
            sb.append(i);
            sb.append(", fileList=");
            sb.append(fileList);
            sb.append(", did=");
            sb.append(str);
            sb.append(", uploadId=");
            sb.append(uploadId);
            sb.append(", updateVersionCode=");
            sb.append(j);
            sb.append(", channel=");
            sb.append(str2);
            sb.append(", cpu=");
            sb.append(i2);
            sb.append(", extra=");
            sb.append("");
            function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
            Iterator it = fileList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String fileName = (String) pair.getFirst();
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                ReplayIO.f.getClass();
                try {
                    File fileLJFF = ReplayIO.LJFF();
                    String tag = trigger.getTag();
                    if (tag == null) {
                        tag = "screen_shot";
                    }
                    file = new File(fileLJFF, tag);
                } catch (Throwable th) {
                    th = th;
                }
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                    File file2 = null;
                    for (File f : fileArrListFiles) {
                        ReplayIO.f.getClass();
                        byte[] bytes = fileName.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                        String strEncodeToString = Base64.encodeToString(bytes, 2);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "Base64.encodeToString(th…s.UTF_8), Base64.NO_WRAP)");
                        Intrinsics.checkNotNullExpressionValue(f, "f");
                        String name = f.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "f.name");
                        try {
                            if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) strEncodeToString, false, 2, (Object) null)) {
                                file2 = f;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.b.a.rep2.rep11", "matrep4d", "java/lang/Throwable", ProfileManager.VERSION);
                            Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("matchReplayData file failed: ");
                            sb2.append(th.getMessage());
                            function32.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb2));
                            Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Replay matchReplayData failed for fileName = ");
                            sb3.append((String) pair.getFirst());
                            sb3.append(" because of file not exists");
                            function33.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb3));
                        }
                    }
                    if (file2 != null && file2.exists()) {
                        if (linkedHashSet.contains(file2)) {
                            Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Replay matchReplayData skipped for fileName = ");
                            sb4.append((String) pair.getFirst());
                            sb4.append(" because file already processed");
                            function34.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb4));
                        } else {
                            linkedHashSet.add(file2);
                            arrayList.add(new C851920XNj(file2, (String) pair.getSecond(), i3));
                            i3++;
                        }
                    }
                }
                Function3<? super Integer, ? super String, ? super String, Unit> function332 = ReplayContext.LIZLLL;
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("Replay matchReplayData failed for fileName = ");
                sb32.append((String) pair.getFirst());
                sb32.append(" because of file not exists");
                function332.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb32));
            }
            if (arrayList.isEmpty()) {
                ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay matchReplayData failed: no valid files found");
                Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
                if (function2 != null) {
                    function2.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("trigger", trigger.getTag()), TuplesKt.to("upload_type", uploadType.getTypeName()), TuplesKt.to("enter_from", "by_file"), TuplesKt.to("replay_count", String.valueOf(arrayList.size())), TuplesKt.to("result", "failed_no_file")));
                    return false;
                }
                return false;
            }
            try {
            } catch (Exception e) {
                e = e;
            }
            try {
                C851990XNq.LIZ(new C851980XNp(i, uploadId, uploadType, trigger, str, j, str2, i2, "", arrayList), "by_file");
                return true;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.rep2.ReplayService", "uploadReplayDataByFileNames", "java/lang/Exception", ProfileManager.VERSION);
                Function3<? super Integer, ? super String, ? super String, Unit> function35 = ReplayContext.LIZLLL;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Replay upload failed because of ");
                sb5.append(e.getMessage());
                function35.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb5));
                return true;
            }
        }
        Function2<? super String, ? super Map<String, String>, Unit> function22 = ReplayContext.LIZJ;
        if (function22 != null) {
            function22.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("upload_type", uploadType.getTypeName()), TuplesKt.to("trigger", trigger.getTag()), TuplesKt.to("enter_from", "by_file"), TuplesKt.to("result", "not init")));
            return false;
        }
        return false;
    }

    public static boolean LJI(C0KUW uploadType, InterfaceC851870XNe trigger, List tsList, String uploadId, long j) {
        boolean z;
        Function2<? super String, ? super Map<String, String>, Unit> function2;
        File file;
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(tsList, "tsList");
        Intrinsics.checkNotNullParameter(uploadId, "uploadId");
        if (ReplayContext.LIZ == null) {
            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay upload failed because of applicationContext is null");
            return false;
        }
        C0XNT c0xnt = ReplayContext.LJII;
        int i = c0xnt.LIZ;
        String str = c0xnt.LIZIZ;
        long j2 = c0xnt.LIZJ;
        String str2 = c0xnt.LIZLLL;
        int i2 = c0xnt.LJ;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((z || j2 == 0) && (function2 = ReplayContext.LIZJ) != null) {
            function2.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("upload_type", uploadType.getTypeName()), TuplesKt.to("trigger", trigger.getTag()), TuplesKt.to("enter_from", "by_times"), TuplesKt.to("result", "not init")));
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadReplayDataByTimes starts, uploadType=");
        sb.append(uploadType);
        sb.append(", trigger=");
        sb.append(trigger);
        sb.append(", clientType=");
        sb.append(i);
        sb.append(", tsList=");
        sb.append(tsList);
        sb.append(", did=");
        sb.append(str);
        sb.append(", uploadId=");
        sb.append(uploadId);
        sb.append(", updateVersionCode=");
        sb.append(j2);
        sb.append(", channel=");
        sb.append(str2);
        sb.append(", cpu=");
        sb.append(i2);
        sb.append(", maxTimeDiff=");
        sb.append(j);
        sb.append(", extra=");
        sb.append("");
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        Iterator it = tsList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            long jLongValue = ((Number) pair.getFirst()).longValue();
            ReplayIO.f.getClass();
            File file2 = null;
            try {
                try {
                    File fileLJFF = ReplayIO.LJFF();
                    String tag = trigger.getTag();
                    if (tag == null) {
                        tag = "screen_shot";
                    }
                    file = new File(fileLJFF, tag);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.a.rep2.rep11", "matrep4d", "java/lang/Throwable", ProfileManager.VERSION);
                    Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("matchReplayData failed: ");
                    sb2.append(th.getMessage());
                    function32.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb2));
                    Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Replay matchReplayData failed for ts=");
                    sb3.append(((Number) pair.getFirst()).longValue());
                    sb3.append(" because of file not exists");
                    function33.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb3));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                long j3 = Long.MAX_VALUE;
                for (File file3 : fileArrListFiles) {
                    long jAbs = Math.abs(file3.lastModified() - jLongValue);
                    if (jAbs <= j && jAbs < j3) {
                        file2 = file3;
                        j3 = jAbs;
                    }
                }
                if (file2 != null && file2.exists()) {
                    if (linkedHashSet.contains(file2)) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Replay matchReplayData skipped for ts=");
                        sb4.append(((Number) pair.getFirst()).longValue());
                        sb4.append(" because file already processed");
                        function34.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb4));
                    } else {
                        linkedHashSet.add(file2);
                        arrayList.add(new C851920XNj(file2, (String) pair.getSecond(), i3));
                        i3++;
                    }
                }
            }
            Function3<? super Integer, ? super String, ? super String, Unit> function332 = ReplayContext.LIZLLL;
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append("Replay matchReplayData failed for ts=");
            sb32.append(((Number) pair.getFirst()).longValue());
            sb32.append(" because of file not exists");
            function332.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb32));
        }
        if (arrayList.isEmpty()) {
            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "Replay matchReplayData failed: no valid files found");
            Function2<? super String, ? super Map<String, String>, Unit> function22 = ReplayContext.LIZJ;
            if (function22 != null) {
                function22.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str2), TuplesKt.to("client_type", String.valueOf(i)), TuplesKt.to("trigger", trigger.getTag()), TuplesKt.to("upload_type", uploadType.getTypeName()), TuplesKt.to("replay_count", String.valueOf(arrayList.size())), TuplesKt.to("enter_from", "by_times"), TuplesKt.to("result", "failed_no_file")));
                return false;
            }
            return false;
        }
        try {
        } catch (Exception e) {
            e = e;
        }
        try {
            C851990XNq.LIZ(new C851980XNp(i, uploadId, uploadType, trigger, str, j2, str2, i2, "", arrayList), "by_times");
            return true;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.rep2.ReplayService", "uploadReplayDataByTimes", "java/lang/Exception", ProfileManager.VERSION);
            Function3<? super Integer, ? super String, ? super String, Unit> function35 = ReplayContext.LIZLLL;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Replay upload failed because of ");
            sb5.append(e.getMessage());
            function35.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb5));
            return true;
        }
    }
}
