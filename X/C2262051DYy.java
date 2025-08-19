package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262051DYy implements C1DZF {
    public final Set<String> LIZ = new LinkedHashSet();

    @Override // X.C1DZF
    public final void clearData() {
        this.LIZ.clear();
    }

    @Override // X.C1DZF
    public final void LIZ(C2262061DYz param) {
        C1DXR c1dxr;
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        RecyclerView.ViewHolder viewHolder = param.LIZIZ;
        if (viewHolder instanceof AbstractC874340YBp) {
            if (!((AbstractC1331410kds) viewHolder).c) {
                return;
            }
        } else if (!(viewHolder instanceof ProfileAwemeHolder) || (c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolder).h2(C1DXR.class)) == null || c1dxr.LJIJI != 2) {
            return;
        }
        if (CollectionsKt___CollectionsKt.contains(this.LIZ, param.LIZ.getAid())) {
            return;
        }
        String aid = param.LIZ.getAid();
        if (aid != null) {
            this.LIZ.add(aid);
        }
        if (param.LIZJ) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        String authorUid = param.LIZ.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", C21629519e6.LJFF(param.LIZ));
        eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(param.LIZLLL));
        StringBuilder sb = new StringBuilder();
        sb.append(param.LJ);
        sb.append('_');
        sb.append(param.LIZIZ.getLayoutPosition() + 1);
        eventMapBuilderNewBuilder.appendParam("order", sb.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_animated_video_cover", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ReportDynamicCoverEvent", "com.ss.android.ugc.aweme.profile.util.ReportDynamicCoverEvent", "reportShowEvent", "(Lcom/ss/android/ugc/aweme/profile/util/IReportDynamicCoverEvent$ReportDynamicCoverParam;)V", "0");
    }
}
