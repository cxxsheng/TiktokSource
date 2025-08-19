package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0R, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0R extends AbstractC547890LUa {
    public final boolean LIZIZ = true;

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        final boolean z = this.LIZIZ;
        return new BaseDetailBottomOperation(managerContext, z) { // from class: X.0LlP
            public final boolean LJI;

            @Override // X.C0LUY
            public final String getTag() {
                return "ShareToDairyBottomOperation";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new ShareToDiaryBottomView(view, this.LIZ, this.LJI);
                }
                return null;
            }

            @Override // X.C0LUY
            public final int getLayoutId() {
                if (this.LJI) {
                    return R.layout.__res_0x7f0d0b49;
                }
                return R.layout.__res_0x7f0d0b4c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(managerContext);
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                this.LJI = z;
            }
        };
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FriendsDailyUtils.INSTANCE.getClass();
        if (!FriendsDailyUtils.LIZ() && param.getShowShareToDiaryButton() && C1093580eSH.LIZIZ.getCommonService().LJFF(aweme)) {
            return true;
        }
        return false;
    }
}
