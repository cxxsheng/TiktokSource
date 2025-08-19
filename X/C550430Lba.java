package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.young.SchoolDailyButtonBottomView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550430Lba extends AbstractC547890LUa {
    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.0LbZ
            @Override // X.C0LUY
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d0b46;
            }

            @Override // X.C0LUY
            public final String getTag() {
                return "ShootSchoolDailyBottomOperation";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new SchoolDailyButtonBottomView(view, this.LIZ);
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
        if (!Intrinsics.areEqual(param.getFrom(), "school_daily") && !Intrinsics.areEqual(param.getFrom(), "school_detail_player")) {
            return false;
        }
        return true;
    }
}
