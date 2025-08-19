package X;

import Y.AComparatorS80S0000000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.CertRuleStatusMap;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ido, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254490ido {
    public static final C1254520idr LJI = new C1254520idr();
    public long LIZ;
    public long LIZJ;
    public String LIZIZ = "off";
    public List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public final CertRuleStatusMap LJ = new CertRuleStatusMap();
    public ArrayList<ControlRule> LJFF = new ArrayList<>();

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJsonObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final synchronized JSONObject LIZIZ() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("hook_version", this.LIZ);
            jSONObject.put("customs_switch", this.LIZIZ);
            jSONObject.put("cert_version", this.LIZJ);
            jSONObject.put("cert_data", this.LJ.toJsonObject$route_monitor_release());
            jSONObject.put("ignore_condition_key_list", C599902Fm.LJ(this.LIZLLL));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRuleResponseData", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
        }
        return jSONObject;
    }

    public final boolean LIZ(C1254490ido c1254490ido) {
        boolean z;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("merge() called with: controlRuleResponseData = ");
        sb.append(c1254490ido);
        logger.i("ControlRuleResponseData", StringBuilderCache.release(sb));
        boolean z2 = false;
        if (c1254490ido == null) {
            return false;
        }
        synchronized (this) {
            long j = this.LIZJ;
            long j2 = c1254490ido.LIZJ;
            z = true;
            if (j < j2 || (C1250900iY1.LIZ().LJIIZILJ() && j <= j2)) {
                long j3 = this.LIZJ;
                this.LIZ = Math.max(c1254490ido.LIZ, this.LIZ);
                this.LIZJ = c1254490ido.LIZJ;
                this.LIZIZ = c1254490ido.LIZIZ;
                this.LJ.mergeWithStatus$route_monitor_release(c1254490ido.LJ, "merge");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("certData merge success, oldCertVersion = ");
                sb2.append(j3);
                sb2.append(",newCertVersion = ");
                sb2.append(c1254490ido.LIZJ);
                sb2.append(",certData.size = ");
                sb2.append(this.LJ.size());
                sb2.append(",certData = ");
                sb2.append(this.LJ);
                logger.i("ControlRuleResponseData", StringBuilderCache.release(sb2));
                z2 = true;
            }
            ArrayList<ControlRule> arrayList = new ArrayList<>();
            Collection<C1254470idm> collectionValues = this.LJ.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "certData.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                Iterator<ControlRule> it2 = ((C1254470idm) it.next()).LIZIZ.iterator();
                while (it2.hasNext()) {
                    ControlRule next = it2.next();
                    if (next.getStrategyType() == 1) {
                        arrayList.add(next);
                    }
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS80S0000000_27(27));
            }
            this.LJFF = arrayList;
            Logger.LIZJ.i("ControlRuleResponseData", "dynamicControlRuleList merge success, dynamicControlRuleList.size = " + this.LJFF.size() + ",dynamicControlRuleList = " + CollectionsKt___CollectionsKt.joinToString$default(this.LJFF, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            if (!Intrinsics.areEqual(c1254490ido.LIZLLL, this.LIZLLL)) {
                this.LIZLLL = c1254490ido.LIZLLL;
            } else {
                z = z2;
            }
        }
        return z;
    }
}
