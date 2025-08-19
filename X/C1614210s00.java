package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614210s00 {
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("logsdk_gson"));
    public static final CopyOnWriteArrayList<InterfaceC1614190rzy> LIZJ = new CopyOnWriteArrayList<>();

    @JvmStatic
    public static final void LIZ() {
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0HUd
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType, String str, Thread thread) {
                String name;
                Spm.Companion.getClass();
                Spm spmLIZ = C1614140rzt.LIZ("a100.b1000");
                spmLIZ.result(101);
                if (str == null) {
                    str = "";
                }
                spmLIZ.aliasAppend(str);
                Long lValueOf = null;
                if (thread != null) {
                    name = thread.getName();
                } else {
                    name = null;
                }
                spmLIZ.addArg("thread", name);
                if (thread != null) {
                    lValueOf = Long.valueOf(thread.getId());
                }
                spmLIZ.addArg("thread_id", lValueOf);
                C928320a9j.LIZ(spmLIZ, "crash");
            }
        }, CrashType.ALL);
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.b5000");
        spmLIZ.addArg("pid", Integer.valueOf(Process.myPid()));
        spmLIZ.addArg("desc", "查询当前进程id");
        C928320a9j.LIZ(spmLIZ, "runtime");
    }

    @JvmStatic
    public static final void LIZIZ(final Spm spm, final String str) {
        Intrinsics.checkNotNullParameter(spm, "spm");
        Iterator<String> it = LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), spm.getSpm())) {
                return;
            }
        }
        LIZIZ.submit(new Runnable() { // from class: X.0rzv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String tag;
                try {
                    String str2 = str;
                    if (str2 != null && str2.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ttlive_logger_");
                        sb.append(str);
                        tag = StringBuilderCache.release(sb);
                    } else {
                        tag = "ttlive_logger";
                    }
                    String strLog = spm.log();
                    Iterator<InterfaceC1614190rzy> it2 = C1614210s00.LIZJ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ();
                    }
                    int iPriority = spm.priority();
                    if (iPriority == 200) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (strLog == null) {
                            strLog = "";
                        }
                        ALogService.LJFF(tag, strLog);
                        return;
                    }
                    if (iPriority == 400) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (strLog == null) {
                            strLog = "";
                        }
                        ALogService.LIZLLL(tag, strLog);
                        return;
                    }
                    if (iPriority == 300) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (strLog == null) {
                            strLog = "";
                        }
                        ALogService.dSafely(tag, strLog);
                        return;
                    }
                    if (iPriority == 500) {
                        C1614170rzw.LIZ(tag, strLog);
                        return;
                    }
                    if (iPriority == 600) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (strLog == null) {
                            strLog = "";
                        }
                        ALogService.LIZ(tag, strLog);
                        return;
                    }
                    if (spm.result() != 200 && spm.result() != 0) {
                        C1614170rzw.LIZ(tag, strLog);
                        return;
                    }
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    if (strLog == null) {
                        strLog = "";
                    }
                    ALogService.LIZLLL(tag, strLog);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.log5.col.LogCollector$log$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
