package X;

import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;

/* renamed from: X.0clb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028680clb extends C0O4A {
    public final /* synthetic */ C1028700cld LJ;

    @Override // X.C0O4A
    public final void LJ() {
        String anchorId;
        String enterFromMerge;
        LIZIZ("store_type", "window");
        LIZIZ("entrance_location", "live_finish_page");
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData = this.LJ.LIZ;
        String followStatus = null;
        if (ecomWindowRankGuideCardData != null) {
            anchorId = ecomWindowRankGuideCardData.getAnchorId();
        } else {
            anchorId = null;
        }
        LIZIZ("author_id", anchorId);
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData2 = this.LJ.LIZ;
        if (ecomWindowRankGuideCardData2 != null) {
            followStatus = ecomWindowRankGuideCardData2.getFollowStatus();
        }
        LIZIZ("follow_status", followStatus);
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData3 = this.LJ.LIZ;
        if (ecomWindowRankGuideCardData3 == null || (enterFromMerge = ecomWindowRankGuideCardData3.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        LIZIZ("store_source_page", enterFromMerge);
        LIZIZ("store_group_type", "live");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1028680clb(String str, C1028700cld c1028700cld) {
        super(str);
        this.LJ = c1028700cld;
    }
}
