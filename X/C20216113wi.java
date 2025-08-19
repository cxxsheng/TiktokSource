package X;

import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20216113wi implements ILogger {
    public final ArrayList<InterfaceC20216313wk> LIZ = new ArrayList<>();
    public final ThreadLocal<String> LIZIZ = new ThreadLocal<>();
    public final ThreadLocal<Integer> LIZJ = new ThreadLocal<>();
    public final ThreadLocal<Boolean> LIZLLL = new ThreadLocal<>();
    public final ThreadLocal<Function1<String, String>> LJ = new ThreadLocal<>();
    public volatile boolean LJFF;

    public final int LIZIZ() {
        Integer num = this.LIZJ.get();
        if (num != null) {
            this.LIZJ.remove();
            return num.intValue();
        }
        return -1;
    }

    public final boolean LIZLLL() {
        Boolean bool = this.LIZLLL.get();
        if (bool != null) {
            this.LIZLLL.remove();
            return bool.booleanValue();
        }
        return false;
    }

    public C20216113wi() {
        LJ();
    }

    public final String LIZJ() {
        String str = this.LIZIZ.get();
        if (str != null) {
            this.LIZIZ.remove();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EC_SDK_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "EC_SDK_NO_TAG";
    }

    public final void LJ() {
        if (!this.LJFF && ECSdk.INSTANCE.isInitialized()) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
                LIZ(C612330NtE.LIZ);
            }
            LIZ(C616070NzG.LIZ);
            this.LJFF = true;
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void d(String str) {
        LJFF(3, LIZJ(), LIZLLL(), LIZIZ(), str, null);
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void i(String str) {
        LJFF(4, LIZJ(), LIZLLL(), LIZIZ(), str, null);
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void v(String str) {
        LJFF(2, LIZJ(), LIZLLL(), LIZIZ(), str, null);
    }

    public final void LIZ(InterfaceC20216313wk... printer) {
        Intrinsics.checkNotNullParameter(printer, "printer");
        synchronized (this.LIZ) {
            ArrayList arrayList = new ArrayList();
            for (InterfaceC20216313wk interfaceC20216313wk : printer) {
                if (!this.LIZ.contains(interfaceC20216313wk)) {
                    arrayList.add(interfaceC20216313wk);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.LIZ.add((InterfaceC20216313wk) it.next());
            }
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void e(String str, Throwable th) {
        LJFF(6, LIZJ(), LIZLLL(), LIZIZ(), str, th);
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void w(String str, Throwable th) {
        LJFF(5, LIZJ(), LIZLLL(), LIZIZ(), str, th);
    }

    public final void LJI(int i, String str, String str2) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        LJ();
        if (!this.LJFF) {
            return;
        }
        Iterator<InterfaceC20216313wk> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20216313wk next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC20216313wk interfaceC20216313wk = next;
            if (interfaceC20216313wk.LIZ(i, str)) {
                interfaceC20216313wk.LIZIZ(i, str, str2);
            }
        }
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iECLocalLogApiLocalLog = eCLocalService.localLog()) != null) {
            iECLocalLogApiLocalLog.LIZ();
        }
    }

    public final void LJFF(int i, String str, boolean z, int i2, String str2, Throwable th) {
        int i3;
        if (str2 == null) {
            str2 = "";
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            LJI(i, str, StringBuilderCache.release(sb));
        }
        if (i2 > 0) {
            StackTraceElement[] trace = ThreadMethodProxy.currentThread().getStackTrace();
            Intrinsics.checkNotNull(trace);
            Intrinsics.checkNotNullParameter(trace, "trace");
            int i4 = 2;
            while (true) {
                i3 = 0;
                try {
                    if (i4 >= trace.length) {
                        break;
                    }
                    String className = trace[i4].getClassName();
                    Intrinsics.checkNotNull(className);
                    if (StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "com.bytedance.android.ec.sdk.log", false, 2, (Object) null)) {
                        i4++;
                    } else if (i4 > 0) {
                        i3 = i4;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.LogUtils", "getStackOffset", "java/lang/Exception", ProfileManager.VERSION);
                    C618060O5x.LIZIZ(e);
                }
            }
            int length = trace.length;
            while (i3 < length && i2 > 0) {
                LJI(i, str, C618060O5x.LIZ((StackTraceElement) ArraysKt___ArraysKt.getOrNull(trace, i3)));
                i2--;
                i3++;
            }
        }
        if (th != null) {
            Iterator it = ArrayIteratorKt.iterator(th.getStackTrace());
            while (it.hasNext()) {
                LJI(i, str, C618060O5x.LIZ((StackTraceElement) it.next()));
            }
        }
        Function1<String, String> function1 = this.LJ.get();
        if (function1 != null) {
            this.LJ.remove();
            str2 = function1.invoke(str2);
        }
        LJI(i, str, str2);
    }
}
