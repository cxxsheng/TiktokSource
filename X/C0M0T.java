package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0T, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0T extends AbstractC547890LUa {
    public static Aweme LIZIZ;
    public static FeedParam LIZJ;
    public static boolean LIZLLL;

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.0M0U
            @Override // X.C0LUY
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d0b4a;
            }

            @Override // X.C0LUY
            public final String getTag() {
                return "AddToCollectBtnBottomOperation";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                View view = this.LIZIZ;
                if (view != null) {
                    return new AddToCollectBtnBottomView(view, this.LIZ);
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    @Override // X.C0LUZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3, com.ss.android.ugc.aweme.feed.param.FeedParam r4) {
        /*
            r2 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C1073000dv5.LIZJ(r3)
            r1 = 0
            if (r0 == 0) goto L12
            return r1
        L12:
            boolean r0 = r3.isMeteor()
            if (r0 != 0) goto L65
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            boolean r0 = r0.isImReduction()
            if (r0 != 0) goto L65
            boolean r0 = r3.isAwemeFromXiGua()
            if (r0 != 0) goto L65
            boolean r0 = X.C0LOM.LIZ(r4)
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C0M0T.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C0M0T.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L48
        L3e:
            boolean r0 = r2.LJ(r3, r4)
            X.C0M0T.LIZLLL = r0
            X.C0M0T.LIZIZ = r3
            X.C0M0T.LIZJ = r4
        L48:
            boolean r0 = X.C0M0T.LIZLLL
            if (r0 == 0) goto L65
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            boolean r0 = r0.needLikeToCollectBtn(r3, r4)
            if (r0 == 0) goto L65
        L54:
            r1 = 1
        L55:
            return r1
        L56:
            boolean r0 = r2.LJ(r3, r4)
            if (r0 == 0) goto L65
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            boolean r0 = r0.needLikeToCollectBtn(r3, r4)
            if (r0 == 0) goto L65
            goto L54
        L65:
            boolean r0 = r4.getShowShareToDiaryButton()
            if (r0 == 0) goto L55
            X.0eSH r0 = X.C1093580eSH.LIZIZ
            X.0eDL r0 = r0.getCommonService()
            boolean r0 = r0.LJFF(r3)
            if (r0 == 0) goto L55
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M0T.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }

    public final boolean LJ(Aweme aweme, FeedParam feedParam) {
        if (!C1093580eSH.LIZIZ.getCommonService().LJFF(aweme)) {
            return false;
        }
        if ((!Intrinsics.areEqual(feedParam.getTabName(), "like") && !Intrinsics.areEqual(feedParam.getEventType(), "collection_video")) || ((!Intrinsics.areEqual(feedParam.getFrom(), "from_profile_self") && !Intrinsics.areEqual(feedParam.getFrom(), "from_profile_other")) || C21629519e6.LJJJJLL(aweme) || C21621719cq.LJIILLIIL(aweme))) {
            return false;
        }
        if (!C1087900eJ7.LIZIZ(aweme) && !C1390260mAn.LJII(C1390260mAn.LJI(aweme), 16)) {
            return false;
        }
        return true;
    }
}
