package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556480LlL extends AbstractC547890LUa {
    public static Aweme LIZIZ;
    public static FeedParam LIZJ;
    public static boolean LIZLLL;

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lbk
            @Override // X.C0LUY
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d0b5d;
            }

            @Override // X.C0LUY
            public final String getTag() {
                return "BrowseRecord";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new BrowseRecordView(view, this.LIZ);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(managerContext);
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
            public final void LIZ(boolean z) {
                BrowseRecordView browseRecordView;
                super.LIZ(z);
                View view = this.LIZIZ;
                if (view != null) {
                    view.setVisibility(0);
                    AbstractC550300LbN abstractC550300LbN = this.LIZJ;
                    if ((abstractC550300LbN instanceof BrowseRecordView) && (browseRecordView = (BrowseRecordView) abstractC550300LbN) != null && !browseRecordView.Z) {
                        view.setAlpha(0.0f);
                    } else {
                        view.setAlpha(1.0f);
                    }
                }
            }
        };
    }

    public final boolean LJ(Aweme aweme, FeedParam feedParam) {
        if (AccountProxyService.userService().isMe(aweme.getAuthorUid()) && feedParam.isVideoDiary() && !Intrinsics.areEqual(feedParam.getEventType(), "monthly_diary")) {
            return true;
        }
        return false;
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1073000dv5.LIZJ(aweme)) {
            return false;
        }
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(aweme) && !MomentService.INSTANCE.LJJJJZI(aweme)) {
            return false;
        }
        if (C0LOM.LIZ(param)) {
            if (!Intrinsics.areEqual(LIZJ, param) || !Intrinsics.areEqual(LIZIZ, aweme)) {
                LIZLLL = C114G.LIZIZ.LJI(aweme, 2, param.getEventType());
                LIZIZ = aweme;
                LIZJ = param;
            }
            if (!LIZLLL && !LJ(aweme, param)) {
                return false;
            }
            return true;
        }
        if (!C114G.LIZIZ.LJI(aweme, 2, param.getEventType()) && !LJ(aweme, param)) {
            return false;
        }
        return true;
    }
}
