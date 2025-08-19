package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.longpresspanel.ItemConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FNT, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FNT implements InterfaceC916060Zpx {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Set<String> LIZJ;
    public final int LIZLLL;

    public C1FNT() {
        this(true);
    }

    @Override // X.InterfaceC916060Zpx
    public final C1FNU getConfig() {
        C1FNU value = C1FNV.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @Override // X.InterfaceC916060Zpx
    public final void LIZ() {
        LJFF("updateOptRecommendUsedDate");
        if (!TextUtils.equals(C1FNS.LIZ(), C1FNS.LJFF())) {
            C1FNS.LJ().storeString("key_optimize_recommend_use_last_date", C1FNS.LJFF());
        }
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC916060Zpx
    public final void LIZIZ() {
        LJFF("markOptRecommendTipShow");
        C1FNS.LJ().storeInt("key_optimize_recommend_tip_show_times", C1FNS.LJ().getInt("key_optimize_recommend_tip_show_times", 0) + 1);
        if (!TextUtils.equals(C1FNS.LIZJ(), C1FNS.LJFF())) {
            C1FNS.LJ().storeString("key_optimize_recommend_tip_show_last_date", C1FNS.LJFF());
        }
        this.LIZJ.clear();
    }

    public final boolean LJ() {
        C1FNU value = C1FNV.LIZ.getValue();
        if (this.LIZ) {
            for (Object obj : C07MK.LIZIZ()) {
                if (Intrinsics.areEqual(((ItemConfig) obj).getIdentity(), "opt_recommend")) {
                    if (obj == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        for (Object obj2 : C07MK.LIZ()) {
            if (Intrinsics.areEqual(((ItemConfig) obj2).getIdentity(), "opt_recommend")) {
                if (obj2 == null) {
                    return false;
                }
            }
        }
        return false;
        if (!value.LIZLLL() || value.LIZIZ() <= 0 || value.LJI() <= 0 || value.LIZ() <= 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC916060Zpx
    public final boolean LIZJ() {
        if (!LJ()) {
            return false;
        }
        C1FNV c1fnv = C1FNV.LIZ;
        C1FNU value = c1fnv.getValue();
        int i = C1FNS.LJ().getInt("key_optimize_recommend_ab_version", 0);
        if (value.LIZIZ() > 0 && value.LIZIZ() > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ab_version update: ");
            sb.append(i);
            sb.append(" -> ");
            sb.append(value.LIZIZ());
            LJFF(StringBuilderCache.release(sb));
            C1FNS.LJ().storeInt("key_optimize_recommend_ab_version", value.LIZIZ());
            if (value.LJII()) {
                C1FNS.LJ().storeInt("key_optimize_recommend_tip_show_times", 0);
                LJFF("tip show times reset");
            }
            if (value.LJ()) {
                C1FNS.LJ().storeString("key_optimize_recommend_tip_show_last_date", "");
                LJFF("tip show date reset");
            }
        }
        if (this.LIZJ.size() >= c1fnv.getValue().LIZ()) {
            if (C1FNS.LIZIZ() >= this.LIZLLL) {
                if (C1FNS.LIZLLL() >= c1fnv.getValue().LJFF()) {
                    if (C1FNS.LJ().getInt("key_optimize_recommend_tip_show_times", 0) >= c1fnv.getValue().LJI()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tip累计展现");
                        sb2.append(C1FNS.LJ().getInt("key_optimize_recommend_tip_show_times", 0));
                        LJFF(StringBuilderCache.release(sb2));
                        return false;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("last_use_date:");
                    sb3.append(C1FNS.LIZ());
                    sb3.append(" , last_use_interval:");
                    sb3.append(C1FNS.LIZIZ());
                    sb3.append(", last_tip_date:");
                    sb3.append(C1FNS.LIZJ());
                    sb3.append(", last_tip_interval:");
                    sb3.append(C1FNS.LIZLLL());
                    sb3.append(", tip_show_times:");
                    sb3.append(C1FNS.LJ().getInt("key_optimize_recommend_tip_show_times", 0));
                    LJFF(StringBuilderCache.release(sb3));
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("上次展现tip日期");
                sb4.append(C1FNS.LIZJ());
                LJFF(StringBuilderCache.release(sb4));
                return false;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("上次使用优化推荐日期");
            sb5.append(C1FNS.LIZ());
            LJFF(StringBuilderCache.release(sb5));
            return false;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("累计跳过的roomId");
        sb6.append(this.LIZJ);
        LJFF(StringBuilderCache.release(sb6));
        return false;
    }

    public final void LJFF(String str) {
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String str2 = this.LIZIZ;
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(str2, str);
    }

    public C1FNT(boolean z) {
        this.LIZ = z;
        this.LIZIZ = "optimize_recommend_tip";
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = 14;
    }

    @Override // X.InterfaceC916060Zpx
    public final void LIZLLL(long j) {
        if (!LJ() || j <= 0) {
            return;
        }
        this.LIZJ.add(String.valueOf(j));
    }
}
