package X;

import X.C1713660uaP;
import X.C1714710uc6;
import X.C1714720uc7;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714550ubq<S extends C1713660uaP, H extends C1714710uc6, P extends C1714720uc7> implements InterfaceC1714580ubt<S> {
    public List<C1714590ubu> LIZ;
    public CopyOnWriteArrayList<C1713660uaP> LIZIZ;
    public AbstractC1714260ubN LIZJ;
    public H LIZLLL;
    public P LJ;

    @Override // X.InterfaceC1714580ubt
    public void LIZ(List<C1714590ubu> pipelineInfoList) {
        Intrinsics.checkNotNullParameter(pipelineInfoList, "pipelineInfoList");
    }

    @Override // X.InterfaceC1714580ubt
    public void LIZLLL() {
    }

    public boolean LJIIIZ() {
        return true;
    }

    public abstract C1713620uaL<S> LJIIJ();

    public final H LJI() {
        H h = this.LIZLLL;
        if (h != null) {
            return h;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handlerContext");
        return null;
    }

    public final P LJII() {
        P p = this.LJ;
        if (p != null) {
            return p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pipelineContext");
        return null;
    }

    public final CopyOnWriteArrayList<C1713660uaP> LJIIIIZZ() {
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayList = this.LIZIZ;
        if (copyOnWriteArrayList != null) {
            return copyOnWriteArrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("prevStepDataList");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    @Override // X.InterfaceC1714580ubt
    public final boolean LJ() {
        ?? r4 = 0;
        try {
            if (!LJIIIZ()) {
                return false;
            }
            C1713620uaL<S> c1713620uaLLJIIJJI = LJIIJJI();
            S s = c1713620uaLLJIIJJI.LIZ;
            if (s != null) {
                LJIIIIZZ().add(s);
            }
            r4 = c1713620uaLLJIIJJI.LIZIZ;
            return r4;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.ba.ste.abs115", "exeste", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass());
            sb.append(" process error, \n ");
            sb.append(stackTraceString);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            Pair[] pairArr = new Pair[1];
            pairArr[r4] = new Pair("error_stack", stackTraceString);
            C1866710yZG.LJFF("im_refresh", MapsKt__MapsKt.mutableMapOf(pairArr));
            return true;
        }
    }

    public final C1713620uaL<S> LJIIJJI() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append("-step_begin");
        traceLog.LIZIZ(StringBuilderCache.release(sb), false);
        C1713620uaL<S> c1713620uaLLJIIJ = LJIIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass());
        sb2.append("-step_end");
        traceLog.LIZIZ(StringBuilderCache.release(sb2), false);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getClass());
        sb3.append(" cost: ");
        sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb3.append("ms, thread = ");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            str = "main-thread";
        } else {
            str = "order-thread";
        }
        sb3.append(str);
        sb3.append(", ");
        String string = traceLog.LJFF.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb3.append(string);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
        C1714720uc7 c1714720uc7LJII = LJII();
        if (c1714720uc7LJII instanceof C1714780ucD) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("update message size = ");
            sb4.append(((C1714780ucD) c1714720uc7LJII).LIZ.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        }
        return c1713620uaLLJIIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1714580ubt
    public void LIZIZ(C1714710uc6 handlerContext) {
        Intrinsics.checkNotNullParameter(handlerContext, "handlerContext");
        this.LIZLLL = handlerContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJFF(C1714720uc7 pipelineContext) {
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        this.LJ = pipelineContext;
    }

    @Override // X.InterfaceC1714580ubt
    public final void LIZJ(CopyOnWriteArrayList<C1713660uaP> list, AbstractC1714260ubN handler, C1714720uc7 pipelineContext, List<C1714590ubu> pipelineInfoList) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        Intrinsics.checkNotNullParameter(pipelineInfoList, "pipelineInfoList");
        this.LIZ = pipelineInfoList;
        this.LIZIZ = list;
        this.LIZJ = handler;
        LJFF(pipelineContext);
    }
}
