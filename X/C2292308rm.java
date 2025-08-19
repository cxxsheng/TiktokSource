package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2292308rm extends LandscapeFragmentBasePresenter {
    public final QUIModule u;
    public C2298608sn v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.w = false;
        C2298608sn c2298608sn = this.v;
        if (c2298608sn != null) {
            EventBusWrapper.unregister(c2298608sn);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLII() {
        /*
            r5 = this;
            r4 = 1
            r5.k = r4
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r5.l
            r2 = 0
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L7e
            int r0 = r0.getFollowStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1c:
            r3 = 0
            if (r1 == 0) goto L2c
            int r0 = r1.intValue()
            if (r0 == r4) goto L74
            int r1 = r1.intValue()
            r0 = 2
            if (r1 == r0) goto L74
        L2c:
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r5.l
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L3a
            java.lang.String r2 = r0.getAuthorUid()
        L3a:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto L74
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r5.getQuery()
            r0.visibility(r3)
            android.view.View r2 = r5.getView()
            android.view.ViewParent r1 = r2.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            X.045V r0 = new X.045V
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L66:
            boolean r0 = r5.w
            if (r0 == 0) goto L73
            android.view.View r0 = r5.getView()
            r0.performClick()
            r5.w = r3
        L73:
            return
        L74:
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r5.getQuery()
            r0 = 8
            r1.visibility(r0)
            goto L66
        L7e:
            r1 = r2
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2292308rm.LLLII():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2292308rm(Fragment fragment, QUIModule qUIModule) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = qUIModule;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ(final android.view.View r15, com.ss.android.ugc.aweme.kiwi.model.QModel r16) {
        /*
            r14 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = r14.u
            r1 = 0
            if (r0 == 0) goto L83
            android.view.View r6 = r0.getView()
        Le:
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.base.ui.AnimationImageView
            if (r0 == 0) goto L7e
            boolean r0 = r6 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L7e
            X.08sn r3 = new X.08sn
            r5 = r15
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r5 = (com.ss.android.ugc.aweme.base.ui.AnimationImageView) r5
            android.content.Context r4 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r14.LLJZ()
            java.lang.String r7 = r0.g1
            java.lang.String r8 = "follow_button"
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r14.l
            if (r0 == 0) goto L81
            boolean r2 = r0.isFirst()
            r0 = 1
            if (r2 != r0) goto L81
        L39:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.titlebar.FollowPresenter$init$1 r10 = new com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.titlebar.FollowPresenter$init$1
            r10.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r14.LLJZ()
            int r11 = r0.V1
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r14.LLJZ()
            int r12 = r0.g2
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r14.LLJZ()
            java.lang.String r13 = r0.p1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.v = r3
            X.08rn r2 = new X.08rn
            r2.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r14.l
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L66:
            r3.LIZ(r0, r1)
            X.08sn r0 = r14.v
            if (r0 == 0) goto L6f
            r0.n = r2
        L6f:
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 2131842355(0x7f115533, float:1.9318044E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            X.C0HHR.LIZ(r15, r0)
        L7e:
            return
        L7f:
            r0 = r1
            goto L66
        L81:
            r0 = 0
            goto L39
        L83:
            r6 = r1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2292308rm.LLLFZ(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
