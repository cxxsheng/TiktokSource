package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0glf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182480glf {
    public static long LIZIZ;
    public static final TransmitHandler LIZLLL;
    public static final long LJ;
    public static final C1182480glf LIZ = new C1182480glf();
    public static final C1182540gll LIZJ = new C1182540gll();

    public static long LIZIZ() {
        return LJ;
    }

    public static C1182540gll LIZJ() {
        return LIZJ;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchResultShowEventTracker_<clinit>_mainHandler");
        LIZLLL = transmitHandler;
        LJ = C997103oM.LIZ.LJIIIIZZ;
    }

    public static C1182800gmB LJFF(C2052007u7 c2052007u7) {
        if (c2052007u7 != null) {
            C1182800gmB c1182800gmBLIZ = LIZJ.LIZ(c2052007u7);
            if (c1182800gmBLIZ == null) {
                return C1171290gTc.LIZIZ;
            }
            return c1182800gmBLIZ;
        }
        return C1171290gTc.LIZIZ;
    }

    public static C1182800gmB LJ(SearchResultParam searchResultParam) {
        if (searchResultParam != null) {
            return LJFF(new C2052007u7(searchResultParam.fragmentCode));
        }
        return C1171290gTc.LIZIZ;
    }

    public static C1167510gNW LIZLLL(InterfaceC1167540gNZ interfaceC1167540gNZ) {
        BaseHttpRequestInfo requestInfo;
        if (SearchTool.LJIIIZ()) {
            if (interfaceC1167540gNZ == null || (requestInfo = interfaceC1167540gNZ.getRequestInfo()) == null) {
                return null;
            }
            return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, requestInfo.requestLog, C1167510gNW.class);
        }
        if (interfaceC1167540gNZ == null) {
            return null;
        }
        return interfaceC1167540gNZ.getRequestLog();
    }

    public final C1182800gmB LJII(C2052007u7 sceneKey) {
        C1182800gmB c1182800gmB;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        C1182540gll c1182540gll = LIZJ;
        c1182540gll.getClass();
        C2052007u7 c2052007u7 = C1171290gTc.LIZ;
        if (!Intrinsics.areEqual(sceneKey, c2052007u7) && (c1182800gmB = (C1182800gmB) ((LinkedHashMap) c1182540gll.LIZIZ).get(sceneKey)) != null) {
            c1182800gmB.LIZJ();
            c1182800gmB.LIZIZ("canceled by new request.");
            if (!Intrinsics.areEqual(c1182800gmB, C1171290gTc.LIZIZ)) {
                c1182800gmB.LJ(false);
            }
        }
        C1182800gmB c1182800gmBLIZ = c1182540gll.LIZ(sceneKey);
        if (c1182800gmBLIZ == null) {
            return LJI(this, 6, sceneKey, null, 4);
        }
        if (c1182540gll.LIZ == null || Intrinsics.areEqual(sceneKey, c2052007u7)) {
            return c1182800gmBLIZ;
        }
        c1182540gll.LIZIZ(sceneKey, c1182800gmBLIZ);
        return c1182800gmBLIZ;
    }

    public static void LIZ(C2052007u7 c2052007u7) {
        int iHashCode;
        Long lValueOf;
        if (c2052007u7 == null) {
            return;
        }
        final C1182800gmB c1182800gmBLIZ = LIZJ.LIZ(c2052007u7);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end sceneKey = ");
        sb.append(c2052007u7);
        sb.append(", event = ");
        if (c1182800gmBLIZ != null) {
            iHashCode = c1182800gmBLIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        Logger.d("EventTrackerDebug", StringBuilderCache.release(sb));
        if (c1182800gmBLIZ != null && c1182800gmBLIZ.LIZIZ != 0 && c1182800gmBLIZ.LJJII != -1) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                c1182800gmBLIZ.LJ(true);
                return;
            } else {
                LIZLLL.post(new Runnable() { // from class: X.0gm4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1182800gmBLIZ.LJ(true);
                    }
                });
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end event = ");
        sb2.append(c1182800gmBLIZ);
        sb2.append(", event.start = ");
        Long lValueOf2 = null;
        if (c1182800gmBLIZ != null) {
            lValueOf = Long.valueOf(c1182800gmBLIZ.LIZIZ);
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(" event.status = ");
        if (c1182800gmBLIZ != null) {
            lValueOf2 = Long.valueOf(c1182800gmBLIZ.LIZIZ);
        }
        sb2.append(lValueOf2);
        sb2.append(", just return");
        Logger.e("EventTrackerDebug", StringBuilderCache.release(sb2));
    }

    public static C1182800gmB LJI(C1182480glf c1182480glf, int i, C2052007u7 c2052007u7, Long l, int i2) {
        long jCurrentTimeMillis;
        C2052007u7 c2052007u72;
        C1182800gmB c1182800gmB = null;
        if ((i2 & 2) != 0) {
            c2052007u7 = null;
        }
        if ((i2 & 4) != 0) {
            l = null;
        }
        c1182480glf.getClass();
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        if (j >= 1000) {
            C0Z71.LIZIZ("ECSearchResultShowEventTrackerNew");
            if (c2052007u7 == null) {
                c2052007u72 = C1171290gTc.LIZ;
            } else {
                c2052007u72 = c2052007u7;
            }
            c1182800gmB = new C1182800gmB(c2052007u72);
            c1182800gmB.LIZIZ = jCurrentTimeMillis;
            c1182800gmB.LJ = 0L;
            c1182800gmB.LJFF = 0L;
            c1182800gmB.LJIJ = i;
            C1182540gll c1182540gll = LIZJ;
            if (c2052007u7 == null) {
                c2052007u7 = C1171290gTc.LIZ;
            }
            c1182540gll.LIZIZ(c2052007u7, c1182800gmB);
            c1182800gmB.LJJIJIL = NetworkStateManager.getInstance().getNetworkType();
            c1182800gmB.LJJIJL = C120C.LIZ.LIZIZ();
            if (c1182800gmB.LJJIJIL == NetworkUtils.NetworkType.NONE) {
                c1182800gmB.LJJII = 1;
                c1182800gmB.LJJIIJ = 1;
                c1182800gmB.LJJIII = "NO_NETWORK";
            }
        }
        return c1182800gmB;
    }
}
