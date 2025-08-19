package X;

import Y.ACallableS221S0000000_27;
import Y.ARunnableS155S0000000_27;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.BoostAsyncAB;
import com.ss.android.ugc.aweme.experiment.BoostSceneStartAB;
import com.ss.android.ugc.aweme.experiment.JitBlockConfig;
import com.ss.android.ugc.aweme.experiment.JitBlockExperiment;
import com.ss.android.ugc.aweme.experiment.SlideBoostAB;
import com.ss.android.ugc.aweme.experiment.SlideBoostCpuDurationAB;
import com.ss.android.ugc.aweme.experiment.SlideBoostGpuDurationAB;
import com.ss.android.ugc.aweme.experiment.SlideBoostSceneAB;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275880jCJ {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static TransmitHandler LJFF;
    public static boolean LJI;
    public static final ConcurrentHashSet<InterfaceC1275890jCK> LJII = new ConcurrentHashSet<>();

    public static void LIZ() {
        if (LIZ && (SlideBoostAB.LIZ() & 4) == 4 && (SlideBoostAB.LIZ() & 128) != 128) {
            LIZ = false;
            JatoXL.resetCoreBind();
            JatoXL.resetPriority();
        }
        if (LIZIZ && (SlideBoostAB.LIZ() & 8) == 8) {
            LIZIZ = false;
        }
        if ((LIZJ && (SlideBoostAB.LIZ() & 32) == 32) || (LIZLLL && (SlideBoostAB.LIZ() & 64) == 64)) {
            LIZJ = false;
            LIZLLL = false;
            JatoXL.releaseBoost();
        }
    }

    public static void LIZJ() {
        if (!LIZ && (SlideBoostAB.LIZ() & 4) == 4) {
            LIZ = true;
        }
        if (!LIZIZ && (SlideBoostAB.LIZ() & 8) == 8) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext instanceof Application) {
                JatoXL.boostRenderThread((Application) applicationContext, -20);
            }
            LIZIZ = true;
        }
        SlideBoostAB.LIZ();
        if (!LIZJ && (SlideBoostAB.LIZ() & 32) == 32) {
            if (((Number) SlideBoostCpuDurationAB.LIZ.getValue()).intValue() > 0) {
                JatoXL.tryCpuBoost(((Number) r1.getValue()).intValue());
                LIZJ = true;
            }
        }
        if (!LIZLLL && (SlideBoostAB.LIZ() & 64) == 64) {
            if (((Number) SlideBoostGpuDurationAB.LIZ.getValue()).intValue() > 0) {
                JatoXL.tryGpuBoost(((Number) r1.getValue()).intValue());
                LIZLLL = true;
            }
        }
    }

    public static void LJ(String str) {
        if (!LJ && SlideBoostAB.LIZIZ()) {
            Object value = BoostSceneStartAB.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (TextUtils.equals(str, (String) value)) {
                LJ = true;
                LIZLLL("system_launch");
            }
        }
    }

    public static void LIZIZ(String str) {
        ConcurrentHashSet<InterfaceC1275890jCK> concurrentHashSet = LJII;
        if (!concurrentHashSet.isEmpty() && !TextUtils.equals(str, "comment_list")) {
            Iterator<InterfaceC1275890jCK> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                it.next().LJJIIZI(str);
            }
        }
        if (SlideBoostAB.LIZIZ()) {
            Object value = SlideBoostSceneAB.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!TextUtils.equals(str, (String) value)) {
                return;
            }
            SlideBoostAB.LIZ();
            if ((SlideBoostAB.LIZ() & 2) == 2) {
                LIZ();
            }
        }
    }

    public static void LIZLLL(String str) {
        if (str != null && str.length() > 0) {
            C432401fT.LIZ(str);
        }
        if (("homepage_hot".equals(str) || "homepage_follow".equals(str) || "homepage_nearby".equals(str)) && !JitBlockExperiment.LIZJ) {
            long slideBlockTime = ((JitBlockConfig) JitBlockExperiment.LIZIZ.getValue()).getSlideBlockTime();
            if (slideBlockTime > 0) {
                if (!LJI) {
                    LJI = true;
                    JitBlock.initJitBlock(true);
                }
                JitBlockExperiment.LIZJ = true;
                JitBlock.lightJitBlockStart();
                if (LJFF == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SystemBoost_tryBoost_sMainThreadHandler");
                    LJFF = transmitHandler;
                }
                LJFF.postDelayed(new ARunnableS155S0000000_27(82), slideBlockTime);
            }
        }
        ConcurrentHashSet<InterfaceC1275890jCK> concurrentHashSet = LJII;
        if (!concurrentHashSet.isEmpty() && !TextUtils.equals(str, "comment_list")) {
            Iterator<InterfaceC1275890jCK> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                it.next().LJJIJL(str);
            }
        }
        if (SlideBoostAB.LIZIZ()) {
            AppContextManager.INSTANCE.getApplicationContext();
            if ("main_tab_slide".equals(str) && C154300bi.LIZ) {
                JatoXL.requestBlockGc(1000L);
            } else if (!"system_launch".equals(str) && (SlideBoostAB.LIZ() & 256) == 256) {
                JatoXL.requestBlockGc(1000L);
            }
            Object value = SlideBoostSceneAB.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!TextUtils.equals(str, (String) value)) {
                return;
            }
            if (((Boolean) BoostAsyncAB.LIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS221S0000000_27(7));
            } else {
                LIZJ();
            }
        }
    }
}
