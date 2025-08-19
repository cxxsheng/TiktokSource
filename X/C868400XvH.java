package X;

import Y.AConsumerS142S0300000_19;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C868400XvH extends SearchBasePresenter {
    public RatingBar i;
    public FollowUserBtn j;
    public ImageView k;
    public AConsumerS142S0300000_19 l;

    /* renamed from: m, reason: collision with root package name */
    public C19442610vF f2487m;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            d0(getView());
        }
        c0(model);
    }

    public final void d0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = (FollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbj);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myl);
        this.i = (RatingBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ve0);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(com.ss.android.ugc.aweme.base.SearchCardParams r8) {
        /*
            r7 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r8.f8617m
            if (r5 == 0) goto Le9
            com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn r2 = r7.j
            r4 = 0
            if (r2 == 0) goto L39
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize.LIZ()
            if (r0 != 0) goto L20
            X.10vF r1 = new X.10vF
            X.0XvO r0 = new X.0XvO
            r0.<init>(r5)
            r1.<init>(r2, r0, r4)
            r7.f2487m = r1
        L20:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize.LIZ()
            if (r0 != 0) goto L39
            com.ss.android.ugc.aweme.profile.model.User r1 = r5.getAuthor()
            if (r1 == 0) goto L39
            int r0 = r2.getVisibility()
            if (r0 != 0) goto L39
            X.10vF r0 = r7.f2487m
            if (r0 == 0) goto L39
            r0.LJ(r1)
        L39:
            android.widget.ImageView r3 = r7.k
            r2 = 8
            if (r3 == 0) goto La4
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize.LIZ()
            if (r0 != 0) goto Lef
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r7.h
            r6 = 0
            if (r0 == 0) goto Lec
            X.0Xl7 r0 = r0.a
            if (r0 == 0) goto Lec
            X.0Y3t r0 = r0.LJIJI()
            if (r0 == 0) goto Lec
            java.lang.String r1 = r0.getIdentifier()
        L58:
            java.lang.String r0 = "key_container_follow"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r7.h
            if (r0 == 0) goto Lea
            X.0Xl7 r0 = r0.a
            if (r0 == 0) goto Lea
            X.0Y3t r0 = r0.LJIJI()
            if (r0 == 0) goto Lea
            java.lang.String r1 = r0.getIdentifier()
        L72:
            java.lang.String r0 = "key_container_dynamic"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r7.h
            if (r0 == 0) goto L8c
            X.0Xl7 r0 = r0.a
            if (r0 == 0) goto L8c
            X.0Y3t r0 = r0.LJIJI()
            if (r0 == 0) goto L8c
            java.lang.String r6 = r0.getIdentifier()
        L8c:
            java.lang.String r0 = "key_container_familiar"
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto Lef
        L94:
            boolean r0 = X.C877450YNo.LJI(r5)
            if (r0 != 0) goto Lef
            boolean r0 = X.C10W6.LJIIL(r5)
            if (r0 == 0) goto Lef
            r0 = 0
        La1:
            r3.setVisibility(r0)
        La4:
            com.ss.android.ugc.aweme.profile.model.User r3 = r5.getAuthor()
            if (r3 == 0) goto Lbd
            android.view.View r0 = r7.getView()
            r0.setVisibility(r4)
            Y.AConsumerS142S0300000_19 r0 = r7.l
            if (r0 != 0) goto Lbd
            Y.AConsumerS142S0300000_19 r1 = new Y.AConsumerS142S0300000_19
            r0 = 3
            r1.<init>(r3, r7, r8, r0)
            r7.l = r1
        Lbd:
            com.ss.android.ugc.aweme.poi.widget.RatingBar r6 = r7.i
            if (r6 == 0) goto Le9
            java.lang.String r0 = r5.getRateScore()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lf2
            r3 = 1
            java.lang.String r1 = "rate"
            java.lang.String r0 = ""
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r3)
            if (r0 == 0) goto Lf2
            r6.setVisibility(r4)
            java.lang.String r1 = r5.getRateScore()
            java.lang.String r0 = "getRateScore(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            float r0 = java.lang.Float.parseFloat(r1)
            r6.setStar(r0)
        Le9:
            return
        Lea:
            r1 = r6
            goto L72
        Lec:
            r1 = r6
            goto L58
        Lef:
            r0 = 8
            goto La1
        Lf2:
            r6.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C868400XvH.c0(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        d0(view);
    }
}
