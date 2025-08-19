package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0H7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440110H7m extends AbstractC2336461GRd {
    public long e;
    public float f;
    public final long d = 360;
    public final String g = "/sys/devices/system/cpu/cpu";
    public final String h = "/cpufreq/stats/time_in_state";

    public final long LIZJ() {
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
            try {
                String load = bufferedReader2.readLine();
                Intrinsics.checkNotNullExpressionValue(load, "load");
                String[] strArr = (String[]) new Regex(" ").split(load, 0).toArray(new String[0]);
                long j = (Long.parseLong(strArr[13]) + Long.parseLong(strArr[14])) * 10;
                bufferedReader2.close();
                return j;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.sys3.idl3.br.xge2", "gappusemsti", "java/lang/Throwable", ProfileManager.VERSION);
                } finally {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final long LIZLLL() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long j = -1;
        for (int i = 0; i < iAvailableProcessors; i++) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.g);
                sb.append(i);
                sb.append(this.h);
                BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)), 50);
                while (true) {
                    try {
                        String it = bufferedReader.readLine();
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        if (it.length() == 0) {
                            break;
                        }
                        String[] strArr = (String[]) new Regex("\\s+").split(it, 0).toArray(new String[0]);
                        if (strArr.length == 2) {
                            j += Long.parseLong(strArr[1]);
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.xb.sys3.idl3.br.xge2", "gdevusemsti", "java/lang/Throwable", ProfileManager.VERSION);
                    return j;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return j / iAvailableProcessors;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC2336481GRf params = (InterfaceC2336481GRf) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ALambdaS273S0300000_51 aLambdaS273S0300000_51 = new ALambdaS273S0300000_51(callback, (CompletionBlock<InterfaceC2336471GRe>) this, (C440110H7m) params, (InterfaceC2336481GRf) 4);
        if (Intrinsics.areEqual(params.getCpu_usage(), Boolean.TRUE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e < this.d) {
                aLambdaS273S0300000_51.invoke(Float.valueOf(this.f));
                return;
            } else {
                this.e = jCurrentTimeMillis;
                ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS535S0200000_10(this, (C440110H7m) aLambdaS273S0300000_51, (Function1<? super Float, Unit>) 5), 31, null);
                return;
            }
        }
        aLambdaS273S0300000_51.invoke(Float.valueOf(-2.0f));
    }
}
