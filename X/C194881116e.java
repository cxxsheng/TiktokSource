package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;

/* renamed from: X.116e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194881116e {
    public final int LIZ;
    public int LIZIZ = -1;
    public boolean LIZJ;

    public C194881116e(int i) {
        this.LIZ = i;
    }

    public final void LIZ(int i) {
        boolean z;
        if (!this.LIZJ) {
            return;
        }
        SocialLog.LIZ.LIZLLL("Notice_Consis", "Group Consistency onRequest: group: " + i + ", desiredGroup: " + this.LIZIZ + ", detailType: " + this.LIZ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_count_group", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("notice_data_group", i);
        if (this.LIZIZ == i) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_equal_group", SocialExtentionsKt.LIZIZ(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("is_high_fans", SocialExtentionsKt.LIZIZ(Boolean.valueOf(!C205160159n.LIZIZ())));
        eventMapBuilderNewBuilder.appendParam("detail_type", this.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_group_consistency", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeGroupConsistencyMonitor", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeGroupConsistencyMonitor", "onRequest", "(I)V", "0");
        this.LIZIZ = -1;
        this.LIZJ = false;
    }
}
