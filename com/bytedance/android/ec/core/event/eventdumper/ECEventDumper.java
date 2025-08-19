package com.bytedance.android.ec.core.event.eventdumper;

import X.C0HUZ;
import X.HandlerC445970HUa;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.core.event.eventdumper.model.ClassInfo;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedClassInfo;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEvent;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventBatch;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventParam;
import com.bytedance.android.ec.core.event.eventdumper.model.Result;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class ECEventDumper extends BroadcastReceiver {
    public static boolean LIZLLL;
    public static boolean LJI;
    public final Gson LIZ;
    public final HandlerC445970HUa LIZIZ;
    public AsyncContext _async_context;
    public static final Companion Companion = new Companion();
    public static final C0HUZ LIZJ = new C0HUZ();
    public static final long LJ = PageSessionHandleDelay.DEFAULT;
    public static final int LJFF = 1;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public ECEventDumper() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        this.LIZ = gsonBuilder.create();
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0HUa
            public final WeakReference<ECEventDumper> r;

            {
                Intrinsics.checkNotNullParameter(this, "eventDumper");
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                ECEventDumper eCEventDumper;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    int i2 = ECEventDumper.LJFF;
                    if (i == i2 && (eCEventDumper = this.r.get()) != null) {
                        ECEventDumper.LIZLLL = false;
                        ECEventDumper.LIZJ.LIZ.clear();
                        QmiHandler.removeMessages2(eCEventDumper.LIZIZ, i2);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ECEventDumper_<init>_handler");
        this.LIZIZ = (HandlerC445970HUa) transmitHandler;
    }

    public static final class Companion {
        public static String LIZ(StackTraceElement[] stackTraceElementArr) {
            StringBuilder sb = new StringBuilder("stack trace: \n");
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                sb.append("     at ");
                sb.append(stackTraceElement.toString());
                sb.append("\n");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void init(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (!ECEventDumper.LJI && LIZIZ(context)) {
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0H2Y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context2 = context;
                            ECEventDumper eCEventDumper = new ECEventDumper();
                            IntentFilter intentFilter = new IntentFilter("com.bytedance.ec.eventdumper");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            if (Build.VERSION.SDK_INT >= 34) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, eCEventDumper, intentFilter, 2);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, eCEventDumper, intentFilter);
                            }
                        }
                    });
                    ECEventDumper.LJI = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ev.eve27.ece8", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZIZ(android.content.Context r21) {
            /*
                java.lang.String r0 = "context"
                r2 = r21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                int r1 = android.os.Process.myPid()
                java.lang.String r0 = "activity"
                java.lang.Object r8 = r2.getSystemService(r0)
                boolean r2 = r8 instanceof android.app.ActivityManager
                r0 = 0
                if (r2 == 0) goto La7
                android.app.ActivityManager r8 = (android.app.ActivityManager) r8
            L18:
                r12 = 0
                if (r8 == 0) goto Laa
                r3 = 101303(0x18bb7, float:1.41956E-40)
                boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8)
                if (r2 != 0) goto La2
                java.lang.Object[] r9 = new java.lang.Object[r12]
                boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8, r9)
                if (r2 != 0) goto La2
                com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                r4.<init>()
                com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                java.lang.String r2 = "()Ljava/util/List;"
                r11.<init>(r12, r2)
                r2 = -812527462(0xffffffffcf91d09a, float:-4.8927345E9)
                r11.setHashTokenValue(r2)
                r11.psm = r12
                r5 = 101303(0x18bb7, float:1.41956E-40)
                java.lang.String r6 = "android/app/ActivityManager"
                java.lang.String r7 = "getRunningAppProcesses"
                java.lang.String r10 = "java.util.List"
                com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                boolean r2 = r3.isIntercept()
                if (r2 == 0) goto L8a
                java.lang.String r6 = "android/app/ActivityManager"
                java.lang.String r7 = "getRunningAppProcesses"
                java.lang.Object r10 = r3.getReturnValue()
                r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
                java.lang.Object r2 = r3.getReturnValue()
                java.util.List r2 = (java.util.List) r2
            L64:
                if (r2 == 0) goto Laa
                java.util.Iterator r4 = r2.iterator()
            L6a:
                boolean r2 = r4.hasNext()
                if (r2 == 0) goto L88
                java.lang.Object r3 = r4.next()
                r2 = r3
                android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
                int r2 = r2.pid
                if (r2 != r1) goto L6a
            L7b:
                android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
                if (r3 == 0) goto L81
                java.lang.String r0 = r3.processName
            L81:
                java.lang.String r1 = "com.ss.android.ugc.aweme"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                return r0
            L88:
                r3 = r0
                goto L7b
            L8a:
                java.util.List r2 = r8.getRunningAppProcesses()
                java.lang.String r15 = "android/app/ActivityManager"
                java.lang.String r16 = "getRunningAppProcesses"
                r21 = 1
                r13 = r4
                r14 = r5
                r17 = r8
                r18 = r9
                r19 = r2
                r20 = r11
                r13.postInvoke(r14, r15, r16, r17, r18, r19, r20, r21)
                goto L64
            La2:
                java.util.List r2 = r8.getRunningAppProcesses()
                goto L64
            La7:
                r8 = r0
                goto L18
            Laa:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.event.eventdumper.ECEventDumper.Companion.LIZIZ(android.content.Context):boolean");
        }

        public final void hookHere(IDumpedEvent dumpedEvent) {
            String name;
            Intrinsics.checkNotNullParameter(dumpedEvent, "dumpedEvent");
            if (!ECEventDumper.LIZLLL) {
                return;
            }
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            C0HUZ c0huz = ECEventDumper.LIZJ;
            String eventName = dumpedEvent.getEventName();
            Map<DumpedEventKey, DumpedEventParam> dumpedDumpedEventParams = dumpedEvent.getDumpedDumpedEventParams();
            Intrinsics.checkNotNull(stackTrace);
            String strLIZ = LIZ(stackTrace);
            DumpedClassInfo dumpedClassInfo = new DumpedClassInfo();
            ClassInfo classInfo = new ClassInfo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dumpedEvent.getClass().getSimpleName());
            sb.append(".kt");
            classInfo.setClassFileName(StringBuilderCache.release(sb));
            Package r2 = dumpedEvent.getClass().getPackage();
            if (r2 != null) {
                name = r2.getName();
            } else {
                name = null;
            }
            classInfo.setPkName(name);
            dumpedClassInfo.setEventClassInfo(classInfo);
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, 4);
            if (stackTraceElement != null) {
                ClassInfo classInfo2 = new ClassInfo();
                classInfo2.setClassFileName(stackTraceElement.getFileName());
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                LinkedList linkedList = new LinkedList(StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"."}, false, 0, 6, (Object) null));
                linkedList.removeLast();
                classInfo2.setPkName(CollectionsKt___CollectionsKt.joinToString$default(linkedList, ".", null, null, 0, null, null, 62, null));
                classInfo2.setLine(Integer.valueOf(stackTraceElement.getLineNumber()));
                dumpedClassInfo.setPostLocationClassInfo(classInfo2);
            }
            c0huz.LIZ(new DumpedEvent(eventName, dumpedDumpedEventParams, strLIZ, System.currentTimeMillis(), dumpedClassInfo, null, Integer.valueOf(dumpedEvent.getEventClassVersion())));
        }

        public final void hookHere(String eventName, Map<String, ? extends Object> map, int i) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (!ECEventDumper.LIZLLL) {
                return;
            }
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            HashMap map2 = new HashMap();
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    map2.put(new DumpedEventKey(entry.getKey(), false), new DumpedEventParam(String.valueOf(entry.getValue()), false, null));
                }
            }
            C0HUZ c0huz = ECEventDumper.LIZJ;
            Intrinsics.checkNotNull(stackTrace);
            String strLIZ = LIZ(stackTrace);
            DumpedClassInfo dumpedClassInfo = new DumpedClassInfo();
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, i);
            if (stackTraceElement != null) {
                ClassInfo classInfo = new ClassInfo();
                classInfo.setClassFileName(stackTraceElement.getFileName());
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                LinkedList linkedList = new LinkedList(StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"."}, false, 0, 6, (Object) null));
                linkedList.removeLast();
                classInfo.setPkName(CollectionsKt___CollectionsKt.joinToString$default(linkedList, ".", null, null, 0, null, null, 62, null));
                classInfo.setLine(Integer.valueOf(stackTraceElement.getLineNumber()));
                dumpedClassInfo.setPostLocationClassInfo(classInfo);
            }
            c0huz.LIZ(new DumpedEvent(eventName, map2, strLIZ, System.currentTimeMillis(), dumpedClassInfo, null, -1));
        }
    }

    public final void LIZ(Intent intent) {
        Bundle extras;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            if (intent != null) {
                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
            } else {
                return;
            }
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            Integer numValueOf = Integer.valueOf(extras.getInt("cmd_type"));
            int i = 0;
            if (numValueOf != null) {
                if (numValueOf.intValue() == 3) {
                    if (LIZLLL) {
                        QmiHandler.removeMessages2(this.LIZIZ, LJFF);
                        C0HUZ c0huz = LIZJ;
                        c0huz.getClass();
                        ArrayList arrayList = new ArrayList();
                        do {
                            if (c0huz.LIZ.peekFirst() != null) {
                                arrayList.add(c0huz.LIZ.pop());
                            }
                            i++;
                        } while (i < 10);
                        setResultData(GsonProtectorUtils.toJson(this.LIZ, new DumpedEventBatch(new Result(true, null), arrayList)));
                        sendEmptyMessageDelayed(LJFF, LJ);
                        return;
                    }
                    setResultData(GsonProtectorUtils.toJson(this.LIZ, new DumpedEventBatch(new Result(false, "not start"), null)));
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    LIZLLL = true;
                    sendEmptyMessageDelayed(LJFF, LJ);
                    setResultData(GsonProtectorUtils.toJson(this.LIZ, new Result(true, null)));
                } else {
                    if (numValueOf.intValue() != 2) {
                        return;
                    }
                    LIZLLL = false;
                    LIZJ.LIZ.clear();
                    QmiHandler.removeMessages2(this.LIZIZ, LJFF);
                    setResultData(GsonProtectorUtils.toJson(this.LIZ, new Result(true, null)));
                }
            }
        }
    }
}
