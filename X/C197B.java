package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.uikit.DescTextView;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.197B, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197B extends BaseMaskLayoutDelegate {
    public RemoteImageView n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIZ() throws Resources.NotFoundException {
        RemoteImageView remoteImageView;
        List<AdQpons> adQpons;
        super.LJIIIZ();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ());
        if (awemeRawAdLIZIZ != null && (adQpons = awemeRawAdLIZIZ.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
            C1032370crY.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ()));
        }
        if (C0HHR.LIZIZ(this.c) && (remoteImageView = this.n) != null) {
            TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.197I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RemoteImageView remoteImageView2 = this.a.n;
                    if (remoteImageView2 != null) {
                        remoteImageView2.sendAccessibilityEvent(128);
                    }
                }
            }, 600L);
        }
    }

    public final void LJIIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        User author;
        Aweme aweme2 = this.d;
        if (aweme2 != null && aweme2.isAd() && (aweme = this.d) != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            C196Y.LIZIZ.LJIIIIZZ(this.d, "homepage_hot");
        }
        Aweme aweme3 = this.d;
        if (aweme3 != null && aweme3.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d)) != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
            C196Y.LIZIZ.LJIIIZ(this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJII() throws Throwable {
        String nickname;
        List<AdQpons> adQpons;
        RemoteImageView remoteImageView;
        User author;
        UrlModel avatarMedium;
        String adMoreTextual;
        super.LJII();
        View viewLIZ = LIZ(R.layout.__res_0x7f0d1f83);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.yz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DescTextView descTextView = (DescTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AdQpons adQpons2 = null;
        if (!TextUtils.isEmpty(this.d.getDesc())) {
            descTextView.setText(this.d.getDesc());
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
            if (awemeRawAdLIZIZ != null) {
                adMoreTextual = awemeRawAdLIZIZ.getAdMoreTextual();
            } else {
                adMoreTextual = null;
            }
            if (!TextUtils.isEmpty(adMoreTextual)) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.d);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
                String adMoreTextual2 = awemeRawAdLIZIZ2.getAdMoreTextual();
                Intrinsics.checkNotNull(adMoreTextual2);
                descTextView.setMoreString(adMoreTextual2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(descTextView, new ACListenerS16S0200000_2(descTextView, this, 298));
        this.n = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.zx);
        if (this.d.getAuthor() != null && (author = this.d.getAuthor()) != null && author.getAvatarMedium() != null) {
            RemoteImageView remoteImageView2 = this.n;
            User author2 = this.d.getAuthor();
            if (author2 != null) {
                avatarMedium = author2.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            FrescoHelper.LJIIJJI(avatarMedium, remoteImageView2);
        } else {
            FrescoHelper.LIZIZ(this.n, AppImageUri.parse(R.drawable.ic_img_signin_defaultavatar), null);
        }
        RemoteImageView remoteImageView3 = this.n;
        if (remoteImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView3, new ACListenerS16S0200000_2(remoteImageView3, this, 299));
        }
        BaseMaskLayoutDelegate.LIZIZ(this.n, descTextView);
        RemoteImageView remoteImageView4 = this.n;
        if (remoteImageView4 != null) {
            if (SplashAdServices.LIZIZ().LIZIZ(remoteImageView4, this.b.LIZIZ())) {
                this.o = true;
            } else if (this.o) {
                SplashAdServices.LIZIZ().LIZLLL(remoteImageView4);
            }
        }
        if (AwemeRawAdExtensions.LIZIZ(this.d) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._03_res_0x7f0a048e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        User author3 = this.d.getAuthor();
        if (author3 != null) {
            nickname = author3.getNickname();
        } else {
            nickname = null;
        }
        textView.setText(nickname);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 300));
        CharSequence text = textView.getText();
        if (text != null && (!TextUtils.isEmpty(text)) && (remoteImageView = this.n) != null) {
            remoteImageView.setContentDescription(this.c.getString(R.string.__res_0x7f110838, text));
        }
        BaseMaskLayoutDelegate.LIZIZ(textView);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ());
        if (awemeRawAdLIZIZ3 != null && (adQpons = awemeRawAdLIZIZ3.getAdQpons()) != null) {
            adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._1sm_res_0x7f0ab4af);
        if (adQpons2 == null) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setText(adQpons2.LIZIZ());
        textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08259e, 0, 0, 0);
        textView2.setVisibility(0);
        Intrinsics.checkNotNull(textView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 301));
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIIZZ(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.yz) {
                if (C193I.LJIIJJI(this.g)) {
                    LJIIJ();
                    C1678580tfp.LIZIZ(this.d, "click");
                    this.f.LIZIZ(28);
                    return;
                } else {
                    LJIIJ();
                    this.f.LIZIZ(12);
                    return;
                }
            }
            if (numValueOf.intValue() == R.id.zx) {
                if (C193I.LJIIJJI(this.g)) {
                    LJIIJ();
                    C1678580tfp.LIZIZ(this.d, "click");
                    this.f.LIZIZ(27);
                    return;
                } else {
                    LJIIJ();
                    this.f.LIZIZ(11);
                    return;
                }
            }
            if (numValueOf.intValue() == R.id._03_res_0x7f0a048e) {
                if (C193I.LJIIJJI(this.g)) {
                    LJIIJ();
                    C1678580tfp.LIZIZ(this.d, "click");
                    this.f.LIZIZ(30);
                    return;
                } else {
                    LJIIJ();
                    this.f.LIZIZ(14);
                    return;
                }
            }
            if (numValueOf.intValue() != R.id._1sm_res_0x7f0ab4af) {
                return;
            }
            LJIIJ();
            this.f.LIZIZ(60);
            C1032370crY.LIZ(AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197B(ViewGroup feedAdLayout, C215161192e adMaskParams) {
        super(feedAdLayout, adMaskParams);
        Intrinsics.checkNotNullParameter(feedAdLayout, "feedAdLayout");
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
    }
}
