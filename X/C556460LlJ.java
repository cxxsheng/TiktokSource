package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556460LlJ extends AbstractC547890LUa {
    public static Aweme LIZIZ;
    public static FeedParam LIZJ;

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.0LaP
            @Override // X.C0LUY
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d0b1d;
            }

            @Override // X.C0LUY
            public final String getTag() {
                return "VideoAnalyze";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new ViewOnClickListenerC549640LaJ(view, this.LIZ);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(managerContext);
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
            }
        };
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(aweme)) || !C0LOM.LIZ(param)) {
            return false;
        }
        C556470LlK.LIZ(aweme, param);
        return false;
    }
}
