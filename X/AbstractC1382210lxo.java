package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1382210lxo extends MomentSyncPresenter {
    public SmartImageView n;

    public abstract void Z();

    public AbstractC1382210lxo() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ns__res_0x7f0a5c81);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r5) {
        /*
            r4 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.bind(r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "moment_feed_"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto L1d
        L1b:
            java.lang.String r0 = "no_aid"
        L1d:
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            boolean r0 = X.C21629519e6.LJJJJLL(r0)
            r2 = 0
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarThumb()
        L3b:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r1 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            if (r0 == 0) goto L43
            java.util.List r2 = r0.getUrlList()
        L43:
            r1.<init>(r2)
            boolean r0 = r1.LIZ()
            if (r0 != 0) goto L7f
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
        L50:
            r0 = 1
            r1.LJJIZ = r0
            r1.callerId(r3)
            com.bytedance.lighten.loader.SmartImageView r0 = r4.n
            r1.into(r0)
            r1.display()
            com.bytedance.lighten.loader.SmartImageView r3 = r4.n
            if (r3 == 0) goto L6e
            X.08db r2 = new X.08db
            r1 = 1056964608(0x3f000000, float:0.5)
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r3, r2)
        L6e:
            com.bytedance.lighten.loader.SmartImageView r3 = r4.n
            if (r3 == 0) goto L7e
            kotlin.jvm.internal.ALambdaS913S0100000_29 r2 = new kotlin.jvm.internal.ALambdaS913S0100000_29
            r0 = 211(0xd3, float:2.96E-43)
            r2.<init>(r4, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.onDebounceClick(r0, r3, r2)
        L7e:
            return
        L7f:
            r0 = 2131241113(0x7f082899, float:1.809858E38)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            goto L50
        L87:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarThumb()
            goto L3b
        L96:
            r0 = r2
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1382210lxo.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
