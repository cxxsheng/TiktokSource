package X;

import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292520jd9 implements InterfaceC1291470jbS, InterfaceC1291490jbU, InterfaceC1115790f26 {
    public final HashMap<String, C1292540jdB> LIZ;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    public C1292520jd9(HashMap<String, C1292540jdB> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.LIZ = configMap;
    }

    public static void LJIIJJI(RetrofitMetrics retrofitMetrics) {
        Object obj;
        Map<String, Object> map;
        if (retrofitMetrics != null && (map = retrofitMetrics.bizExtraInfo) != null) {
            obj = map.get("threadPriority");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            Thread thread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(thread, "thread");
            if (thread.getPriority() != ((Integer) obj).intValue()) {
                ThreadMethodProxy.setPriority(thread, ((Number) obj).intValue());
            }
        }
    }

    public final C1292540jdB LJIIJ(MutableRequest mutableRequest) {
        C1292540jdB c1292540jdB = this.LIZ.get(C03S9.LIZ(mutableRequest));
        if (c1292540jdB == null) {
            return null;
        }
        if (!c1292540jdB.LJI.isEmpty()) {
            for (Pair<String, String> pair : c1292540jdB.LJI) {
                if (Intrinsics.areEqual(mutableRequest.LIZIZ.LJI.LIZJ(pair.getFirst()), pair.getSecond())) {
                }
            }
            return null;
        }
        return c1292540jdB;
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        LJIIJJI(chain.LIZIZ);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1292540jdB c1292540jdBLJIIJ = LJIIJ(request);
        if (c1292540jdBLJIIJ != null) {
            if (request.LJIIJJI.bizExtraInfo.get("retry") == null) {
                LJIIL(request, 0, c1292540jdBLJIIJ);
                Map<String, Object> map = request.LJIIJJI.bizExtraInfo;
                Intrinsics.checkNotNullExpressionValue(map, "request.metrics.bizExtraInfo");
                map.put("retry", 0);
                Map<String, Object> map2 = request.LJIIJJI.bizExtraInfo;
                Intrinsics.checkNotNullExpressionValue(map2, "request.metrics.bizExtraInfo");
                map2.put("last", 1);
            }
            Thread thread = ThreadMethodProxy.currentThread();
            int i = c1292540jdBLJIIJ.LJ;
            Intrinsics.checkNotNullExpressionValue(thread, "thread");
            if (i != thread.getPriority()) {
                Map<String, Object> map3 = request.LJIIJJI.bizExtraInfo;
                Intrinsics.checkNotNullExpressionValue(map3, "request.metrics.bizExtraInfo");
                map3.put("threadPriority", Integer.valueOf(thread.getPriority()));
                ThreadMethodProxy.setPriority(thread, c1292540jdBLJIIJ.LJ);
            }
            if (c1292540jdBLJIIJ.LJFF) {
                Map<String, Object> map4 = request.LJIIJJI.bizExtraInfo;
                Intrinsics.checkNotNullExpressionValue(map4, "request.metrics.bizExtraInfo");
                map4.put("retryParam", Boolean.TRUE);
            }
        }
    }

    public static void LJIIL(MutableRequest mutableRequest, int i, C1292540jdB c1292540jdB) {
        C1291960jcF c1291960jcF;
        if (i < c1292540jdB.LIZLLL.size()) {
            c1291960jcF = c1292540jdB.LIZLLL.get(i);
        } else if (!(!c1292540jdB.LIZLLL.isEmpty())) {
            return;
        } else {
            c1291960jcF = (C1291960jcF) CollectionsKt___CollectionsKt.last((List) c1292540jdB.LIZLLL);
        }
        if (c1291960jcF != null) {
            if (mutableRequest.LJIIIIZZ == null) {
                mutableRequest.LJIIIIZZ = new RequestContext();
            }
            Object obj = mutableRequest.LJIIIIZZ;
            if (obj instanceof RequestContext) {
                if (obj != null) {
                    BaseRequestContext baseRequestContext = (BaseRequestContext) obj;
                    baseRequestContext.protect_timeout = c1291960jcF.LIZ;
                    baseRequestContext.socket_connect_timeout = c1291960jcF.LIZIZ;
                    baseRequestContext.socket_read_timeout = c1291960jcF.LIZLLL;
                    baseRequestContext.socket_write_timeout = c1291960jcF.LIZJ;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ttnet.http.RequestContext");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    @Override // X.InterfaceC1291490jbU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest r12, com.bytedance.frameworks.baselib.netx.partner.NetworkChain r13, java.lang.Throwable r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1292520jd9.LJ(com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest, com.bytedance.frameworks.baselib.netx.partner.NetworkChain, java.lang.Throwable, int, boolean):boolean");
    }
}
