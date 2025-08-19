package com.bytedance.android.ec.hybrid.log.mall;

import X.InterfaceC586270MsI;
import X.InterfaceC586290MsK;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes7.dex */
public final class ECMallLogUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(92));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(93));

    public static InterfaceC586270MsI LIZJ() {
        return (InterfaceC586270MsI) LIZIZ.getValue();
    }

    public static void LIZ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ().LIZIZ(scene, message);
    }

    public static void LIZIZ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ().LIZJ(scene, message);
    }

    public static void LIZLLL(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ().LIZLLL(scene, message);
    }

    public static void LJ(InterfaceC586290MsK scene, Function0 message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ().LIZ(scene, message);
    }

    public static void LJIIIIZZ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ().LJ(scene, message);
    }

    public static void LJII(final InterfaceC586290MsK scene, final Object obj, final String prefix) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        Runnable runnable = new Runnable() { // from class: X.0MoD
            public CallbackRunnable _d_p;
            public final /* synthetic */ int c = 4;

            @Override // java.lang.Runnable
            public final void run() {
                String jSONString;
                Object obj2 = obj;
                if (obj2 == null || (jSONString = ECHybridGsonUtilKt.toJSONString(obj2)) == null) {
                    jSONString = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(prefix);
                sb.append(jSONString);
                String strRelease = StringBuilderCache.release(sb);
                int i = this.c;
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            Lazy lazy = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(scene, strRelease);
                            return;
                        } else {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZIZ(scene, strRelease);
                            return;
                        }
                    }
                    Lazy lazy3 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJIIIIZZ(scene, strRelease);
                    return;
                }
                Lazy lazy4 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZ(scene, strRelease);
            }
        };
        eCHybrid.getClass();
        ECHybrid.LJFF(runnable);
    }

    public static void LJI(final String eventName, final Map callMsg, final Map backMsg) {
        IHybridHostABService hostAB;
        Map<String, List<String>> mapLJFF;
        List<String> list;
        Intrinsics.checkNotNullParameter(callMsg, "callMsg");
        Intrinsics.checkNotNullParameter(backMsg, "backMsg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (mapLJFF = hostAB.LJFF()) != null && (list = mapLJFF.get("jsb")) != null && list.contains(eventName)) {
            return;
        }
        ECHybrid.LJFF(new Runnable() { // from class: X.0MsJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String jSONString = ECHybridGsonUtilKt.toJSONString(callMsg);
                String jSONString2 = ECHybridGsonUtilKt.toJSONString(backMsg);
                Lazy lazy = ECMallLogUtil.LIZ;
                C587400Mu7 c587400Mu7 = C587400Mu7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsbName: ");
                sb.append(eventName);
                sb.append(", callParams: ");
                sb.append(jSONString);
                sb.append(", backStr: ");
                sb.append(jSONString2);
                ECMallLogUtil.LJFF(4, c587400Mu7, StringBuilderCache.release(sb), null, 24);
            }
        });
    }

    public static void LJFF(int i, InterfaceC586290MsK scene, String message, Thread thread, int i2) {
        String timeStamp = null;
        if ((i2 & 8) != 0) {
            thread = null;
        }
        if ((i2 & 16) != 0) {
            timeStamp = "";
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        String strScene = scene.scene();
        if (thread == null) {
            thread = ThreadMethodProxy.currentThread();
        }
        if (message.length() > 3072) {
            List listChunked = StringsKt___StringsKt.chunked(message, 3072);
            int size = listChunked.size();
            int i3 = 0;
            for (Object obj : listChunked) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                IHybridHostALogService iHybridHostALogService = (IHybridHostALogService) LIZ.getValue();
                if (iHybridHostALogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(timeStamp);
                    sb.append(' ');
                    sb.append(strScene);
                    sb.append(thread);
                    sb.append("| (");
                    sb.append(i4);
                    sb.append('/');
                    sb.append(size);
                    sb.append(") ");
                    sb.append(str);
                    iHybridHostALogService.log(i, "EC_MALL", StringBuilderCache.release(sb));
                }
                i3 = i4;
            }
            return;
        }
        IHybridHostALogService iHybridHostALogService2 = (IHybridHostALogService) LIZ.getValue();
        if (iHybridHostALogService2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strScene);
            sb2.append(thread);
            sb2.append("| ");
            sb2.append(message);
            iHybridHostALogService2.log(i, "EC_MALL", StringBuilderCache.release(sb2));
        }
    }
}
