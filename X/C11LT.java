package X;

import android.app.Application;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11LT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(String[] masks, long j, Application application, int i) {
        if ((i & 2) != 0) {
            j = 2000;
        }
        if ((i & 4) != 0) {
            application = null;
        }
        Intrinsics.checkNotNullParameter(masks, "masks");
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (String str : masks) {
            switch (str.hashCode()) {
                case -2107392695:
                    if (str.equals("reset_thread_priority")) {
                        JatoXL.resetPriority(Process.myTid());
                        JatoXL.resetRenderThread();
                        break;
                    } else {
                        break;
                    }
                case -1645663668:
                    if (str.equals("cpu_boost")) {
                        ALog.i("MallBoostHelper", "boost CPU_BOOST");
                        JatoXL.tryCpuBoost(j);
                        break;
                    } else {
                        break;
                    }
                case -1147420370:
                    if (str.equals("play_thread_priority")) {
                        Iterator it = ((LinkedHashMap) C810402zL.LIZ).entrySet().iterator();
                        while (it.hasNext()) {
                            JatoXL.setPriority(((Number) ((Map.Entry) it.next()).getValue()).intValue(), 10);
                        }
                        break;
                    } else {
                        break;
                    }
                case -787384802:
                    if (str.equals("reset_play_thread_priority")) {
                        Iterator it2 = ((LinkedHashMap) C810402zL.LIZ).entrySet().iterator();
                        while (it2.hasNext()) {
                            JatoXL.resetPriority(((Number) ((Map.Entry) it2.next()).getValue()).intValue());
                        }
                        break;
                    } else {
                        break;
                    }
                case -285546928:
                    if (str.equals("gpu_boost")) {
                        ALog.i("MallBoostHelper", "boost GPU_BOOST");
                        JatoXL.tryGpuBoost(j);
                        break;
                    } else {
                        break;
                    }
                case -181369264:
                    if (str.equals("reset_bind_big_core")) {
                        ALog.i("MallBoostHelper", "reset MAIN_THREAD_BIND_BIG_CORE");
                        JatoXL.resetCoreBind();
                        break;
                    } else {
                        break;
                    }
                case -27186425:
                    if (str.equals("stop_gc_block")) {
                        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.11LY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                JatoXL.stopBlockGc("beginBlockGC");
                                ALog.i("OptimizerHelper", "endBlockGC");
                            }
                        });
                        break;
                    } else {
                        break;
                    }
                case 183708508:
                    if (str.equals("reset_cpu_boost")) {
                        JatoXL.releaseBoost();
                        break;
                    } else {
                        break;
                    }
                case 237866304:
                    if (str.equals("bind_big_core")) {
                        ALog.i("MallBoostHelper", "boost MAIN_THREAD_BIND_BIG_CORE");
                        JatoXL.bindBigCore();
                        break;
                    } else {
                        break;
                    }
                case 696939573:
                    if (str.equals("start_log_block")) {
                        LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
                        legoExecutor.getLegoHandler().post(C11LZ.LIZLLL);
                        legoExecutor.getLegoHandler().postDelayed(C11LZ.LJ, j);
                        break;
                    } else {
                        break;
                    }
                case 858632149:
                    if (str.equals("stop_log_block")) {
                        LegoExecutor legoExecutor2 = LegoExecutor.INSTANCE;
                        QmiHandler.removeCallbacks2(legoExecutor2.getLegoHandler(), C11LZ.LIZLLL);
                        QmiHandler.removeCallbacks2(legoExecutor2.getLegoHandler(), C11LZ.LJ);
                        BlockHelper.endBlock();
                        C11LZ.LIZIZ = 0;
                        break;
                    } else {
                        break;
                    }
                case 1097567046:
                    if (str.equals("start_jit_block")) {
                        LegoExecutor legoExecutor3 = LegoExecutor.INSTANCE;
                        legoExecutor3.getLegoHandler().post(new Runnable() { // from class: X.11La
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                JitBlock.lightJitBlockStart();
                                C11LZ.LIZJ++;
                            }
                        });
                        legoExecutor3.getLegoHandler().postDelayed(new Runnable() { // from class: X.11Lb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C11LZ.LIZJ < 2) {
                                    JitBlock.lightJitBlockStop();
                                }
                                C11LZ.LIZJ = Math.max(C11LZ.LIZJ - 1, 0);
                            }
                        }, j);
                        break;
                    } else {
                        break;
                    }
                case 1259259622:
                    if (str.equals("stop_jit_block")) {
                        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.11Lc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C11LZ.LIZJ < 2) {
                                    JitBlock.lightJitBlockStop();
                                }
                                C11LZ.LIZJ = Math.max(C11LZ.LIZJ - 1, 0);
                            }
                        });
                        break;
                    } else {
                        break;
                    }
                case 1346029625:
                    if (str.equals("thread_priority")) {
                        JatoXL.setPriority(Process.myTid(), -20);
                        JatoXL.boostRenderThread(application, -20);
                        break;
                    } else {
                        break;
                    }
                case 1543825248:
                    if (str.equals("reset_gpu_boost")) {
                        JatoXL.releaseBoost();
                        break;
                    } else {
                        break;
                    }
                case 1630165671:
                    if (str.equals("start_gc_block")) {
                        LegoExecutor legoExecutor4 = LegoExecutor.INSTANCE;
                        legoExecutor4.getLegoHandler().post(new Runnable() { // from class: X.11LW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                JatoXL.startBlockGc("beginBlockGC");
                                ALog.i("OptimizerHelper", "beginBlockGC");
                                C11LZ.LIZ++;
                            }
                        });
                        legoExecutor4.getLegoHandler().postDelayed(new Runnable() { // from class: X.11LX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C11LZ.LIZ < 2) {
                                    JatoXL.stopBlockGc("beginBlockGC");
                                    ALog.i("OptimizerHelper", "endBlockGC");
                                }
                                C11LZ.LIZ--;
                            }
                        }, j);
                        break;
                    } else {
                        break;
                    }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boost: ");
        sb.append(ArraysKt___ArraysKt.toMutableList(masks));
        sb.append(", use time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        ALog.i("MallBoostHelper", StringBuilderCache.release(sb));
    }
}
