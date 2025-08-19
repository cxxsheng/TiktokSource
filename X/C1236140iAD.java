package X;

import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.ExportedComposeHelper;
import com.bytedance.squirtle.security.inlet.PingInletInitialize;
import com.bytedance.squirtle.security.inlet.entry.ComposeType;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236140iAD {
    public static InterfaceC1236160iAF LIZIZ;
    public static final AtomicInteger LIZ = new AtomicInteger();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZIZ(ContentProvider contentProvider) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExportedProviderInlet() called with: provider = [");
        sb.append(contentProvider.getClass().getName());
        sb.append("]");
        StringBuilderCache.release(sb);
        if (!LIZJ.get() || !ExportedComposeHelper.LIZ().LIZ()) {
            return;
        }
        ComposeType composeType = ComposeType.PROVIDER;
        String name = contentProvider.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "provider.javaClass.name");
        final C1236100iA9 c1236100iA9 = new C1236100iA9(composeType, name, null, null, null, null, null, 4084);
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZJ(new Runnable() { // from class: X.02S1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    boolean z = C1236090iA8.LIZ;
                    C1236090iA8.LIZIZ(c1236100iA9);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ExportedComposeShield$onExportedProviderInlet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
    }

    public static void LIZJ(BroadcastReceiver broadcastReceiver) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExportedReceiverInlet() called with: receiver = [");
        sb.append(broadcastReceiver.getClass().getName());
        sb.append("]");
        StringBuilderCache.release(sb);
        if (!LIZJ.get() || !ExportedComposeHelper.LIZ().LIZ()) {
            return;
        }
        new LinkedHashMap();
        ComposeType composeType = ComposeType.RECEIVER;
        String name = broadcastReceiver.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "receiver.javaClass.name");
        final C1236100iA9 c1236100iA9 = new C1236100iA9(composeType, name, null, null, null, null, null, 3904);
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZJ(new Runnable() { // from class: X.02S2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    boolean z = C1236090iA8.LIZ;
                    C1236090iA8.LIZIZ(c1236100iA9);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ExportedComposeShield$onExportedReceiverInlet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
    }

    public static void LIZLLL(Service service) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExportedServiceInlet() called with: service = [");
        sb.append(service.getClass().getName());
        sb.append("]");
        StringBuilderCache.release(sb);
        if (!LIZJ.get() || !ExportedComposeHelper.LIZ().LIZ()) {
            return;
        }
        ComposeType composeType = ComposeType.SERVICE;
        String name = service.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "service.javaClass.name");
        final C1236100iA9 c1236100iA9 = new C1236100iA9(composeType, name, null, null, null, null, null, 4032);
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZJ(new Runnable() { // from class: X.02S3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    boolean z = C1236090iA8.LIZ;
                    C1236090iA8.LIZIZ(c1236100iA9);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ExportedComposeShield$onExportedServiceInlet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
    }

    public static void LIZ(final Activity activity) {
        boolean z;
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            Lazy lazy = PingInletInitialize.LIZ;
            PingInletInitialize.LJIIIIZZ(activity);
            if (!atomicBoolean.get()) {
                return;
            }
        }
        if (!ExportedComposeHelper.LIZ().LIZ()) {
            return;
        }
        Intent intent = new Intent(activity.getIntent());
        ComposeType composeType = ComposeType.ACTIVITY;
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
        final String refer = null;
        final C1236100iA9 c1236100iA9 = new C1236100iA9(composeType, name, intent, intent.getData(), intent.getAction(), intent.getType(), null, 4032);
        InterfaceC1236160iAF interfaceC1236160iAF = LIZIZ;
        Boolean boolIsColdStart = null;
        if (interfaceC1236160iAF != null) {
            refer = interfaceC1236160iAF.getRefer();
        }
        InterfaceC1236160iAF interfaceC1236160iAF2 = LIZIZ;
        if (interfaceC1236160iAF2 != null) {
            boolIsColdStart = interfaceC1236160iAF2.isColdStart();
        }
        c1236100iA9.LJIIIIZZ = boolIsColdStart;
        if (boolIsColdStart == null) {
            if (AppMonitor.INSTANCE.isAppBackground() && LIZ.getAndIncrement() == 0) {
                z = true;
            } else {
                z = false;
            }
            c1236100iA9.LJIIIIZZ = Boolean.valueOf(z);
        }
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZJ(new Runnable() { // from class: X.02S0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                Object obj;
                Field fieldLIZ;
                try {
                    Activity activity2 = activity;
                    try {
                        fieldLIZ = C627102Py.LIZ(activity2.getClass());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.ref14", "gins1fierec21", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (fieldLIZ != null) {
                        fieldLIZ.setAccessible(true);
                        obj = fieldLIZ.get(activity2);
                    } else {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str == null) {
                        str = "";
                    }
                    C1236100iA9 c1236100iA92 = c1236100iA9;
                    if (StringsKt__StringsKt.isBlank(str)) {
                        str = refer;
                    }
                    c1236100iA92.LJII = str;
                    activity.getClass();
                    String str2 = c1236100iA9.LJII;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        String str3 = c1236100iA9.LJII;
                        String packageName = C1236250iAO.LIZ().getPackageName();
                        Intrinsics.checkExpressionValueIsNotNull(packageName, "getAppContext().packageName");
                        if (Intrinsics.areEqual(str3, packageName)) {
                            objCreateFailure = 0;
                        } else {
                            boolean z2 = C1236090iA8.LIZ;
                            C1236090iA8.LIZIZ(c1236100iA9);
                            objCreateFailure = Unit.INSTANCE;
                        }
                    } else {
                        objCreateFailure = 0;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.inlet.ExportedComposeShield$onExportedActivityInlet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
    }
}
