package X;

import Y.ACallableS437S0100000_51;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPP {
    public int LIZ;
    public C1GPR LJI;
    public long LJIIIIZZ;
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZJ = new HashMap<>();
    public final ConcurrentHashSet<String> LIZLLL = new ConcurrentHashSet<>();
    public final HashSet<String> LJ = new HashSet<>();
    public final HashSet<String> LJFF = new HashSet<>();
    public final C1GPS LJII = new C1GPS();

    public static void LIZLLL(String str) {
        C779860Ubl.LIZJ("SocialGoldRulesManager", str);
        C1GPY.LIZIZ.logRemindForTest(str);
    }

    public final boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.LIZIZ.containsKey(str);
    }

    public final void LIZ(int i, String aid) {
        String strLJFF;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (TextUtils.isEmpty(aid)) {
            return;
        }
        if (!this.LIZIZ.containsKey(aid)) {
            Task.callInBackground(new ACallableS437S0100000_51(this, 18));
        }
        this.LIZIZ.put(aid, Integer.valueOf(i));
        Integer num = this.LIZJ.get(aid);
        if (num != null && (iIntValue = num.intValue()) > this.LIZ) {
            this.LIZ = iIntValue;
        }
        C1GPY.LIZIZ.taskLiveDate().setValue(new C1355760lH9(aid, i, 1));
        INativeGoldTaskManager iNativeGoldTaskManagerLIZ = DowngradeNativeGoldTaskManagerImpl.LIZ();
        if (iNativeGoldTaskManagerLIZ != null) {
            C1GPR c1gpr = this.LJI;
            if (c1gpr == null || (strLJFF = c1gpr.LJFF()) == null) {
                strLJFF = "";
            }
            iNativeGoldTaskManagerLIZ.setTaskDoing(aid, strLJFF);
        }
    }

    public final boolean LIZJ(String str, boolean z) {
        int iIntValue;
        C1GPR c1gpr = this.LJI;
        if (c1gpr == null) {
            return false;
        }
        if (this.LIZ > 0) {
            Integer numValueOf = this.LIZJ.get(str);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(this.LIZJ.size() + 1);
            }
            int iIntValue2 = numValueOf.intValue();
            int i = iIntValue2 - this.LIZ;
            if (iIntValue2 != 1) {
                Integer numLIZ = c1gpr.LIZ();
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 1;
                }
                if (i < iIntValue) {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("interval is ");
                        sb.append(i);
                        sb.append(" but need displayIntervalNum:");
                        sb.append(c1gpr.LIZ());
                        LIZLLL(StringBuilderCache.release(sb));
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
