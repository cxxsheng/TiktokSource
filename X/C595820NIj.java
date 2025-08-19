package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595820NIj {
    public static InterfaceC595830NIk LIZ;
    public static final ExecutorService LIZIZ;

    static {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        LIZIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
    }

    public static void LIZJ(Throwable th, String str, int i) {
        String str2;
        Object obj;
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "HybridKit";
        } else {
            str2 = null;
        }
        try {
            InterfaceC595830NIk interfaceC595830NIk = LIZ;
            if (interfaceC595830NIk == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HybridKit");
                sb.append('_');
                sb.append(str2);
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReject: ");
                sb2.append(th.getMessage());
                StringBuilderCache.release(sb2);
                obj = 0;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("HybridKit");
                sb3.append('_');
                sb3.append(str2);
                interfaceC595830NIk.LIZIZ(str, StringBuilderCache.release(sb3), th);
                obj = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(obj);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ly.hy.ut.LogUtils", "printReject", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void LIZ(LogLevel logLevel, String str, String str2) {
        Object obj;
        try {
            InterfaceC595830NIk interfaceC595830NIk = LIZ;
            if (interfaceC595830NIk == null) {
                int i = C594890NEu.LIZ[logLevel.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("HybridKit");
                                sb.append('_');
                                sb.append(str2);
                                StringBuilderCache.release(sb);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onLog: ");
                                sb2.append(str);
                                StringBuilderCache.release(sb2);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("HybridKit");
                                sb3.append('_');
                                sb3.append(str2);
                                StringBuilderCache.release(sb3);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("onLog: ");
                                sb4.append(str);
                                StringBuilderCache.release(sb4);
                            }
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("HybridKit");
                            sb5.append('_');
                            sb5.append(str2);
                            StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("onLog: ");
                            sb6.append(str);
                            StringBuilderCache.release(sb6);
                        }
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("HybridKit");
                        sb7.append('_');
                        sb7.append(str2);
                        StringBuilderCache.release(sb7);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onLog: ");
                        sb8.append(str);
                        StringBuilderCache.release(sb8);
                    }
                } else {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("HybridKit");
                    sb9.append('_');
                    sb9.append(str2);
                    StringBuilderCache.release(sb9);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("onLog: ");
                    sb10.append(str);
                    StringBuilderCache.release(sb10);
                }
                obj = 0;
            } else {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("HybridKit");
                sb11.append('_');
                sb11.append(str2);
                interfaceC595830NIk.LIZ(logLevel, str, StringBuilderCache.release(sb11));
                obj = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.ut.LogUtils", "printLog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ void LIZIZ(String str, LogLevel logLevel, String str2, int i) {
        if ((i & 2) != 0) {
            logLevel = LogLevel.I;
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        LIZ(logLevel, str, str2);
    }
}
