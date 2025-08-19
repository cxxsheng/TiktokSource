package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0S, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0S extends AbstractC547890LUa {
    public static Aweme LIZJ;
    public static FeedParam LIZLLL;
    public static boolean LJ;
    public final boolean LIZIZ = true;

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        final boolean z = this.LIZIZ;
        return new BaseDetailBottomOperation(managerContext, z) { // from class: X.0LlR
            public final boolean LJI;

            @Override // X.C0LUY
            public final String getTag() {
                return "ShareDairyButtonBottomOperation";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new ShareDairyButtonBottomView(view, this.LIZ, this.LJI);
                }
                return null;
            }

            @Override // X.C0LUY
            public final int getLayoutId() {
                if (this.LJI) {
                    return R.layout.__res_0x7f0d0b49;
                }
                return R.layout.__res_0x7f0d0b4b;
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
        if (aweme.isMeteor() || C1073000dv5.LIZJ(aweme) || IMProxy.get().isImReduction() || aweme.isAwemeFromXiGua()) {
            return false;
        }
        if (C0LOM.LIZ(param)) {
            if (!Intrinsics.areEqual(LIZLLL, param) || !Intrinsics.areEqual(LIZJ, aweme)) {
                LJ = LJ(aweme, param);
                LIZJ = aweme;
                LIZLLL = param;
            }
            return LJ;
        }
        return LJ(aweme, param);
    }

    public final boolean LJ(Aweme aweme, FeedParam feedParam) {
        if (!C1093580eSH.LIZIZ.getCommonService().LJFF(aweme)) {
            return false;
        }
        if ((!Intrinsics.areEqual(feedParam.getTabName(), "like") && !Intrinsics.areEqual(feedParam.getEventType(), "collection_video")) || ((!Intrinsics.areEqual(feedParam.getFrom(), "from_profile_self") && !Intrinsics.areEqual(feedParam.getFrom(), "from_profile_other")) || C21629519e6.LJJJJLL(aweme))) {
            return false;
        }
        if (!C1087900eJ7.LIZIZ(aweme) && !C1390260mAn.LJII(C1390260mAn.LJI(aweme), 16)) {
            return false;
        }
        return true;
    }
}
