package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.MLFeedJXAnchorOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21638019fT {
    public final FragmentActivity LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final InterfaceC1659530tB6 LIZLLL;
    public final C1025120cfr LJ;
    public final String LJFF;
    public final AnchorDetailPageInfo LJI;
    public final boolean LJII;
    public final InterfaceC21638319fW LJIIIIZZ;
    public final C20224913y8 LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;

    public final boolean LIZ() {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        CommonAnchorStruct commonAnchorStruct = this.LIZIZ.commonAnchor;
        if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || commonAnchorBasicInfoStruct.type != 13051 || !((C20299814Oj) MLFeedJXAnchorOpt.LIZIZ.getValue()).LIZJ || (anchorAction = commonAnchorBasicInfoStruct.action) == null || anchorAction.schemaType != AnchorSchemaType.DetailPageTemplate.getValue()) {
            return false;
        }
        return true;
    }

    public C21638019fT(FragmentActivity activity, Aweme aweme, String str, InterfaceC1659530tB6 feedContext, FeedParam feedParam, C1025120cfr feedItemFragment, Fragment feedFragment, String schema, AnchorDetailPageInfo detailPageInfo, boolean z, C21638119fU c21638119fU, C20224913y8 c20224913y8) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedFragment, "feedFragment");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(detailPageInfo, "detailPageInfo");
        this.LIZ = activity;
        this.LIZIZ = aweme;
        this.LIZJ = str;
        this.LIZLLL = feedContext;
        this.LJ = feedItemFragment;
        this.LJFF = schema;
        this.LJI = detailPageInfo;
        this.LJII = z;
        this.LJIIIIZZ = c21638119fU;
        this.LJIIIZ = c20224913y8;
        this.LJIIJ = false;
        this.LJIIJJI = feedContext.feedPlayerContext().LJIJJ();
    }
}
