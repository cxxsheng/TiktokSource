package X;

import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicBubbleTimeManager;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicLabelTimeManager;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2309361FKx implements C1FLL {
    public final String LIZ;
    public ActivityTopicLabelTimeManager LIZIZ;
    public ActivityTopicBubbleTimeManager LIZJ;
    public ActivityTopicTitleTimeManager LIZLLL;

    @Override // X.C1FLL
    public final void LIZ() {
    }

    public abstract String LJIIIZ();

    @Override // X.C1FLL
    public final void LJJLIIIJL() {
    }

    @Override // X.C1FLL
    public final void getFragment() {
    }

    @Override // X.C1FLL
    public final void onEnter() {
        ActivityTopicLabelTimeManager activityTopicLabelTimeManager = this.LIZIZ;
        if (activityTopicLabelTimeManager != null) {
            activityTopicLabelTimeManager.LJFF();
        }
        ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager = this.LIZJ;
        if (activityTopicBubbleTimeManager != null) {
            activityTopicBubbleTimeManager.LJFF();
        }
    }

    @Override // X.C1FLL
    public final void LIZIZ() {
        String activityId;
        ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager = this.LIZJ;
        if (activityTopicBubbleTimeManager != null) {
            activityTopicBubbleTimeManager.LIZ();
        }
        ActivityTopicLabelTimeManager activityTopicLabelTimeManager = this.LIZIZ;
        if (activityTopicLabelTimeManager != null) {
            activityTopicLabelTimeManager.LIZ();
        }
        ActivityTopicTitleTimeManager activityTopicTitleTimeManager = this.LIZLLL;
        if (activityTopicTitleTimeManager != null) {
            activityTopicTitleTimeManager.LIZ();
        }
        String str = this.LIZ;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ = LJIIIIZZ();
        if (activityTopicTabConfigLJIIIIZZ == null || (activityId = activityTopicTabConfigLJIIIIZZ.getActivityId()) == null) {
            activityId = "";
        }
        ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager2 = new ActivityTopicBubbleTimeManager(str, activityId, new ALambdaS934S0100000_50(this, 111));
        this.LIZJ = activityTopicBubbleTimeManager2;
        activityTopicBubbleTimeManager2.LIZIZ();
        ActivityTopicLabelTimeManager activityTopicLabelTimeManager2 = new ActivityTopicLabelTimeManager(this.LIZ, new ALambdaS934S0100000_50(this, 112));
        this.LIZIZ = activityTopicLabelTimeManager2;
        activityTopicLabelTimeManager2.LIZIZ();
        ActivityTopicTitleTimeManager activityTopicTitleTimeManager2 = new ActivityTopicTitleTimeManager(this.LIZ, new ALambdaS934S0100000_50(this, 113));
        this.LIZLLL = activityTopicTitleTimeManager2;
        activityTopicTitleTimeManager2.LIZIZ();
    }

    public AbstractC2309361FKx(String activityTabId, String tabType, ActivityTopicTabInfo renderConfig) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(renderConfig, "renderConfig");
        this.LIZ = activityTabId;
    }
}
