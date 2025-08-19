package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate;
import com.ss.android.ugc.aweme.ad.view.AdTagGroup;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.ad.AdRatingView;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.uikit.DescTextView;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.197A, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197A extends BaseMaskLayoutDelegate {
    public RemoteImageView n;
    public final float o;
    public final float p;

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIZ() throws Resources.NotFoundException {
        RemoteImageView remoteImageView;
        List<AdQpons> adQpons;
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        super.LJIIIZ();
        Aweme aweme = this.d;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getPkgInfos() != null) {
            if (C193I.LJIIJJI(this.g)) {
                str = "draw_ad";
            } else {
                str = "background_ad";
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(this.d), "othershow", null);
            c19818112ZcLJ.LIZLLL("download_compliance", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ());
        if (awemeRawAdLIZIZ2 != null && (adQpons = awemeRawAdLIZIZ2.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
            C1032370crY.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ()));
        }
        if (C0HHR.LIZIZ(this.c) && (remoteImageView = this.n) != null) {
            TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.197H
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

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJII() throws Throwable {
        User author;
        String nickname;
        Float fValueOf;
        String appInstall;
        String appInstall2;
        String appInstall3;
        float fFloatValue;
        PkgInfos pkgInfos;
        int iDip2Px;
        List<AdQpons> adQpons;
        AwemeSplashInfo splashInfo;
        float f;
        String versionName;
        String developerName;
        String policyUrl;
        String permissionUrl;
        String policyUrl2;
        String permissionUrl2;
        String[] appCategory;
        PkgInfos pkgInfos2;
        User author2;
        UrlModel avatarMedium;
        String adMoreTextual;
        super.LJII();
        View viewLIZ = LIZ(R.layout.__res_0x7f0d1f81);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(descTextView, this);
        BaseMaskLayoutDelegate.LIZIZ(descTextView);
        this.n = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.zx);
        if (this.d.getAuthor() != null && (author2 = this.d.getAuthor()) != null && author2.getAvatarMedium() != null) {
            RemoteImageView remoteImageView = this.n;
            User author3 = this.d.getAuthor();
            if (author3 != null) {
                avatarMedium = author3.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            FrescoHelper.LJIIJJI(avatarMedium, remoteImageView);
        } else {
            FrescoHelper.LIZIZ(this.n, AppImageUri.parse(R.drawable.ic_img_signin_defaultavatar), null);
        }
        RemoteImageView remoteImageView2 = this.n;
        if (remoteImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, this);
        }
        BaseMaskLayoutDelegate.LIZIZ(this.n);
        if (AwemeRawAdExtensions.LIZIZ(this.d) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._03_res_0x7f0a048e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.d);
        String str = "";
        if ((awemeRawAdLIZIZ3 == null || (pkgInfos2 = awemeRawAdLIZIZ3.getPkgInfos()) == null || (nickname = pkgInfos2.getAppName()) == null) && ((author = this.d.getAuthor()) == null || (nickname = author.getNickname()) == null)) {
            nickname = "";
        }
        textView.setText(nickname);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        BaseMaskLayoutDelegate.LIZIZ(textView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._0j_res_0x7f0a047a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._1__res_0x7f0a04bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        AdRatingView adRatingView = (AdRatingView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.xk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._0g_res_0x7f0a0477);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ4 != null) {
            fValueOf = Float.valueOf(awemeRawAdLIZIZ4.getAppLike());
        } else {
            fValueOf = null;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ5 != null) {
            appInstall = awemeRawAdLIZIZ5.getAppInstall();
        } else {
            appInstall = null;
        }
        if (TextUtils.isEmpty(appInstall) && fValueOf != null && fValueOf.floatValue() < 4.0f) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ6 != null) {
            appInstall2 = awemeRawAdLIZIZ6.getAppInstall();
        } else {
            appInstall2 = null;
        }
        if (TextUtils.isEmpty(appInstall2)) {
            textView2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        } else {
            AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.d);
            if (awemeRawAdLIZIZ7 != null) {
                appInstall3 = awemeRawAdLIZIZ7.getAppInstall();
            } else {
                appInstall3 = null;
            }
            textView2.setText(appInstall3);
        }
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        adRatingView.setRatingProgress(fFloatValue);
        if (fValueOf != null && fValueOf.floatValue() < 4.0f) {
            adRatingView.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        BaseMaskLayoutDelegate.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ8 != null && (appCategory = awemeRawAdLIZIZ8.getAppCategory()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._2z_res_0x7f0a04da);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            AdTagGroup adTagGroup = (AdTagGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            if (appCategory.length == 0) {
                adTagGroup.setVisibility(8);
            } else {
                ArrayList arrayList = new ArrayList();
                for (String str2 : appCategory) {
                    if (str2.length() <= 6) {
                        arrayList.add(str2);
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
                adTagGroup.setTagList((String[]) array);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adTagGroup, this);
            BaseMaskLayoutDelegate.LIZIZ(adTagGroup);
        }
        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ9 != null) {
            pkgInfos = awemeRawAdLIZIZ9.getPkgInfos();
        } else {
            pkgInfos = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._1o3_res_0x7f0ab420);
        if (pkgInfos != null && (permissionUrl2 = pkgInfos.getPermissionUrl()) != null && permissionUrl2.length() > 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, this);
            BaseMaskLayoutDelegate.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._1o4_res_0x7f0ab421);
        if (pkgInfos != null && (policyUrl2 = pkgInfos.getPolicyUrl()) != null && policyUrl2.length() > 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, this);
            BaseMaskLayoutDelegate.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
        }
        if (pkgInfos == null || (((policyUrl = pkgInfos.getPolicyUrl()) == null || policyUrl.length() == 0) && ((permissionUrl = pkgInfos.getPermissionUrl()) == null || permissionUrl.length() == 0))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.pcu).setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i1t);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        View viewInflate = View.inflate(this.c, R.layout.__res_0x7f0d1f82, viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1oz_res_0x7f0ab41c);
        if (pkgInfos != null && (developerName = pkgInfos.getDeveloperName()) != null && developerName.length() > 0) {
            textView3.setVisibility(0);
            Resources resources = textView3.getContext().getResources();
            Object[] objArr = new Object[1];
            String developerName2 = pkgInfos.getDeveloperName();
            if (developerName2 == null) {
                developerName2 = "";
            }
            objArr[0] = developerName2;
            textView3.setText(resources.getString(R.string.__res_0x7f112f51, objArr));
        } else {
            textView3.setVisibility(8);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1o5_res_0x7f0ab422);
        if (pkgInfos != null && (versionName = pkgInfos.getVersionName()) != null && versionName.length() > 0) {
            textView4.setVisibility(0);
            String versionName2 = pkgInfos.getVersionName();
            if (versionName2 != null) {
                str = versionName2;
            }
            textView4.setText(str);
        } else {
            textView4.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ());
        if (awemeRawAdLIZIZ10 != null && (splashInfo = awemeRawAdLIZIZ10.getSplashInfo()) != null && !splashInfo.isShown()) {
            if (C196Y.LIZIZ.LJIIZILJ()) {
                f = this.p;
            } else {
                f = this.o;
            }
            iDip2Px = (int) UIUtils.dip2Px(this.c, f);
        } else {
            iDip2Px = 0;
        }
        viewInflate.setPadding(0, 0, 0, iDip2Px);
        AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ());
        if (awemeRawAdLIZIZ11 != null && (adQpons = awemeRawAdLIZIZ11.getAdQpons()) != null) {
            adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._1sm_res_0x7f0ab4af);
        if (adQpons2 == null) {
            textView5.setVisibility(8);
            return;
        }
        textView5.setText(adQpons2.LIZIZ());
        textView5.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08259e, 0, 0, 0);
        textView5.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        BaseMaskLayoutDelegate.LIZIZ(textView5);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIIZZ(View view) {
        Integer numValueOf;
        long jLongValue;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long creativeId;
        long jLongValue2;
        String logExtra2;
        AwemeRawAd awemeRawAdLIZIZ5;
        PkgInfos pkgInfos2;
        AwemeRawAd awemeRawAdLIZIZ6;
        Long groupId2;
        AwemeRawAd awemeRawAdLIZIZ7;
        AwemeRawAd awemeRawAdLIZIZ8;
        Long creativeId2;
        String policyUrl = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
            if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.yz) {
                    if (C193I.LJIIJJI(this.g)) {
                        this.f.LIZIZ(28);
                        return;
                    } else {
                        this.f.LIZIZ(12);
                        return;
                    }
                }
                if (numValueOf.intValue() == R.id.zx) {
                    if (C193I.LJIIJJI(this.g)) {
                        this.f.LIZIZ(27);
                        return;
                    } else {
                        this.f.LIZIZ(11);
                        return;
                    }
                }
                if (numValueOf.intValue() == R.id._03_res_0x7f0a048e) {
                    if (C193I.LJIIJJI(this.g)) {
                        this.f.LIZIZ(30);
                        return;
                    } else {
                        this.f.LIZIZ(14);
                        return;
                    }
                }
                if (numValueOf.intValue() == R.id._0j_res_0x7f0a047a) {
                    if (C193I.LJIIJJI(this.g)) {
                        this.f.LIZIZ(29);
                        return;
                    } else {
                        this.f.LIZIZ(13);
                        return;
                    }
                }
                if (numValueOf.intValue() == R.id._2z_res_0x7f0a04da) {
                    if (C193I.LJIIJJI(this.g)) {
                        this.f.LIZIZ(31);
                        return;
                    } else {
                        this.f.LIZIZ(15);
                        return;
                    }
                }
            }
        } else {
            numValueOf = null;
        }
        String str = "draw_ad";
        long jLongValue3 = 0;
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == R.id._1o3_res_0x7f0ab420) {
            EventBusWrapper.post(new C545880LMh(false, this.c));
            if (!C193I.LJIIJJI(this.g)) {
                str = "background_ad";
            }
            C197G c197g = this.h;
            if (c197g != null) {
                c197g.LIZIZ.cancel();
                c197g.LIZ.onCancel();
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(this.d), "otherclick", null);
            c19818112ZcLJ.LIZLLL("download_compliance", "refer");
            c19818112ZcLJ.LIZJ("permission", "click_type");
            c19818112ZcLJ.LJIIIZ();
            IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
            Context context = this.c;
            C1554270qRK c1554270qRK = new C1554270qRK();
            c1554270qRK.LJ(this.d);
            c1554270qRK.LIZ.LJIIIIZZ.LIZ = true;
            Aweme aweme = this.d;
            if (aweme != null && (awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId2 = awemeRawAdLIZIZ8.getCreativeId()) != null) {
                jLongValue2 = creativeId2.longValue();
            } else {
                jLongValue2 = 0;
            }
            c1554270qRK.LJI(jLongValue2);
            Aweme aweme2 = this.d;
            if (aweme2 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                logExtra2 = awemeRawAdLIZIZ7.getLogExtra();
            } else {
                logExtra2 = null;
            }
            c1554270qRK.LJIILL(logExtra2);
            Aweme aweme3 = this.d;
            if (aweme3 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (groupId2 = awemeRawAdLIZIZ6.getGroupId()) != null) {
                jLongValue3 = groupId2.longValue();
            }
            c1554270qRK.LJIILIIL(jLongValue3);
            Aweme aweme4 = this.d;
            if (aweme4 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (pkgInfos2 = awemeRawAdLIZIZ5.getPkgInfos()) != null) {
                policyUrl = pkgInfos2.getPermissionUrl();
            }
            c1554270qRK.LJJIFFI(policyUrl);
            ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LJIIJJI(c1554270qRK.LIZ, context).execute();
            return;
        }
        if (numValueOf.intValue() == R.id._1o4_res_0x7f0ab421) {
            EventBusWrapper.post(new C545880LMh(false, this.c));
            if (!C193I.LJIIJJI(this.g)) {
                str = "background_ad";
            }
            C197G c197g2 = this.h;
            if (c197g2 != null) {
                c197g2.LIZIZ.cancel();
                c197g2.LIZ.onCancel();
            }
            C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(this.d), "otherclick", null);
            c19818112ZcLJ2.LIZLLL("download_compliance", "refer");
            c19818112ZcLJ2.LIZJ("privacy", "click_type");
            c19818112ZcLJ2.LJIIIZ();
            IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL2 = C21400218iD.LIZLLL();
            Context context2 = this.c;
            C1554270qRK c1554270qRK2 = new C1554270qRK();
            c1554270qRK2.LJ(this.d);
            c1554270qRK2.LIZ.LJIIIIZZ.LIZ = true;
            Aweme aweme5 = this.d;
            if (aweme5 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (creativeId = awemeRawAdLIZIZ4.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            c1554270qRK2.LJI(jLongValue);
            Aweme aweme6 = this.d;
            if (aweme6 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
                logExtra = awemeRawAdLIZIZ3.getLogExtra();
            } else {
                logExtra = null;
            }
            c1554270qRK2.LJIILL(logExtra);
            Aweme aweme7 = this.d;
            if (aweme7 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null && (groupId = awemeRawAdLIZIZ2.getGroupId()) != null) {
                jLongValue3 = groupId.longValue();
            }
            c1554270qRK2.LJIILIIL(jLongValue3);
            Aweme aweme8 = this.d;
            if (aweme8 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme8)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null) {
                policyUrl = pkgInfos.getPolicyUrl();
            }
            c1554270qRK2.LJJIFFI(policyUrl);
            ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL2).LJIIJJI(c1554270qRK2.LIZ, context2).execute();
            return;
        }
        if (numValueOf.intValue() != R.id._1sm_res_0x7f0ab4af) {
            return;
        }
        this.f.LIZIZ(60);
        C1032370crY.LIZ(AwemeRawAdExtensions.LIZIZ(this.b.LIZIZ()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197A(ViewGroup feedAdLayout, C215161192e adMaskParams) {
        super(feedAdLayout, adMaskParams);
        Intrinsics.checkNotNullParameter(feedAdLayout, "feedAdLayout");
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
        this.o = 47.0f;
        this.p = 58.0f;
    }
}
