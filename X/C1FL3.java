package X;

import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FL3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FL3 implements C1FL6 {
    public final ActivityTopicTabInfo LIZ;
    public final String LIZIZ;
    public ActivityTopicTabConfig LIZJ;

    @Override // X.C1FL6
    public final C1FLI LIZJ() {
        return null;
    }

    @Override // X.C1FL6
    public final void LJ() {
    }

    @Override // X.C1FL6
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C1FL6
    public final void LJII() {
    }

    @Override // X.C1FL6
    public final boolean s2() {
        return false;
    }

    @Override // X.C1FL6
    public final ActivityTopicTabConfig LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.C1FL6
    public final ActivityTopicTabInfo getActivityInfo() {
        return this.LIZ;
    }

    @Override // X.C1FL6
    public final String getTabId() {
        return this.LIZIZ;
    }

    @Override // X.C1FL6
    public final Pair<Boolean, Long> LIZLLL() {
        return C1FL1.LIZIZ(this.LIZ);
    }

    @Override // X.C1FL6
    public final void LJI() {
        C1BTG.LIZIZ.LIZLLL("ActivityTab", "[ActivityTopicConfig]tryUpdateSchema");
        ActivityTopicTabConfig activityTopicTabConfig = this.LIZJ;
        if (activityTopicTabConfig == null) {
            return;
        }
        C1FL1.LIZJ(this.LIZIZ, activityTopicTabConfig);
    }

    public C1FL3(ActivityTopicTabInfo config, String activityTabId) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        this.LIZ = config;
        this.LIZIZ = activityTabId;
        C1BTG c1btg = C1BTG.LIZIZ;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("ActivityTab", "[ActivityTopicConfig]resetConfig");
        }
        Pair<Integer, String> pairLIZLLL = C2309381FKz.LIZLLL(config);
        if (pairLIZLLL.getFirst().intValue() != 0) {
            C2309371FKy.LIZJ(activityTabId, 5, 0L, 0L, new C1FLO(2, pairLIZLLL.getFirst().intValue(), null), null, null, null, null);
            this.LIZJ = null;
            return;
        }
        Triple tripleLIZLLL = C1FL1.LIZLLL(config, activityTabId);
        boolean zBooleanValue = ((Boolean) tripleLIZLLL.getFirst()).booleanValue();
        long jLongValue = ((Number) tripleLIZLLL.getSecond()).longValue();
        long jLongValue2 = ((Number) tripleLIZLLL.getThird()).longValue();
        if (!zBooleanValue) {
            this.LIZJ = null;
            C2309371FKy.LIZJ(activityTabId, 4, jLongValue, jLongValue2, new C1FLO(0, 0, config), null, null, null, null);
            return;
        }
        C2309371FKy.LIZJ(activityTabId, 0, jLongValue, jLongValue2, new C1FLO(0, 0, config), null, null, null, null);
        ActivityTopicTabConfig tabConfig = config.getTabConfig();
        if (tabConfig != null) {
            tabConfig.getActivityId();
        }
        this.LIZJ = config.getTabConfig();
    }
}
