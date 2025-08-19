package X;

import Y.AObjectS165S0100000_28;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320330kM0 extends AbstractC1319510kKg implements C0M3Z {
    public AnalysisStayTimeFragmentComponent a;
    public C1319820kLB b;

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        this.b = hotSpotDetailPageContext;
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = new AnalysisStayTimeFragmentComponent(hotSpotDetailPageContext.a, true);
        this.a = analysisStayTimeFragmentComponent;
        analysisStayTimeFragmentComponent.d = this;
        hotSpotDetailPageContext.i.h.observe(hotSpotDetailPageContext.a, new AObjectS165S0100000_28(this, 70));
    }

    @Override // X.C0M3Z
    public final StayTimeEvent LLLLLLLLLL(StayTimeEvent stayTimeEvent) {
        FeedParam feedParam;
        int i;
        String yszCid;
        FeedParam feedParam2;
        FeedParam feedParam3;
        HotSpotMainViewModel hotSpotMainViewModel;
        Intrinsics.checkNotNull(stayTimeEvent);
        C1319820kLB c1319820kLB = this.b;
        if (c1319820kLB != null && (feedParam = c1319820kLB.c) != null) {
            stayTimeEvent.LJJIIJZLJL = feedParam.getOutAwemeId();
            stayTimeEvent.LJJJLZIJ = feedParam.getPreviousPage();
            C1319820kLB c1319820kLB2 = this.b;
            if (c1319820kLB2 != null && (hotSpotMainViewModel = c1319820kLB2.f) != null) {
                i = hotSpotMainViewModel.s;
            } else {
                i = 0;
            }
            stayTimeEvent.LJJIIJ = i;
            String yszCid2 = null;
            if (c1319820kLB2 != null && (feedParam3 = c1319820kLB2.c) != null) {
                yszCid = feedParam3.getYszCid();
            } else {
                yszCid = null;
            }
            if (!TextUtils.isEmpty(yszCid)) {
                C1319820kLB c1319820kLB3 = this.b;
                if (c1319820kLB3 != null && (feedParam2 = c1319820kLB3.c) != null) {
                    yszCid2 = feedParam2.getYszCid();
                }
                stayTimeEvent.LIZLLL("ysz_cid", yszCid2);
            }
        }
        return stayTimeEvent;
    }
}
