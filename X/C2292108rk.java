package X;

import android.animation.AnimatorSet;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2292108rk extends LandscapeFragmentBasePresenter {
    public C2298308sk u;
    public boolean v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.v = false;
        C2298308sk c2298308sk = this.u;
        if (c2298308sk != null) {
            EventBusWrapper.unregister(c2298308sk);
            AnimatorSet animatorSet = c2298308sk.s;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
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
            X.045W r0 = new X.045W
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L66:
            boolean r0 = r5.v
            if (r0 == 0) goto L73
            android.view.View r0 = r5.getView()
            r0.performClick()
            r5.v = r3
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
        throw new UnsupportedOperationException("Method not decompiled: X.C2292108rk.LLLII():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2292108rk(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ(android.view.View r14, com.ss.android.ugc.aweme.kiwi.model.QModel r15) {
        /*
            r13 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            boolean r0 = r14 instanceof android.widget.FrameLayout
            if (r0 != 0) goto La
            return
        La:
            X.08sk r3 = new X.08sk
            r5 = r14
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            android.content.Context r4 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            java.lang.String r6 = r0.g1
            java.lang.String r7 = "follow_button"
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r13.l
            if (r0 == 0) goto L76
            boolean r1 = r0.isFirst()
            r0 = 1
            if (r1 != r0) goto L76
        L2b:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            kotlin.jvm.internal.ALambdaS529S0200000_4 r9 = new kotlin.jvm.internal.ALambdaS529S0200000_4
            r0 = 79
            r9.<init>(r13, r14, r0)
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            int r10 = r0.V1
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            int r11 = r0.g2
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            java.lang.String r12 = r0.p1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.u = r3
            X.08rl r2 = new X.08rl
            r2.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r13.l
            r1 = 0
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L5b:
            r3.LIZ(r0, r1)
            X.08sk r0 = r13.u
            if (r0 == 0) goto L64
            r0.n = r2
        L64:
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 2131842355(0x7f115533, float:1.9318044E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            X.C0HHR.LIZ(r14, r0)
            return
        L74:
            r0 = r1
            goto L5b
        L76:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2292108rk.LLLFZ(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
