package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pizza_impl.data.InternalFetchType;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzPopViewConfigErrorMonitorMobAB;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wa5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790340wa5 {
    public final PzDomain LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public C1790350wa6 LIZLLL;

    public final List<C1790480waJ> LIZLLL(List<String> list) {
        C1790480waJ c1790480waJLJII;
        if (list != null && !list.isEmpty()) {
            C1790350wa6 c1790350wa6LIZJ = LIZJ(InternalFetchType.GET_STRATEGIES, "");
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (c1790350wa6LIZJ != null && (c1790480waJLJII = c1790350wa6LIZJ.LJII(str)) != null) {
                    arrayList.add(c1790480waJLJII);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<C1790490waK> LIZIZ(String componentType) {
        Object value;
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        C1790350wa6 c1790350wa6LIZJ = LIZJ(InternalFetchType.GET_COMPONENTS, componentType);
        if (c1790350wa6LIZJ != null) {
            c1790350wa6LIZJ.LJIIIIZZ();
            Map<String, C1790490waK> map = c1790350wa6LIZJ.LJII;
            if (map != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (Intrinsics.areEqual(componentType, ((C1790490waK) entry.getValue()).LJFF()) && (value = entry.getValue()) != null) {
                        arrayList.add(value);
                    }
                }
                return arrayList;
            }
            List<C1790490waK> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final C1790490waK LIZ(String componentId) {
        C1790490waK c1790490waKLIZ;
        Integer numValueOf;
        List<C1790490waK> listLIZIZ;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C1790350wa6 c1790350wa6LIZJ = LIZJ(InternalFetchType.GET_COMPONENT, componentId);
        Integer numValueOf2 = null;
        if (c1790350wa6LIZJ != null) {
            c1790490waKLIZ = c1790350wa6LIZJ.LIZ(componentId);
            if (c1790490waKLIZ == null) {
            }
            return c1790490waKLIZ;
        }
        c1790490waKLIZ = null;
        if (Intrinsics.areEqual(this.LIZ.LIZ, PzDomainName.PopView.getValue()) && ((Boolean) PzPopViewConfigErrorMonitorMobAB.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getComponentModel null componentId ");
            sb.append(componentId);
            sb.append(" dataSource ");
            if (c1790350wa6LIZJ != null) {
                numValueOf = Integer.valueOf(c1790350wa6LIZJ.LJIIIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" configHasInited ");
            sb.append(this.LIZJ);
            sb.append(" components ");
            if (c1790350wa6LIZJ != null) {
                listLIZIZ = c1790350wa6LIZJ.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            sb.append(listLIZIZ);
            ALog.i("LoggerPizzaConfig", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("componentId ");
            sb2.append(componentId);
            sb2.append(" source ");
            if (c1790350wa6LIZJ != null) {
                numValueOf2 = Integer.valueOf(c1790350wa6LIZJ.LJIIIZ);
            }
            sb2.append(numValueOf2);
            sb2.append(" configHasInited ");
            sb2.append(this.LIZJ);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Pizza Config Null ");
            sb3.append(componentId);
            EnsureManager.ensureNotReachHere(illegalArgumentException, StringBuilderCache.release(sb3));
        }
        return c1790490waKLIZ;
    }

    public C1790340wa5(PzDomain domain, boolean z) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = domain;
        this.LIZIZ = z;
    }

    public final C1790350wa6 LIZJ(InternalFetchType internalFetchType, String str) {
        C1790350wa6 c1790350wa6LJ;
        String strLJFF;
        String strLIZJ;
        if (this.LIZIZ) {
            if (!this.LIZJ) {
                this.LIZLLL = this.LIZ.LJ(C0UMH.LIZ(internalFetchType, str));
                this.LIZJ = true;
            }
            c1790350wa6LJ = this.LIZLLL;
        } else {
            c1790350wa6LJ = this.LIZ.LJ(C0UMH.LIZ(internalFetchType, str));
            this.LIZLLL = c1790350wa6LJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConfigData, domain:");
        Integer numValueOf = null;
        if (c1790350wa6LJ != null) {
            strLJFF = c1790350wa6LJ.LJFF();
        } else {
            strLJFF = null;
        }
        sb.append(strLJFF);
        sb.append(" , data hash:");
        if (c1790350wa6LJ != null) {
            strLIZJ = c1790350wa6LJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(" source:");
        if (c1790350wa6LJ != null) {
            numValueOf = Integer.valueOf(c1790350wa6LJ.LJIIIZ);
        }
        sb.append(numValueOf);
        AbstractC1790550waQ.LIZLLL("Domain", StringBuilderCache.release(sb));
        if (c1790350wa6LJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("domain ");
            sb2.append(this.LIZ.LIZ);
            sb2.append(" configStable. ");
            sb2.append(this.LIZIZ);
            sb2.append(' ');
            ALog.i("LoggerPizzaConfig", StringBuilderCache.release(sb2));
        }
        return c1790350wa6LJ;
    }
}
