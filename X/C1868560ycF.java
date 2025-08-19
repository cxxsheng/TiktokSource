package X;

import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.debug.api.ITempoTagShowService;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868560ycF {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.01G8] */
    public static C1868540ycD LIZ(C1868560ycF c1868560ycF, EvilEngine engine, String str, Boolean bool, Float f, CopyOnWriteArrayList copyOnWriteArrayList, boolean z, boolean z2, boolean z3, boolean z4, String str2, boolean z5, boolean z6, int i) {
        C1868610ycK c1868610ycK;
        boolean zBooleanValue;
        float fFloatValue;
        ITempoTagShowService iTempoTagShowService;
        boolean z7 = z6;
        boolean z8 = z5;
        String str3 = str2;
        boolean z9 = z4;
        boolean z10 = z3;
        boolean z11 = z;
        CopyOnWriteArrayList copyOnWriteArrayList2 = copyOnWriteArrayList;
        boolean z12 = z2;
        String str4 = str;
        if ((i & 2) != 0) {
            str4 = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            f = null;
        }
        if ((i & 16) != 0) {
            copyOnWriteArrayList2 = null;
        }
        if ((i & 64) != 0) {
            z11 = false;
        }
        if ((i & 1024) != 0) {
            z12 = false;
        }
        if ((i & 2048) != 0) {
            z10 = false;
        }
        if ((i & 4096) != 0) {
            z9 = false;
        }
        if ((i & 8192) != 0) {
            str3 = null;
        }
        if ((i & 16384) != 0) {
            z8 = false;
        }
        if ((i & 32768) != 0) {
            z7 = false;
        }
        c1868560ycF.getClass();
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (C1873190yji.LIZIZ) {
            c1868610ycK = new C1868610ycK();
            IModulesCollectorService iModulesCollectorServiceLIZ = c1868610ycK.LIZ();
            if (iModulesCollectorServiceLIZ != 0) {
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                Object obj = ((LinkedHashMap) engine.LIZJ).get("__globalProps");
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map map = (Map) obj;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                iModulesCollectorServiceLIZ.LIZLLL(new Object(linkedHashMap) { // from class: X.01G8
                    public final Map<String, Object> LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("GlobalPropsIno:%s", this.LIZ);
                    }

                    {
                        this.LIZ = linkedHashMap;
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C01G8)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C01G8) obj2).LIZ}, new Object[]{this.LIZ});
                    }
                });
            }
            c1868610ycK.LIZIZ = z11;
            if (z11 && (iTempoTagShowService = (ITempoTagShowService) ServiceManager.get().getServiceForReal(ITempoTagShowService.class)) != null) {
                iTempoTagShowService.LIZ();
            }
        } else {
            c1868610ycK = null;
        }
        C1868820ycf c1868820ycf = new C1868820ycf(c1868610ycK);
        LogMonitor logMonitor = new LogMonitor(C1873190yji.LIZIZ, engine.LJI);
        logMonitor.addILog(c1868820ycf);
        logMonitor.addILogs(engine.LJ);
        logMonitor.addILogs(copyOnWriteArrayList2);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        return new C1868540ycD(engine, str4, zBooleanValue, fFloatValue, new C1868880ycl(), c1868610ycK, c1868820ycf, logMonitor, null, C1868540ycD.LJIJJLI.addAndGet(1), z12, z10, z9, str3, z8, z7);
    }
}
