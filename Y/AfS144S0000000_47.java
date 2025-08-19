package Y;

import X.C0XNE;
import X.C1CPL;
import X.C1CQS;
import X.C1CR2;
import X.C1CR9;
import X.C1CRA;
import X.C1CRD;
import X.C2234261CQb;
import X.C2234331CQi;
import X.C2234341CQj;
import X.C2234361CQl;
import X.C2234371CQm;
import X.C2234381CQn;
import X.C2234481CQx;
import X.C2234501CQz;
import X.C2254381D5l;
import X.C818160VwR;
import X.InterfaceC818170VwS;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout;
import com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.highperformanceview.fps.FpsControlFrameLayout;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.widget.MainRefreshLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.lottie.LottieAnimationView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.AudioControlView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.commercialize.ad.VisibilityLockableDraweeView;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer;
import com.ss.android.ugc.aweme.commercialize.views.TopViewContainerFrameLayout;
import com.ss.android.ugc.aweme.detail.views.CoinRoundContainerView;
import com.ss.android.ugc.aweme.discover.widget.SugCompletionView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarIMDotIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarAddFriendsIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarFriendsIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarNewFriendsIcon;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.feed.ui.VideoDownloadStatusBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.StaticSizeChangeMarqueeViewDux;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.multitab.MultiTabEmptyTipView;
import com.ss.android.ugc.aweme.live.ui.LiveSimpleToast;
import com.ss.android.ugc.aweme.main.guide.LuckyBagGuideView;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.newfollow.ui.FollowFeedTagGroup;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.ui.NewVideoPlayerProgressbar;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C;
import com.ss.android.ugc.aweme.shortvideo.widget.VisibilityNotifyDmtTextView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.prop.view.CollapsingTextView;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout;
import com.ss.android.ugc.aweme.toolbar.ClipChildrenTextView;
import com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView;
import com.ss.android.ugc.aweme.translation.ui.TranslationStatusView;
import com.ss.android.ugc.aweme.ug.guide.GuideView;
import com.ss.android.ugc.aweme.ui.SizeChangeDuxTextViewV2;
import com.ss.android.ugc.aweme.ui.SizeChangeTextView;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import om.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchLayout;

/* loaded from: classes43.dex */
public class AfS144S0000000_47 implements InterfaceC818170VwS {
    public final int $t;

    public static final View inflate$0(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout", viewGroup);
        if (dmtLoadingLayout == null) {
            dmtLoadingLayout = new DmtLoadingLayout(context);
        }
        dmtLoadingLayout.setId(R.id.pw6);
        dmtLoadingLayout.setVisibility(8);
        C1CPL.LIZ(dmtLoadingLayout);
        return dmtLoadingLayout;
    }

    public static final View inflate$1(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.d0r);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$10(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rq8);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f085f53);
        linearLayout.setVisibility(8);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.m_s);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082cde);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.__res_0x7f060095));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) resources.getDimension(R.dimen.__res_0x7f070add), (int) resources.getDimension(R.dimen.__res_0x7f070add));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._2p5_res_0x7f0aba95);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setLines(1);
        duxTextView.setLineHeight((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        duxTextView.setSingleLine(true);
        duxTextView.setTextSize(2, 13.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.m_t);
        c818160VwR.setInflater(new AfS144S0000000_47(464));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (c818160VwR.getParent() == null) {
            linearLayout.addView(c818160VwR, layoutParams4);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$100(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.commercialize.views.TopViewContainerFrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new TopViewContainerFrameLayout(context);
        }
        viewLIZ.setId(R.id._02a_res_0x7f0aafee);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$101(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.tei);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0812e4);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$102(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.bfn);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$103(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        RemoteImageView circleImageView = (RemoteImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.CircleImageView", viewGroup);
        if (circleImageView == null) {
            circleImageView = new CircleImageView(context);
        }
        circleImageView.setId(R.id.xz__res_0x7f0a9c9c);
        circleImageView.setFocusable(false);
        circleImageView.setFocusableInTouchMode(false);
        circleImageView.setAlpha(0.5f);
        circleImageView.setVisibility(8);
        C1CRA c1cra = new C1CRA();
        c1cra.LIZJ("app:placeholderImage", new C2234361CQl("2131100633", "color"), circleImageView, layoutParams);
        c1cra.LIZIZ(circleImageView, layoutParams);
        C1CPL.LIZ(circleImageView);
        return circleImageView;
    }

    public static final View inflate$104(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        SizeChangeDuxTextViewV2 sizeChangeDuxTextViewV2 = (SizeChangeDuxTextViewV2) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ui.SizeChangeDuxTextViewV2", viewGroup);
        if (sizeChangeDuxTextViewV2 == null) {
            sizeChangeDuxTextViewV2 = new SizeChangeDuxTextViewV2(context);
        }
        sizeChangeDuxTextViewV2.setTextSize(2, 15.0f);
        sizeChangeDuxTextViewV2.setId(R.id.rtp);
        sizeChangeDuxTextViewV2.setIncludeFontPadding(false);
        sizeChangeDuxTextViewV2.setShadowLayer(sizeChangeDuxTextViewV2.getShadowRadius(), sizeChangeDuxTextViewV2.getShadowDx(), sizeChangeDuxTextViewV2.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060265));
        sizeChangeDuxTextViewV2.setShadowLayer(sizeChangeDuxTextViewV2.getShadowRadius(), 0.0f, sizeChangeDuxTextViewV2.getShadowDy(), sizeChangeDuxTextViewV2.getShadowColor());
        sizeChangeDuxTextViewV2.setShadowLayer(sizeChangeDuxTextViewV2.getShadowRadius(), sizeChangeDuxTextViewV2.getShadowDx(), 2.0f, sizeChangeDuxTextViewV2.getShadowColor());
        sizeChangeDuxTextViewV2.setShadowLayer(2.0f, sizeChangeDuxTextViewV2.getShadowDx(), sizeChangeDuxTextViewV2.getShadowDy(), sizeChangeDuxTextViewV2.getShadowColor());
        sizeChangeDuxTextViewV2.setText(R.string.__res_0x7f1165c1);
        sizeChangeDuxTextViewV2.setMaxWidth((int) TypedValue.applyDimension(1, 149.0f, resources.getDisplayMetrics()));
        sizeChangeDuxTextViewV2.setEllipsize(TextUtils.TruncateAt.END);
        sizeChangeDuxTextViewV2.setMaxLines(1);
        sizeChangeDuxTextViewV2.setTextColor(resources.getColorStateList(R.color.__res_0x7f060008));
        sizeChangeDuxTextViewV2.setTypeface(Typeface.defaultFromStyle(1));
        sizeChangeDuxTextViewV2.setVisibility(8);
        sizeChangeDuxTextViewV2.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(sizeChangeDuxTextViewV2);
        return sizeChangeDuxTextViewV2;
    }

    public static final View inflate$105(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._3bu_res_0x7f0abea2);
        dmtTextView.setGravity(17);
        dmtTextView.setText(R.string.__res_0x7f118701);
        dmtTextView.setVisibility(8);
        dmtTextView.setFontType("bold");
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        dmtTextView.setTextSize(2, 24.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$106(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.b9k);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$107(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.y0h);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGPrimary));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$108(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.trz);
        smartImageView.setImportantForAccessibility(2);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("fitXY"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:placeholderImage", new C2234361CQl("2131105175", "color"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$109(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.z9);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$11(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rr7);
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.rrn);
        c818160VwR.setInflater(new AfS144S0000000_47(30));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        c818160VwR.LIZ(R.id.rrk);
        c818160VwR.LIZ(R.id.rrp);
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id.rri);
        c818160VwR2.setInflater(new AfS144S0000000_47(48));
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        c818160VwR2.LIZ(R.id.rrh);
        c818160VwR2.LIZ(R.id.rrj);
        if (c818160VwR2.getParent() == null) {
            frameLayout.addView(c818160VwR2, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$110(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.hm__res_0x7f0a3558);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f0873b4);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setTextSize(1, 15.0f);
        dmtTextView.setGravity(17);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$111(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.rq__res_0x7f0a7553);
        duxImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f115fce));
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$112(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.tbn);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084a23);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$113(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View duxBadgeView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (duxBadgeView == null) {
            duxBadgeView = new DuxBadgeView(context);
        }
        duxBadgeView.setId(R.id.uxl);
        duxBadgeView.setVisibility(8);
        duxBadgeView.setBackgroundResource(R.drawable.__res_0x7f084f39);
        C1CPL.LIZ(duxBadgeView);
        return duxBadgeView;
    }

    public static final View inflate$114(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.mate.add.MateButton", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MateButton(context);
        }
        viewLIZ.setId(R.id._5j_res_0x7f0a0542);
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$115(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.cno);
        linearLayout2.setVisibility(8);
        linearLayout2.setBackgroundResource(R.drawable.__res_0x7f08523b);
        linearLayout2.setOrientation(1);
        DuxCircleImageView duxCircleImageView = (DuxCircleImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.widget.DuxCircleImageView", linearLayout2);
        if (duxCircleImageView == null) {
            duxCircleImageView = new DuxCircleImageView(context);
        }
        duxCircleImageView.setImageResource(R.drawable.__res_0x7f085265);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(duxCircleImageView);
        if (duxCircleImageView.getParent() == null) {
            linearLayout2.addView(duxCircleImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout2);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setText(R.string.__res_0x7f117569);
        duxTextView.setTextSize(1, 10.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout2.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$116(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v4__res_0x7f0a90bb);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$117(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.zh7);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        TextView dmtTextView = (TextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.zh9);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0617cc));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams2);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.zh8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$119(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id._4jr_res_0x7f0ac632);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$12(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rrn);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084945);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrk);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rrp);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.BGPrimary));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$120(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView simpleDraweeView = (ImageView) C2254381D5l.LIZ(context, "com.facebook.drawee.view.SimpleDraweeView", viewGroup);
        if (simpleDraweeView == null) {
            simpleDraweeView = new SimpleDraweeView(context);
        }
        simpleDraweeView.setId(R.id.nut);
        simpleDraweeView.setVisibility(8);
        C1CPL.LIZ(simpleDraweeView);
        return simpleDraweeView;
    }

    public static final View inflate$121(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d09b3, viewGroup, false, 0);
        viewLIZIZ.setId(R.id.ijz);
        viewLIZIZ.setVisibility(8);
        return viewLIZIZ;
    }

    public static final View inflate$122(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.mlp);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$123(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ConstraintLayout constraintLayout = (ConstraintLayout) C2254381D5l.LIZ(context, "androidx.constraintlayout.widget.ConstraintLayout", viewGroup);
        if (constraintLayout == null) {
            constraintLayout = new ConstraintLayout(context);
        }
        constraintLayout.setId(R.id.r4j);
        constraintLayout.setClipChildren(false);
        constraintLayout.setFocusable(false);
        constraintLayout.setFocusableInTouchMode(false);
        constraintLayout.setVisibility(8);
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", constraintLayout);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.r4i);
        duxImageView.setImageResource(R.drawable.__res_0x7f0812a7);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 44.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 44.0f, resources.getDisplayMetrics()));
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.startToStart = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.endToEnd = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.bottomToBottom = 0;
        }
        C1CPL.LIZ(duxImageView);
        if (duxImageView.getParent() == null) {
            constraintLayout.addView(duxImageView, layoutParams2);
        }
        ImageView duxImageView2 = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", constraintLayout);
        if (duxImageView2 == null) {
            duxImageView2 = new DuxImageView(context);
        }
        duxImageView2.setId(R.id.r4k);
        duxImageView2.setImageResource(R.drawable.__res_0x7f08142b);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.startToStart = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.endToEnd = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.bottomToTop = R.id.r4l;
        }
        C1CPL.LIZ(duxImageView2);
        if (duxImageView2.getParent() == null) {
            constraintLayout.addView(duxImageView2, layoutParams3);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", constraintLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.r4l);
        duxTextView.setMaxWidth((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        duxTextView.setMaxLines(1);
        duxTextView.setGravity(17);
        duxTextView.setText("拍同款");
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setShadowLayer(duxTextView.getShadowRadius(), duxTextView.getShadowDx(), duxTextView.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        duxTextView.setShadowLayer(duxTextView.getShadowRadius(), duxTextView.getShadowDx(), 1.0f, duxTextView.getShadowColor());
        duxTextView.setShadowLayer(4.0f, duxTextView.getShadowDx(), duxTextView.getShadowDy(), duxTextView.getShadowColor());
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.startToStart = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.endToEnd = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.bottomToBottom = 0;
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            constraintLayout.addView(duxTextView, layoutParams4);
        }
        C1CPL.LIZ(constraintLayout);
        return constraintLayout;
    }

    public static final View inflate$124(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView staticSizeChangeMarqueeViewDux = (SizeChangeDuxTextViewV2) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.widget.StaticSizeChangeMarqueeViewDux", viewGroup);
        if (staticSizeChangeMarqueeViewDux == null) {
            staticSizeChangeMarqueeViewDux = new StaticSizeChangeMarqueeViewDux(context);
        }
        staticSizeChangeMarqueeViewDux.setId(R.id.ru3);
        staticSizeChangeMarqueeViewDux.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        staticSizeChangeMarqueeViewDux.setTextSize(2, 14.0f);
        staticSizeChangeMarqueeViewDux.setShadowLayer(staticSizeChangeMarqueeViewDux.getShadowRadius(), staticSizeChangeMarqueeViewDux.getShadowDx(), staticSizeChangeMarqueeViewDux.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060261));
        staticSizeChangeMarqueeViewDux.setMaxWidth((int) TypedValue.applyDimension(1, 360.0f, resources.getDisplayMetrics()));
        staticSizeChangeMarqueeViewDux.setEllipsize(TextUtils.TruncateAt.END);
        staticSizeChangeMarqueeViewDux.setMaxLines(1);
        staticSizeChangeMarqueeViewDux.setVisibility(8);
        staticSizeChangeMarqueeViewDux.setIncludeFontPadding(false);
        C1CPL.LIZ(staticSizeChangeMarqueeViewDux);
        return staticSizeChangeMarqueeViewDux;
    }

    public static final View inflate$126(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtStatusView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DmtStatusView(context);
        }
        viewLIZ.setId(R.id.uje);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$127(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView styleTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.tools.view.style.StyleTextView", viewGroup);
        if (styleTextView == null) {
            styleTextView = new StyleTextView(context);
        }
        styleTextView.setTextSize(1, 10.0f);
        styleTextView.setId(R.id.up2);
        styleTextView.setBackgroundResource(R.drawable.__res_0x7f084df0);
        styleTextView.setEllipsize(TextUtils.TruncateAt.END);
        styleTextView.setGravity(17);
        styleTextView.setMaxLines(1);
        styleTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), styleTextView.getPaddingTop(), styleTextView.getPaddingRight(), styleTextView.getPaddingBottom());
        styleTextView.setPadding(styleTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), styleTextView.getPaddingRight(), styleTextView.getPaddingBottom());
        styleTextView.setPadding(styleTextView.getPaddingLeft(), styleTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), styleTextView.getPaddingBottom());
        styleTextView.setPadding(styleTextView.getPaddingLeft(), styleTextView.getPaddingTop(), styleTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        styleTextView.setText(" ");
        styleTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        styleTextView.setVisibility(8);
        styleTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(styleTextView);
        return styleTextView;
    }

    public static final View inflate$128(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.y_u_res_0x7f0aa511);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$129(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k4b);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$13(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        RemoteImageView remoteImageView = (RemoteImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.t0m);
        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        remoteImageView.setImageResource(R.drawable.__res_0x7f08422c);
        remoteImageView.setVisibility(8);
        C1CRA c1cra = new C1CRA();
        c1cra.LIZJ("app:roundedCornerRadius", new C2234341CQj("2", "dp"), remoteImageView, layoutParams);
        c1cra.LIZIZ(remoteImageView, layoutParams);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$130(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.r_o);
        dmtTextView.setTextSize(2, 17.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$131(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.odg);
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.iv_empty);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 70.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 70.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$132(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rsf);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.vc__res_0x7f0a8c50);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060187));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 9.5f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams2);
        }
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rse);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f06142c));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setFontType("medium");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.weight = 1;
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rsd);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084973);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.__res_0x7f06142c));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.setMarginStart((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) TypedValue.applyDimension(1, 0.8f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams4);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$133(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.lkw);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$134(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.p0o);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084dc7);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$135(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.TextSwitcher", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new TextSwitcher(context);
        }
        viewLIZ.setId(R.id.uws);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$136(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rot);
        frameLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", frameLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setId(R.id._2p0_res_0x7f0aba90);
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(R.string.__res_0x7f115ebc);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        appCompatTextView.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingBottom());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics());
        }
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            frameLayout.addView(appCompatTextView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$137(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.stn);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0600f2));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$138(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AnchorPauseTipsView anchorPauseTipsView = (AnchorPauseTipsView) C2254381D5l.LIZ(context, "com.bytedance.android.livesdk.common.AnchorPauseTipsView", viewGroup);
        if (anchorPauseTipsView == null) {
            anchorPauseTipsView = new AnchorPauseTipsView(context);
        }
        anchorPauseTipsView.setId(R.id.am2);
        anchorPauseTipsView.setVisibility(8);
        C1CPL.LIZ(anchorPauseTipsView);
        return anchorPauseTipsView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$139(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.o71);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView", linearLayout2);
        if (viewLIZ == null) {
            viewLIZ = new LoadingAnimView(context);
        }
        viewLIZ.setId(R.id.o72);
        viewLIZ.setVisibility(4);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 90.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 90.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout2.addView(viewLIZ, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout2);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.o7z);
        appCompatTextView.setText(R.string.__res_0x7f11a2e6);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f061e31));
        appCompatTextView.setTextSize(1, 15.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout2.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$14(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DuxBadgeView(context);
        }
        viewLIZ.setId(R.id.vll);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$140(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.igj);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0812db);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$141(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.mlt);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$142(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout duxPopoverLayout = (LinearLayout) C2254381D5l.LIZ(context, "com.bytedance.dux.popover.DuxPopoverLayout", viewGroup);
        if (duxPopoverLayout == null) {
            duxPopoverLayout = new DuxPopoverLayout(context);
        }
        duxPopoverLayout.setId(R.id.rqx);
        duxPopoverLayout.setVisibility(8);
        duxPopoverLayout.setGravity(17);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", duxPopoverLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.rqy);
        appCompatTextView.setText(R.string.__res_0x7f115fc4);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.white));
        appCompatTextView.setTextSize(2, 13.0f);
        ViewGroup.LayoutParams layoutParamsLIZIZ = C1CPL.LIZIZ(duxPopoverLayout, -2, -2);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            duxPopoverLayout.addView(appCompatTextView, layoutParamsLIZIZ);
        }
        C1CPL.LIZ(duxPopoverLayout);
        return duxPopoverLayout;
    }

    public static final View inflate$143(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.zl_);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$144(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup coinRoundContainerView = (ViewGroup) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.detail.views.CoinRoundContainerView", viewGroup);
        if (coinRoundContainerView == null) {
            coinRoundContainerView = new CoinRoundContainerView(context);
        }
        coinRoundContainerView.setId(R.id.x_m_res_0x7f0a9eb6);
        coinRoundContainerView.setVisibility(8);
        ViewGroup relativeLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", coinRoundContainerView);
        if (relativeLayout == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF7F0"));
        ViewGroup.LayoutParams layoutParamsLIZIZ = C1CPL.LIZIZ(coinRoundContainerView, -2, -2);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.j5l);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()));
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(15, -1);
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            relativeLayout.addView(viewLIZ, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", relativeLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.j6f);
        dmtTextView.setGravity(17);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B22F12"));
        dmtTextView.setTextSize(1, 12.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(15, -1);
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(17, R.id.j5l);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(1, R.id.j5l);
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            relativeLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(relativeLayout);
        if (relativeLayout.getParent() == null) {
            coinRoundContainerView.addView(relativeLayout, layoutParamsLIZIZ);
        }
        C1CPL.LIZ(coinRoundContainerView);
        return coinRoundContainerView;
    }

    public static final View inflate$146(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._1o__res_0x7f0ab429);
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff0000"));
        duxTextView.setVisibility(8);
        duxTextView.setText("架构");
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$147(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.uo_);
        viewLIZ.setAlpha(0.34f);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$148(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._1s_res_0x7f0a04ab);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$149(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.qsq);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$15(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.uv0);
        frameLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f11703e));
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.uv1);
        appCompatImageView.setContentDescription("");
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085094);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$150(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k3_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$151(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.xkx);
        dmtTextView.setGravity(17);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$152(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.k___res_0x7f0a4c63);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084dcc);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$153(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.lkw);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$154(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.tbn);
        duxImageView.setImageResource(R.drawable.__res_0x7f085263);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$156(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.zii);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setTextSize(1, 11.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$157(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.f_h_res_0x7f0a2cec);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060db7));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$158(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l2__res_0x7f0a5167);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$159(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.o_v_res_0x7f0a6591);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$16(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        int i;
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        ViewGroup relativeLayout = viewGroup2;
        if (viewGroup2 == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.nx9);
        relativeLayout.setVisibility(8);
        relativeLayout.setPadding((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingBottom());
        relativeLayout.setImportantForAccessibility(1);
        relativeLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f114fab));
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.mld);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0828c1);
        appCompatImageView.setImportantForAccessibility(2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(15, -1);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(1, R.id.t_t_res_0x7f0a852c);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(17, R.id.t_t_res_0x7f0a852c);
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            relativeLayout.addView(appCompatImageView, layoutParams2);
        }
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id._1h1_res_0x7f0ab301);
        c818160VwR.setInflater(new AfS144S0000000_47(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(15, -1);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(1, R.id.t_t_res_0x7f0a852c);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(17, R.id.t_t_res_0x7f0a852c);
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics());
        }
        if (c818160VwR.getParent() == null) {
            relativeLayout.addView(c818160VwR, layoutParams3);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", relativeLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id._1pw_res_0x7f0ab441);
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(R.string.__res_0x7f114fab);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.white));
        appCompatTextView.setTextSize(2, 13.0f);
        appCompatTextView.setImportantForAccessibility(2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.addRule(15, -1);
        }
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((LinearLayout.LayoutParams) layoutParams4).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((FrameLayout.LayoutParams) layoutParams4).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((DrawerLayout.LayoutParams) layoutParams4).gravity = 17;
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams4)) {
            i = R.id.mld;
            layoutParams4.addRule(1, R.id.mld);
        } else {
            i = R.id.mld;
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.addRule(17, i);
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            relativeLayout.addView(appCompatTextView, layoutParams4);
        }
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    public static final View inflate$160(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.d1p);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f080196);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f087581);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 200.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 120.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setTextSize(2, 14.0f);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060651));
        appCompatTextView.setText(R.string.__res_0x7f11bb0b);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$161(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        RemoteImageView remoteImageView = (RemoteImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.lvo);
        remoteImageView.setVisibility(8);
        C1CRA c1cra = new C1CRA();
        c1cra.LIZJ("app:actualImageScaleType", new C2234371CQm("centerCrop"), remoteImageView, layoutParams);
        c1cra.LIZIZ(remoteImageView, layoutParams);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$162(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.zn);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$163(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ko3);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$164(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.dwm);
        smartImageView.setVisibility(8);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$165(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rqw);
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.lottie.LottieAnimationView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new LottieAnimationView(context);
        }
        viewLIZ.setId(R.id.gqn);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 62.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 62.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$166(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ConstraintLayout) C2254381D5l.LIZ(context, "androidx.constraintlayout.widget.ConstraintLayout", viewGroup);
        ViewGroup constraintLayout = viewGroup2;
        if (viewGroup2 == null) {
            constraintLayout = new ConstraintLayout(context);
        }
        constraintLayout.setId(R.id.p0l);
        constraintLayout.setPadding((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), constraintLayout.getPaddingBottom());
        constraintLayout.setBackgroundResource(R.drawable.__res_0x7f0812ef);
        constraintLayout.setVisibility(8);
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", constraintLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.p0p);
        duxTextView.setGravity(17);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060096));
        duxTextView.setText(R.string.__res_0x7f111aee);
        duxTextView.setTextSize(2, 13.0f);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.leftToLeft = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.topToTop = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.rightToLeft = R.id.p0n;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.bottomToBottom = 0;
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            constraintLayout.addView(duxTextView, layoutParams2);
        }
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", constraintLayout);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.p0n);
        duxImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        duxImageView.setImageResource(R.drawable.__res_0x7f08302a);
        ImageViewCompat.setImageTintList(duxImageView, resources.getColorStateList(R.color.white));
        duxImageView.setAlpha(0.75f);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.leftToRight = R.id.p0p;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.topToTop = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.rightToRight = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.bottomToBottom = 0;
        }
        C1CPL.LIZ(duxImageView);
        if (duxImageView.getParent() == null) {
            constraintLayout.addView(duxImageView, layoutParams3);
        }
        C1CPL.LIZ(constraintLayout);
        return constraintLayout;
    }

    public static final View inflate$168(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0o__res_0x7f0aadca);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$169(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView imageButton = (ImageView) C2254381D5l.LIZ(context, "android.widget.ImageButton", viewGroup);
        if (imageButton == null) {
            imageButton = new ImageButton(context);
        }
        imageButton.setContentDescription(context.getResources().getString(R.string.__res_0x7f113370));
        imageButton.setId(R.id.btn_clear);
        imageButton.setBackgroundResource(R.drawable.__res_0x7f085c30);
        imageButton.setVisibility(8);
        C1CPL.LIZ(imageButton);
        return imageButton;
    }

    public static final View inflate$17(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setTextSize(2, 12.0f);
        duxTextView.setId(R.id.afi);
        duxTextView.setGravity(16);
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setText(R.string.__res_0x7f1104e2);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        duxTextView.setVisibility(8);
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$171(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.afm);
        viewLIZ.setElevation(TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$172(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id._0g__res_0x7f0aac8d);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$173(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.ono);
        duxTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(16);
        duxTextView.setMaxLines(1);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTextSize(2, 12.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$174(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id.vxi);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084dc0);
        dmtTextView.setGravity(17);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$175(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.keo);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f11382a));
        dmtTextView.setGravity(17);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11382a);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$176(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setId(R.id.xkx);
        duxTextView.setGravity(17);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        duxTextView.setVisibility(8);
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup$LayoutParams, android.widget.FrameLayout$LayoutParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, android.widget.LinearLayout$LayoutParams, java.lang.Object] */
    public static final View inflate$177(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ?? frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ghu);
        frameLayout.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", frameLayout);
        ?? linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.ghv);
        linearLayout2.setGravity(16);
        ?? layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout2);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.mwe);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0832fe);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), -1);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout2.addView(appCompatImageView, layoutParams3);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._17a_res_0x7f0ab6fd);
        dmtTextView.setTextSize(1, 15.0f);
        dmtTextView.setGravity(17);
        dmtTextView.setText(R.string.__res_0x7f112666);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060365));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        ?? layoutParams4 = new LinearLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((LinearLayout.LayoutParams) layoutParams4).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((FrameLayout.LayoutParams) layoutParams4).gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((DrawerLayout.LayoutParams) layoutParams4).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout2.addView(dmtTextView, layoutParams4);
        }
        C1CPL.LIZ(linearLayout2);
        if (linearLayout2.getParent() == null) {
            frameLayout.addView(linearLayout2, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$178(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.zh7);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        TextView dmtTextView = (TextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.zh9);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0617cc));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams2);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.zh8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$18(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.xkx);
        dmtTextView.setGravity(17);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$180(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l3h);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$183(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.kv__res_0x7f0a49ea);
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$184(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.zfj);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$186(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.dvq);
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081309);
        frameLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", frameLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.kfm);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextSize(1, 13.0f);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0606ba));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 38.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            frameLayout.addView(appCompatTextView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$187(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 10.0f);
        dmtTextView.setId(R.id._06j_res_0x7f0ab097);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.white));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$189(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0o__res_0x7f0aadcc);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$19(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.vbn);
        hSImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$190(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView clipChildrenTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.toolbar.ClipChildrenTextView", viewGroup);
        if (clipChildrenTextView == null) {
            clipChildrenTextView = new ClipChildrenTextView(context);
        }
        clipChildrenTextView.setId(R.id._1s0_res_0x7f0ab4bd);
        clipChildrenTextView.setGravity(16);
        clipChildrenTextView.setTextSize(1, 10.0f);
        clipChildrenTextView.setPadding(clipChildrenTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics()), clipChildrenTextView.getPaddingRight(), clipChildrenTextView.getPaddingBottom());
        clipChildrenTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), clipChildrenTextView.getPaddingTop(), clipChildrenTextView.getPaddingRight(), clipChildrenTextView.getPaddingBottom());
        clipChildrenTextView.setPadding(clipChildrenTextView.getPaddingLeft(), clipChildrenTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), clipChildrenTextView.getPaddingBottom());
        clipChildrenTextView.setBackgroundResource(R.drawable.__res_0x7f080a67);
        clipChildrenTextView.setTypeface(Typeface.defaultFromStyle(1));
        clipChildrenTextView.setTypeface(Typeface.create("PingFang SC", 0));
        clipChildrenTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        clipChildrenTextView.setVisibility(8);
        C1CPL.LIZ(clipChildrenTextView);
        return clipChildrenTextView;
    }

    public static final View inflate$191(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView simpleDraweeView = (ImageView) C2254381D5l.LIZ(context, "com.facebook.drawee.view.SimpleDraweeView", viewGroup);
        if (simpleDraweeView == null) {
            simpleDraweeView = new SimpleDraweeView(context);
        }
        simpleDraweeView.setId(R.id._27_res_0x7f0a04e2);
        simpleDraweeView.setVisibility(8);
        C1CPL.LIZ(simpleDraweeView);
        return simpleDraweeView;
    }

    public static final View inflate$192(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.j9x);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$193(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrv);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084953);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$194(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.kst);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$195(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id.h_v);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084dbe);
        dmtTextView.setGravity(17);
        dmtTextView.setFocusable(false);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setText(R.string.__res_0x7f11394e);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$196(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvx);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f113291);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$197(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.kst);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$198(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.tbn);
        duxImageView.setImageResource(R.drawable.__res_0x7f085263);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$199(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v4__res_0x7f0a90bb);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$2(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l4v);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$20(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.dup);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$200(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.zh4);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("focusCrop"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$201(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v6_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$202(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.te__res_0x7f0a7fee);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$203(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rvx);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f0875e0);
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 27.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        frameLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", frameLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.rvu);
        appCompatTextView.setGravity(17);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        appCompatTextView.setText(R.string.__res_0x7f11bc0b);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        appCompatTextView.setTextSize(1, 13.0f);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 44.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            frameLayout.addView(appCompatTextView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$204(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.vub);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0603d9));
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$205(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.z3);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$206(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.foa);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$207(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._3z0_res_0x7f0ac275);
        viewLIZ.setImportantForAccessibility(2);
        viewLIZ.setClickable(true);
        viewLIZ.setFocusable(true);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$208(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rsu);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        linearLayout.setImportantForAccessibility(1);
        linearLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f112143));
        ImageView smartImageView = (SimpleDraweeView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", linearLayout);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.rsv);
        smartImageView.setFocusable(false);
        smartImageView.setFocusableInTouchMode(false);
        smartImageView.setImageResource(R.drawable.__res_0x7f08150b);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(smartImageView);
        if (smartImageView.getParent() == null) {
            linearLayout.addView(smartImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rsw);
        duxTextView.setGravity(17);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        duxTextView.setLineHeight((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        duxTextView.setTextSize(1, 11.0f);
        duxTextView.setTypeface(Typeface.create("PingFangSC", 0));
        duxTextView.setText(R.string.__res_0x7f112143);
        duxTextView.setFocusable(false);
        duxTextView.setFocusableInTouchMode(false);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$209(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.ef9);
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        smartImageView.setVisibility(8);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$21(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.y_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$210(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.h___res_0x7f0a3920);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$211(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.kik);
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.kim);
        c818160VwR.setInflater(new AfS144S0000000_47(233));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        c818160VwR.LIZ(R.id.uje);
        c818160VwR.LIZ(R.id.kig);
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id._47_res_0x7f0a0532);
        c818160VwR2.setInflater(new AfS144S0000000_47(250));
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        if (c818160VwR2.getParent() == null) {
            frameLayout.addView(c818160VwR2, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$212(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView lottieAnimationView = (ImageView) C2254381D5l.LIZ(context, "com.airbnb.lottie.LottieAnimationView", viewGroup);
        if (lottieAnimationView == null) {
            lottieAnimationView = new com.airbnb.lottie.LottieAnimationView(context);
        }
        lottieAnimationView.setId(R.id.m59);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        lottieAnimationView.setVisibility(8);
        C1CPL.LIZ(lottieAnimationView);
        return lottieAnimationView;
    }

    public static final View inflate$213(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._25_res_0x7f0a04e0);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060599));
        viewLIZ.setAlpha(0.0f);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$214(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0zk_res_0x7f0aaf80);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$215(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0vq_res_0x7f0aaee1);
        viewLIZ.setFitsSystemWindows(true);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$216(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rr__res_0x7f0a757b);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$217(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.b8_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$218(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.kst);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$219(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvw);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11b5cf);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$22(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ius);
        frameLayout.setVisibility(8);
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d07d5, frameLayout, false, 0);
        if (viewLIZIZ.getParent() == null) {
            frameLayout.addView(viewLIZIZ);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$220(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.b9k);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$221(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._5b2_res_0x7f0acb4c);
        duxTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        duxTextView.setText(R.string.__res_0x7f117579);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        duxTextView.setTextSize(2, 12.0f);
        duxTextView.setVisibility(8);
        duxTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f08526d), (Drawable) null, (Drawable) null, (Drawable) null);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$222(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rot);
        frameLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", frameLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id._2p0_res_0x7f0aba90);
        appCompatTextView.setTextSize(1, 15.0f);
        appCompatTextView.setGravity(17);
        appCompatTextView.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingBottom());
        appCompatTextView.setText(R.string.__res_0x7f115ebc);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f061c13));
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics());
        }
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            frameLayout.addView(appCompatTextView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$224(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.o32);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$225(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.o1x);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99000000"));
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$226(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartCircleImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartCircleImageView", viewGroup);
        if (smartCircleImageView == null) {
            smartCircleImageView = new SmartCircleImageView(context);
        }
        smartCircleImageView.setId(R.id.rvp);
        smartCircleImageView.setVisibility(8);
        smartCircleImageView.setBackgroundResource(R.drawable.__res_0x7f0875e0);
        C1CPL.LIZ(smartCircleImageView);
        return smartCircleImageView;
    }

    public static final View inflate$227(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ConstraintLayout constraintLayout = (ConstraintLayout) C2254381D5l.LIZ(context, "androidx.constraintlayout.widget.ConstraintLayout", viewGroup);
        if (constraintLayout == null) {
            constraintLayout = new ConstraintLayout(context);
        }
        constraintLayout.setId(R.id.id9);
        constraintLayout.setPadding((int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics()), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), constraintLayout.getPaddingBottom());
        constraintLayout.setVisibility(8);
        constraintLayout.setBackgroundResource(R.drawable.__res_0x7f08129b);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", constraintLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.id8);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08129e);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.leftToLeft = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.topToTop = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.bottomToBottom = 0;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            constraintLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", constraintLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.id__res_0x7f0a3a32);
        appCompatTextView.setText(R.string.__res_0x7f1119ae);
        appCompatTextView.setTextSize(1, 13.0f);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()));
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.leftToRight = R.id.id8;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.topToTop = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.bottomToBottom = 0;
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            constraintLayout.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(constraintLayout);
        return constraintLayout;
    }

    public static final View inflate$228(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ifd);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$229(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView animationImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.AnimationImageView", viewGroup);
        if (animationImageView == null) {
            animationImageView = new AnimationImageView(context);
        }
        animationImageView.setId(R.id._2c_res_0x7f0a04c3);
        animationImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        animationImageView.setVisibility(8);
        C1CPL.LIZ(animationImageView);
        return animationImageView;
    }

    public static final View inflate$230(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartCircleImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartCircleImageView", viewGroup);
        if (smartCircleImageView == null) {
            smartCircleImageView = new SmartCircleImageView(context);
        }
        smartCircleImageView.setId(R.id.sqk);
        smartCircleImageView.setFocusable(false);
        smartCircleImageView.setFocusableInTouchMode(false);
        smartCircleImageView.setVisibility(8);
        C1CPL.LIZ(smartCircleImageView);
        return smartCircleImageView;
    }

    public static final View inflate$232(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0o__res_0x7f0aadcb);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$233(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.kim);
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061bd2));
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new RecyclerView(context);
        }
        viewLIZ.setId(R.id.kig);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061bd2));
        viewLIZ.setScrollBarSize((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        viewLIZ.setVerticalScrollBarEnabled(true);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        View viewLIZ2 = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtStatusView", frameLayout);
        if (viewLIZ2 == null) {
            viewLIZ2 = new DmtStatusView(context);
        }
        viewLIZ2.setId(R.id.uje);
        viewLIZ2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061bd2));
        viewLIZ2.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        C1CPL.LIZ(viewLIZ2);
        if (viewLIZ2.getParent() == null) {
            frameLayout.addView(viewLIZ2, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$234(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.red_dot);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0805b7);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$235(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0zn_res_0x7f0aaf83);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$236(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.qs__res_0x7f0a6f5d);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$237(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        VisibilityLockableDraweeView visibilityLockableDraweeView = (VisibilityLockableDraweeView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.commercialize.ad.VisibilityLockableDraweeView", viewGroup);
        if (visibilityLockableDraweeView == null) {
            visibilityLockableDraweeView = new VisibilityLockableDraweeView(context);
        }
        visibilityLockableDraweeView.setId(R.id._26_res_0x7f0a04e1);
        visibilityLockableDraweeView.setVisibility(8);
        C1CR9 c1cr9 = new C1CR9();
        c1cr9.LIZLLL("fresco:fadeDuration", new C2234371CQm("0"), visibilityLockableDraweeView);
        c1cr9.LIZJ(visibilityLockableDraweeView);
        C1CPL.LIZ(visibilityLockableDraweeView);
        return visibilityLockableDraweeView;
    }

    public static final View inflate$238(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rsa);
        duxTextView.setMaxLines(1);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$239(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvv);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084f30);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11314f);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$24(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.d5r);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$240(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.zh4);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("focusCrop"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$241(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.vro);
        viewLIZ.setClickable(true);
        viewLIZ.setFocusable(true);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$242(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.vbo);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$243(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.rvo);
        smartImageView.setFocusable(false);
        smartImageView.setFocusableInTouchMode(false);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:backgroundImage", new C2234361CQl("2131242718", "drawable"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$244(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.commercialize.views.TopViewContainerFrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new TopViewContainerFrameLayout(context);
        }
        viewLIZ.setId(R.id.yk__res_0x7f0aa090);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$245(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.iw_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$246(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartCircleImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartCircleImageView", viewGroup);
        if (smartCircleImageView == null) {
            smartCircleImageView = new SmartCircleImageView(context);
        }
        smartCircleImageView.setId(R.id.rq5);
        smartCircleImageView.setFocusable(false);
        smartCircleImageView.setFocusableInTouchMode(false);
        smartCircleImageView.setVisibility(8);
        C1CR2.LIZIZ("app:placeholderImage", new C2234361CQl("2131236106", "drawable"), smartCircleImageView, layoutParams);
        C1CR2.LIZ(smartCircleImageView, layoutParams);
        C1CPL.LIZ(smartCircleImageView);
        return smartCircleImageView;
    }

    public static final View inflate$247(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id._48i_res_0x7f0aca1d);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0815ea);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$249(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.search_bg);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGPrimary));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$25(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.nkq);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08173b);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setText(R.string.__res_0x7f114fd1);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setFontType("medium");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$250(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id._47_res_0x7f0a0532);
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061bd2));
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$251(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        DuxBadgeView duxBadgeView = (DuxBadgeView) C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (duxBadgeView == null) {
            duxBadgeView = new DuxBadgeView(context);
        }
        duxBadgeView.setId(R.id.bma);
        duxBadgeView.setVisibility(8);
        duxBadgeView.setMode(1);
        C1CPL.LIZ(duxBadgeView);
        return duxBadgeView;
    }

    public static final View inflate$252(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.k_q_res_0x7f0a4c4f);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$254(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rsk);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f084958);
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084965);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$255(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtStatusView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DmtStatusView(context);
        }
        viewLIZ.setId(R.id.ipc);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$256(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.xs_);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f113c5c));
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f1112a8);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$257(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setId(R.id.a55);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080cb3);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f118c9e));
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        dmtTextView.setGravity(16);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()));
        dmtTextView.setText(R.string.__res_0x7f118c9d);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0616ee));
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f0833fd), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$258(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.yb6);
        appCompatTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0600b5));
        appCompatTextView.setGravity(1);
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextReverse3));
        appCompatTextView.setTextSize(2, 14.0f);
        appCompatTextView.setVisibility(8);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$260(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.fl8);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$261(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.l35);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.transparent));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$262(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.rvq);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$263(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.igy);
        linearLayout.setPadding((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f0812dd);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081408);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setTextSize(2, 14.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setText(R.string.__res_0x7f11305d);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$264(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.xr);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$265(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.j4j);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084230);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$266(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartCircleImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartCircleImageView", viewGroup);
        if (smartCircleImageView == null) {
            smartCircleImageView = new SmartCircleImageView(context);
        }
        smartCircleImageView.setId(R.id.tg4);
        smartCircleImageView.setFocusable(false);
        smartCircleImageView.setFocusableInTouchMode(false);
        smartCircleImageView.setVisibility(8);
        C1CR2.LIZIZ("app:placeholderImage", new C2234361CQl("2131247650", "drawable"), smartCircleImageView, layoutParams);
        C1CR2.LIZ(smartCircleImageView, layoutParams);
        C1CPL.LIZ(smartCircleImageView);
        return smartCircleImageView;
    }

    public static final View inflate$267(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._2wo_res_0x7f0abb9d);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setImportantForAccessibility(1);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f112f50);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$268(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._03f_res_0x7f0ab01b);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$269(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.qs7);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$27(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._24d_res_0x7f0abcd5);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080ce0);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        dmtTextView.setText(R.string.__res_0x7f1173c2);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0606ba));
        dmtTextView.setTextSize(1, 11.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$271(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id._3o0_res_0x7f0ac0b7);
        dmtTextView.setFocusable(false);
        dmtTextView.setGravity(17);
        dmtTextView.setVisibility(8);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$272(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new ProfileSerialGradientView(context);
        }
        viewLIZ.setId(R.id.u0g);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$273(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setTextSize(2, 15.0f);
        duxTextView.setId(R.id._4v0_res_0x7f0ac81f);
        duxTextView.setGravity(17);
        duxTextView.setMaxLines(1);
        duxTextView.setText(R.string.__res_0x7f113887);
        duxTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        duxTextView.setVisibility(8);
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$274(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._3fl_res_0x7f0abf39);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060187));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setVisibility(8);
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$275(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._2ff_res_0x7f0ab8e4);
        dmtTextView.setAlpha(0.5f);
        dmtTextView.setText(R.string.__res_0x7f111496);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.white));
        dmtTextView.setTextSize(2, 24.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$276(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v4__res_0x7f0a90bb);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$277(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.l6);
        smartImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f1160b6));
        smartImageView.setPadding(smartImageView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), smartImageView.getPaddingRight(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("fitCenter"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:failureImage", new C2234361CQl("2131249504", "drawable"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:failureImageScaleType", new C2234371CQm("fitCenter"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$278(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.j_r_res_0x7f0a460c);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$279(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._4ck_res_0x7f0ac511);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$28(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.vtj);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f08241e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$280(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new AdHalfWebPageMaskLayer(context);
        }
        viewLIZ.setId(R.id.b0s);
        viewLIZ.setImportantForAccessibility(1);
        viewLIZ.setClickable(true);
        viewLIZ.setFocusable(true);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$281(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.w9l);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$282(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._1n__res_0x7f0ab400);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        dmtTextView.setTextSize(2, 11.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$283(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.rqt);
        viewLIZ.setVisibility(8);
        viewLIZ.setImportantForAccessibility(2);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$284(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.na_);
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:placeholderImage", new C2234361CQl("2131235859", "drawable"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$285(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.iw__res_0x7f0a3d29);
        frameLayout.setVisibility(8);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081f4f);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.pfa);
        c818160VwR.setInflater(new AfS144S0000000_47(342));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 144.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        c818160VwR.LIZ(R.id._1yn_res_0x7f0ab5a2);
        c818160VwR.LIZ(R.id._0m9_res_0x7f0aad79);
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$286(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 12.0f);
        dmtTextView.setId(R.id.title);
        dmtTextView.setGravity(17);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setVisibility(8);
        dmtTextView.setFontType("medium");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$287(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.mqd);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$288(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k_w_res_0x7f0a4ca5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$29(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.lym);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$290(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._4sm_res_0x7f0ac798);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$291(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setTextSize(2, 15.0f);
        duxTextView.setId(R.id._4vz_res_0x7f0ac81e);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f084f30);
        duxTextView.setGravity(17);
        duxTextView.setMaxLines(1);
        duxTextView.setText(R.string.__res_0x7f11314f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setVisibility(8);
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$292(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._100_res_0x7f0ab5ff);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060187));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$293(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rot);
        frameLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", frameLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setId(R.id._2p0_res_0x7f0aba90);
        appCompatTextView.setGravity(17);
        appCompatTextView.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingBottom());
        appCompatTextView.setText(R.string.__res_0x7f115ebc);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics());
        }
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            frameLayout.addView(appCompatTextView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$294(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.ied);
        linearLayout.setGravity(8388661);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$295(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0y4_res_0x7f0aaf6c);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$296(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.bullet.ui.common.BulletContainerView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new BulletContainerView(context);
        }
        viewLIZ.setId(R.id.p___res_0x7f0a6c64);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$297(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.x8);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$299(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.rst);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f084975);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$3(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.miz);
        duxImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        duxImageView.setImageResource(R.drawable.__res_0x7f08146e);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$30(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rrn);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084945);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrk);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rrp);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.BGPrimary));
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextSize(2, 15.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$300(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.f_z_res_0x7f0a2cd6);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$301(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup relativeLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        if (relativeLayout == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.e8__res_0x7f0a25f6);
        relativeLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082701);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(9, -1);
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            relativeLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView2 == null) {
            appCompatImageView2 = new AppCompatImageView(context);
        }
        appCompatImageView2.setImageResource(R.drawable.__res_0x7f082703);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(11, -1);
        }
        C1CPL.LIZ(appCompatImageView2);
        if (appCompatImageView2.getParent() == null) {
            relativeLayout.addView(appCompatImageView2, layoutParams3);
        }
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    public static final View inflate$303(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.xow);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        appCompatTextView.setTextSize(1, 11.0f);
        appCompatTextView.setVisibility(8);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$305(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.lws);
        viewLIZ.setBackgroundDrawable(null);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$306(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DuxBadgeView(context);
        }
        viewLIZ.setId(R.id.bma);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$307(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._4m0_res_0x7f0ac6b3);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060f32));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$308(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k___res_0x7f0a4cb4);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$309(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.viewpager2.widget.ViewPager2", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new ViewPager2(context);
        }
        viewLIZ.setId(R.id.o_g_res_0x7f0a65d2);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$31(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rri);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084942);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrh);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084951);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 17.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 17.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.rrj);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setLines(1);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setText(R.string.__res_0x7f116741);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        appCompatTextView.setTextSize(2, 13.0f);
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$310(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pra);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$311(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.r22);
        appCompatImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$312(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.ipd);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060004));
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$313(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.uv0);
        frameLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f11703e));
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.uv1);
        appCompatImageView.setContentDescription("");
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085094);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$315(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id.fe2);
        dmtTextView.setTypeface(Typeface.create("sans-serif-medium", 0));
        dmtTextView.setGravity(17);
        dmtTextView.setLines(1);
        dmtTextView.setVisibility(8);
        dmtTextView.setText(R.string.__res_0x7f111fc8);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff"));
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$316(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l1t);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$317(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SurfaceView surfaceView = (SurfaceView) C2254381D5l.LIZ(context, "android.view.SurfaceView", viewGroup);
        if (surfaceView == null) {
            surfaceView = new SurfaceView(context);
        }
        surfaceView.setVisibility(8);
        C1CPL.LIZ(surfaceView);
        return surfaceView;
    }

    public static final View inflate$318(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.bullet.ui.common.BulletContainerView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new BulletContainerView(context);
        }
        viewLIZ.setId(R.id.p___res_0x7f0a6c63);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$319(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.p___res_0x7f0a6c65);
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.p___res_0x7f0a6c64);
        c818160VwR.setInflater(new AfS144S0000000_47(296));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) resources.getDimension(R.dimen.__res_0x7f070313));
        }
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$32(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.j4j);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageResource", new C2234361CQl("2131247664", "drawable"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("fitCenter"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$320(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        RemoteImageView remoteImageView = (RemoteImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id._2b_res_0x7f0a04c2);
        remoteImageView.setVisibility(8);
        C1CRA c1cra = new C1CRA();
        c1cra.LIZJ("fresco:actualImageScaleType", new C2234371CQm("fitCenter"), remoteImageView, layoutParams);
        c1cra.LIZIZ(remoteImageView, layoutParams);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$321(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.h46);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$322(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup relativeLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        if (relativeLayout == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.e8__res_0x7f0a25f5);
        relativeLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.e86);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082705);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(9, -1);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(12, -1);
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            relativeLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView2 == null) {
            appCompatImageView2 = new AppCompatImageView(context);
        }
        appCompatImageView2.setId(R.id.e89);
        appCompatImageView2.setImageResource(R.drawable.__res_0x7f082707);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(11, -1);
        }
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(12, -1);
        }
        C1CPL.LIZ(appCompatImageView2);
        if (appCompatImageView2.getParent() == null) {
            relativeLayout.addView(appCompatImageView2, layoutParams3);
        }
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.ViewGroup$LayoutParams, android.widget.FrameLayout$LayoutParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.ViewGroup$LayoutParams, android.widget.FrameLayout$LayoutParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final View inflate$323(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ?? frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.i5q);
        frameLayout.setVisibility(8);
        frameLayout.setClipChildren(false);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081f4f);
        ViewGroup viewGroup3 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", frameLayout);
        ?? frameLayout2 = viewGroup3;
        if (viewGroup3 == null) {
            frameLayout2 = new FrameLayout(context);
        }
        frameLayout2.setId(R.id.yy3);
        frameLayout2.setBackgroundResource(R.drawable.__res_0x7f08171b);
        ?? layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 144.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", frameLayout2);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        ?? layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.nfb);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082734);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams4);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.vpt);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setText(R.string.__res_0x7f11820f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams5)) {
            layoutParams5.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams5);
        }
        C1CPL.LIZ(linearLayout);
        if (linearLayout.getParent() == null) {
            frameLayout2.addView(linearLayout, layoutParams3);
        }
        C1CPL.LIZ(frameLayout2);
        if (frameLayout2.getParent() == null) {
            frameLayout.addView(frameLayout2, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$324(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.i1f);
        frameLayout.setVisibility(8);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", frameLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._22b_res_0x7f0abc83);
        dmtTextView.setText(R.string.__res_0x7f117256);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060005));
        dmtTextView.setTextSize(1, 16.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            frameLayout.addView(dmtTextView, layoutParams2);
        }
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.pxs);
        c818160VwR.setInflater(new AfS144S0000000_47(304));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$325(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.d___res_0x7f0a1ffa);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0807e6);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$326(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0y6_res_0x7f0aaf6e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$327(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.rz1);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$328(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k_1_res_0x7f0a4caa);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$329(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.m_t);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082a00);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.__res_0x7f060095));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$33(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.vw4);
        frameLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f11703e));
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.vw3);
        appCompatImageView.setContentDescription("");
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085046);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$330(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.r03);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$331(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.vw4);
        frameLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f11703e));
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.vw3);
        appCompatImageView.setContentDescription("");
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085046);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$332(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView visibilityNotifyDmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.VisibilityNotifyDmtTextView", viewGroup);
        if (visibilityNotifyDmtTextView == null) {
            visibilityNotifyDmtTextView = new VisibilityNotifyDmtTextView(context);
        }
        visibilityNotifyDmtTextView.setTextSize(2, 13.0f);
        visibilityNotifyDmtTextView.setId(R.id.h2g);
        visibilityNotifyDmtTextView.setBackgroundResource(R.drawable.__res_0x7f080cb3);
        visibilityNotifyDmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f118cb2));
        visibilityNotifyDmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        visibilityNotifyDmtTextView.setGravity(16);
        visibilityNotifyDmtTextView.setPadding((int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), visibilityNotifyDmtTextView.getPaddingTop(), visibilityNotifyDmtTextView.getPaddingRight(), visibilityNotifyDmtTextView.getPaddingBottom());
        visibilityNotifyDmtTextView.setPadding(visibilityNotifyDmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), visibilityNotifyDmtTextView.getPaddingRight(), visibilityNotifyDmtTextView.getPaddingBottom());
        visibilityNotifyDmtTextView.setPadding(visibilityNotifyDmtTextView.getPaddingLeft(), visibilityNotifyDmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), visibilityNotifyDmtTextView.getPaddingBottom());
        visibilityNotifyDmtTextView.setPadding(visibilityNotifyDmtTextView.getPaddingLeft(), visibilityNotifyDmtTextView.getPaddingTop(), visibilityNotifyDmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()));
        visibilityNotifyDmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0616ee));
        visibilityNotifyDmtTextView.setVisibility(8);
        visibilityNotifyDmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f08064d), (Drawable) null, (Drawable) null, (Drawable) null);
        visibilityNotifyDmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(visibilityNotifyDmtTextView);
        return visibilityNotifyDmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$333(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.s_7_res_0x7f0a7f24);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) C2254381D5l.LIZ(context, "com.facebook.drawee.view.SimpleDraweeView", linearLayout2);
        if (simpleDraweeView == null) {
            simpleDraweeView = new SimpleDraweeView(context);
        }
        simpleDraweeView.setId(R.id.mo1);
        simpleDraweeView.setScaleType(ImageView.ScaleType.FIT_XY);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 140.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 140.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CR9 c1cr9 = new C1CR9();
        c1cr9.LIZLLL("app:actualImageScaleType", new C2234371CQm("fitXY"), simpleDraweeView);
        c1cr9.LIZJ(simpleDraweeView);
        C1CPL.LIZ(simpleDraweeView);
        if (simpleDraweeView.getParent() == null) {
            linearLayout2.addView(simpleDraweeView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 20.0f);
        dmtTextView.setTypeface(Typeface.create("sans-serif-medium", 0));
        dmtTextView.setGravity(17);
        dmtTextView.setLines(1);
        dmtTextView.setText(R.string.__res_0x7f112a11);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ccffffff"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout2.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$334(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l3i);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$335(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d37f5, viewGroup, false, 0);
        viewLIZIZ.setId(R.id.bky);
        viewLIZIZ.setVisibility(8);
        return viewLIZIZ;
    }

    public static final View inflate$336(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ryh);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$337(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ycq);
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.bullet.ui.common.BulletContainerView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new BulletContainerView(context);
        }
        viewLIZ.setId(R.id.ycp);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$338(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d09b3, viewGroup, false, 0);
        viewLIZIZ.setId(R.id.xg);
        viewLIZIZ.setVisibility(8);
        return viewLIZIZ;
    }

    public static final View inflate$339(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pi4);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.m38);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 13.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 13.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.j6f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFBC66"));
        dmtTextView.setTextSize(2, 11.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$34(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.y1n);
        duxImageView.setBackgroundResource(R.drawable.__res_0x7f08524b);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$340(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._3gd_res_0x7f0abf59);
        dmtTextView.setText(R.string.__res_0x7f112f5d);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$341(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.th3);
        frameLayout.setVisibility(8);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f08131b);
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", frameLayout);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setImageResource(R.drawable.__res_0x7f084be4);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(duxImageView);
        if (duxImageView.getParent() == null) {
            frameLayout.addView(duxImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$343(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.nri);
        appCompatImageView.setVisibility(8);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081ffe);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$345(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d0484, viewGroup, false, 0);
        viewLIZIZ.setId(R.id.h41);
        viewLIZIZ.setVisibility(8);
        return viewLIZIZ;
    }

    public static final View inflate$346(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.uje);
        viewLIZ.setVisibility(8);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.transparent));
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$347(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k___res_0x7f0a4cb3);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$348(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrv);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084953);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$349(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pra);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$35(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.u_i_res_0x7f0a8bb9);
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$350(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.tj__res_0x7f0a80b7);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f08499e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$351(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.my__res_0x7f0a5729);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082f66);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$352(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.xs__res_0x7f0a9b80);
        frameLayout.setVisibility(8);
        frameLayout.setPadding(frameLayout.getPaddingLeft(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()));
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.xs__res_0x7f0a9b7f);
        appCompatImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f113c5c));
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084fb2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) resources.getDimension(R.dimen.__res_0x7f070961));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) resources.getDimension(R.dimen.__res_0x7f070961));
        }
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$353(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id._07k_res_0x7f0ab0c0);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$354(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id._42r_res_0x7f0ac92e);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.airbnb.lottie.LottieAnimationView", linearLayout2);
        if (viewLIZ == null) {
            viewLIZ = new com.airbnb.lottie.LottieAnimationView(context);
        }
        viewLIZ.setId(R.id._42q_res_0x7f0ac92d);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 160.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 160.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout2.addView(viewLIZ, layoutParams2);
        }
        TextView appCompatTextView = (TextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout2);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id._42s_res_0x7f0ac92f);
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        appCompatTextView.setText(R.string.__res_0x7f11b2b1);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 28.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout2.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$355(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0s_res_0x7f0a0483);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$356(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView sizeChangeTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ui.SizeChangeTextView", viewGroup);
        if (sizeChangeTextView == null) {
            sizeChangeTextView = new SizeChangeTextView(context);
        }
        sizeChangeTextView.setTextSize(2, 11.0f);
        sizeChangeTextView.setId(R.id.dmk);
        sizeChangeTextView.setEllipsize(TextUtils.TruncateAt.END);
        sizeChangeTextView.setGravity(17);
        sizeChangeTextView.setMaxLines(1);
        sizeChangeTextView.setPadding(sizeChangeTextView.getPaddingLeft(), sizeChangeTextView.getPaddingTop(), sizeChangeTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        sizeChangeTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        sizeChangeTextView.setVisibility(8);
        sizeChangeTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(sizeChangeTextView);
        return sizeChangeTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$357(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id._4j9_res_0x7f0ac644);
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new RecyclerView(context);
        }
        viewLIZ.setId(R.id._4j8_res_0x7f0ac643);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        View viewLIZ2 = C2254381D5l.LIZ(context, "android.view.View", frameLayout);
        if (viewLIZ2 == null) {
            viewLIZ2 = new View(context);
        }
        viewLIZ2.setElevation(TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        viewLIZ2.setBackgroundResource(R.drawable.__res_0x7f0812d6);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), -1);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 1;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 1;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 1;
        }
        C1CPL.LIZ(viewLIZ2);
        if (viewLIZ2.getParent() == null) {
            frameLayout.addView(viewLIZ2, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$358(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.fz2);
        dmtTextView.setVisibility(8);
        dmtTextView.setTypeface(Typeface.create("ProximaNova", 0));
        dmtTextView.setLineHeight((int) TypedValue.applyDimension(2, 16.0f, resources.getDisplayMetrics()));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        dmtTextView.setText(R.string.__res_0x7f112464);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$359(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView circleImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.CircleImageView", viewGroup);
        if (circleImageView == null) {
            circleImageView = new CircleImageView(context);
        }
        circleImageView.setId(R.id._3gx_res_0x7f0abf6d);
        circleImageView.setVisibility(8);
        C1CPL.LIZ(circleImageView);
        return circleImageView;
    }

    public static final View inflate$361(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxBadgeView = (TextView) C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (duxBadgeView == null) {
            duxBadgeView = new DuxBadgeView(context);
        }
        duxBadgeView.setId(R.id.bma);
        duxBadgeView.setMaxWidth((int) TypedValue.applyDimension(1, 59.0f, resources.getDisplayMetrics()));
        duxBadgeView.setEllipsize(TextUtils.TruncateAt.END);
        duxBadgeView.setVisibility(8);
        C1CPL.LIZ(duxBadgeView);
        return duxBadgeView;
    }

    public static final View inflate$362(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.dg2);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$363(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k4m);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$364(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ru1);
        frameLayout.setVisibility(8);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f084958);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084965);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$365(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.r07);
        smartImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:fadeDuration", new C2234371CQm("300"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$366(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.nc9);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082f66);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$367(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.mate.add.MateButton", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MateButton(context);
        }
        viewLIZ.setId(R.id._5k_res_0x7f0a0543);
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$368(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id._5b5_res_0x7f0acb4f);
        commonItemViewX2C.setVisibility(8);
        commonItemViewX2C.setContentDescription(context.getResources().getString(R.string.__res_0x7f11b973));
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131243523", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131868019", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:style_fit_large_font_mode", new C2234371CQm("true"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131105518", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$369(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.lmu);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08070e);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$37(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.ono);
        duxTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(16);
        duxTextView.setMaxLines(1);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTextSize(2, 12.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$370(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.e3p);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060049));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$371(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._06v_res_0x7f0ab0a3);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextSecondary));
        dmtTextView.setTextSize(2, 14.0f);
        dmtTextView.setVisibility(8);
        dmtTextView.setFontType("regular");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(2, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$373(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AnchorPauseTipsView anchorPauseTipsView = (AnchorPauseTipsView) C2254381D5l.LIZ(context, "com.bytedance.android.livesdk.common.AnchorPauseTipsView", viewGroup);
        if (anchorPauseTipsView == null) {
            anchorPauseTipsView = new AnchorPauseTipsView(context);
        }
        anchorPauseTipsView.setId(R.id.am2);
        anchorPauseTipsView.setVisibility(8);
        C1CPL.LIZ(anchorPauseTipsView);
        return anchorPauseTipsView;
    }

    public static final View inflate$374(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.ifq);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$375(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.i1j);
        frameLayout.setClipChildren(false);
        frameLayout.setVisibility(8);
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$376(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        FpsControlFrameLayout fpsControlFrameLayout = (FpsControlFrameLayout) C2254381D5l.LIZ(context, "com.bytedance.highperformanceview.fps.FpsControlFrameLayout", viewGroup);
        if (fpsControlFrameLayout == null) {
            fpsControlFrameLayout = new FpsControlFrameLayout(context);
        }
        fpsControlFrameLayout.setId(R.id._4ld_res_0x7f0ac674);
        fpsControlFrameLayout.setClipChildren(false);
        fpsControlFrameLayout.setVisibility(8);
        fpsControlFrameLayout.setFpsGroup("fps_common_switch");
        C1CPL.LIZ(fpsControlFrameLayout);
        return fpsControlFrameLayout;
    }

    public static final View inflate$377(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.j4j);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084230);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$379(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id._4i__res_0x7f0ac61e);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout2);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.fg3);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        appCompatTextView.setTextSize(1, 24.0f);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout2.addView(appCompatTextView, layoutParams2);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout2);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.xm0);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08158f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 17.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout2.addView(appCompatImageView, layoutParams3);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout2);
        if (appCompatTextView2 == null) {
            appCompatTextView2 = new AppCompatTextView(context);
        }
        appCompatTextView2.setId(R.id._03b_res_0x7f0ab017);
        appCompatTextView2.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        appCompatTextView2.setTextSize(1, 24.0f);
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        appCompatTextView2.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView2);
        if (appCompatTextView2.getParent() == null) {
            linearLayout2.addView(appCompatTextView2, layoutParams4);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$38(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.vbf);
        hSImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$380(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.vx);
        smartImageView.setVisibility(8);
        smartImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06010d));
        C1CR2.LIZIZ("fresco:actualImageScaleType", new C2234371CQm("centerCrop"), smartImageView, layoutParams);
        C1CR2.LIZIZ("fresco:placeholderImage", new C2234361CQl("2131099917", "color"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$381(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.h_p);
        appCompatImageView.setAlpha(0.6f);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081db5);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$382(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxCircleImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.widget.DuxCircleImageView", viewGroup);
        if (duxCircleImageView == null) {
            duxCircleImageView = new DuxCircleImageView(context);
        }
        duxCircleImageView.setId(R.id._3gt_res_0x7f0abf69);
        duxCircleImageView.setVisibility(8);
        duxCircleImageView.setBackgroundResource(R.drawable.__res_0x7f081ffa);
        C1CPL.LIZ(duxCircleImageView);
        return duxCircleImageView;
    }

    public static final View inflate$383(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k_q_res_0x7f0a4cc7);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$384(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rrn);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f085f53);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrk);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) resources.getDimension(R.dimen.__res_0x7f070add), (int) resources.getDimension(R.dimen.__res_0x7f070add));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rrp);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLineHeight((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$385(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id._3y__res_0x7f0ac258);
        appCompatImageView.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), appCompatImageView.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), appCompatImageView.getPaddingBottom());
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084956);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$386(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.my__res_0x7f0a5728);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085084);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$387(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.mate.add.MateButton", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MateButton(context);
        }
        viewLIZ.setId(R.id._5j_res_0x7f0a0542);
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$388(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id.u55);
        commonItemViewX2C.setVisibility(8);
        commonItemViewX2C.setContentDescription(context.getResources().getString(R.string.__res_0x7f11722b));
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131241545", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131849771", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:style_fit_large_font_mode", new C2234371CQm("true"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131105518", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$389(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.hfj);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$39(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.jnz);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$390(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.wyy);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("fitStart"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$391(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtStatusView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DmtStatusView(context);
        }
        viewLIZ.setId(R.id.uje);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGPrimary));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$392(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id._07e_res_0x7f0ab0ba);
        linearLayout2.setBaselineAligned(false);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingBottom());
        linearLayout2.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id._07c_res_0x7f0ab0b8);
        c818160VwR.setInflater(new AfS144S0000000_47(411));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
        }
        if (c818160VwR.getParent() == null) {
            linearLayout2.addView(c818160VwR, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout2);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._07f_res_0x7f0ab0bb);
        duxTextView.setGravity(16);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setTextColor(resources.getColorStateList(R.color.BGReverse));
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout2.addView(duxTextView, layoutParams3);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id._07d_res_0x7f0ab0b9);
        c818160VwR2.setInflater(new AfS144S0000000_47(428));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((FrameLayout.LayoutParams) layoutParams4).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((DrawerLayout.LayoutParams) layoutParams4).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
        }
        if (c818160VwR2.getParent() == null) {
            linearLayout2.addView(c818160VwR2, layoutParams4);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$393(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l2__res_0x7f0a5167);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$394(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView coverImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.widget.CoverImageView", viewGroup);
        if (coverImageView == null) {
            coverImageView = new CoverImageView(context);
        }
        coverImageView.setId(R.id.kqb);
        coverImageView.setVisibility(8);
        C1CPL.LIZ(coverImageView);
        return coverImageView;
    }

    public static final View inflate$395(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ef6);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$396(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v2e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$397(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._1n__res_0x7f0ab400);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        dmtTextView.setTextSize(2, 11.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$398(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.e2k);
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id._3gd_res_0x7f0abf59);
        c818160VwR.setInflater(new AfS144S0000000_47(378));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$399(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.ufd);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout2);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.ufe);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08156e);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout2.addView(appCompatImageView, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout2);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.uff);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060289));
        appCompatTextView.setTextSize(1, 12.0f);
        appCompatTextView.setText("上滑可精准调节播放进度");
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout2.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$4(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._4i9_res_0x7f0ac61c);
        viewLIZ.setClickable(false);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f081590);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$40(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.d1u);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$401(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ivq);
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.airbnb.lottie.LottieAnimationView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new com.airbnb.lottie.LottieAnimationView(context);
        }
        viewLIZ.setId(R.id._1sw_res_0x7f0ab4b9);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$402(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ggr);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$403(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        DuxBadgeView duxBadgeView = (DuxBadgeView) C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (duxBadgeView == null) {
            duxBadgeView = new DuxBadgeView(context);
        }
        duxBadgeView.setId(R.id.bma);
        duxBadgeView.setVisibility(8);
        duxBadgeView.setMode(1);
        C1CPL.LIZ(duxBadgeView);
        return duxBadgeView;
    }

    public static final View inflate$404(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k4k);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$405(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rq8);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f085f53);
        linearLayout.setVisibility(8);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.m_s);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082cde);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.__res_0x7f060095));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) resources.getDimension(R.dimen.__res_0x7f070add), (int) resources.getDimension(R.dimen.__res_0x7f070add));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._2p5_res_0x7f0aba95);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setLines(1);
        duxTextView.setLineHeight((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        duxTextView.setSingleLine(true);
        duxTextView.setTextSize(2, 13.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.m_t);
        c818160VwR.setInflater(new AfS144S0000000_47(329));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        if (c818160VwR.getParent() == null) {
            linearLayout.addView(c818160VwR, layoutParams4);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$406(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.vc__res_0x7f0a8c50);
        appCompatImageView.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), appCompatImageView.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), appCompatImageView.getPaddingBottom());
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084956);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$407(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.k0_);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084a17);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$408(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.neq);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082af9);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$409(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id.c_4_res_0x7f0a19da);
        commonItemViewX2C.setVisibility(8);
        if (TextView.class.isInstance(commonItemViewX2C)) {
            C1CPL.LIZLLL((int) TypedValue.applyDimension(1, 53.0f, resources.getDisplayMetrics()), commonItemViewX2C);
        } else {
            commonItemViewX2C.setMinimumHeight((int) TypedValue.applyDimension(1, 53.0f, resources.getDisplayMetrics()));
        }
        C1CRD.LIZJ("app:style_fit_large_font_mode", new C2234371CQm("true"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131241501", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131822003", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_icon_tint", new C2234361CQl("2131100034", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131100034", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:desc_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_ui_mode", new C2234371CQm("on_off"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$41(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ens);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$410(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.u_c_res_0x7f0a8bb3);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06013d));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$411(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id._07c_res_0x7f0ab0b8);
        smartImageView.setVisibility(8);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$412(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.m_y_res_0x7f0a5977);
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._0zi_res_0x7f0aaf7e);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f086319);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 96.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$413(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l29);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$414(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.ifo);
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstBGInverse));
        frameLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ifn);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$415(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ozo);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$416(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 11.0f);
        dmtTextView.setId(R.id.dmk);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$417(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        ViewGroup linearLayout = viewGroup2;
        if (viewGroup2 == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.nv__res_0x7f0a5cf9);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        linearLayout.setVisibility(8);
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._2i6_res_0x7f0ab97a);
        duxTextView.setGravity(17);
        duxTextView.setTextSize(2, 15.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060291));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams2);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$418(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new RecyclerView(context);
        }
        viewLIZ.setId(R.id.eru);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$419(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.lkw);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$421(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.dux.widget.RadiusLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new RadiusLayout(context);
        }
        viewLIZ.setId(R.id.ml5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$423(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.rq__res_0x7f0a7553);
        duxImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f115fce));
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$424(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 10.0f);
        dmtTextView.setId(R.id.ehv);
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        dmtTextView.setText(R.string.__res_0x7f11b7b2);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f0850d5), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$425(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.keo);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f11382a));
        dmtTextView.setGravity(17);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11382a);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$426(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id._4c__res_0x7f0ac52b);
        commonItemViewX2C.setVisibility(8);
        commonItemViewX2C.setContentDescription(context.getResources().getString(R.string.__res_0x7f118ca1));
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131241502", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131856545", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_icon_tint", new C2234361CQl("2131100034", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:style_fit_large_font_mode", new C2234371CQm("true"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131105518", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$427(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id._3qr_res_0x7f0ac101);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0831c5);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$428(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id._07d_res_0x7f0ab0b9);
        smartImageView.setVisibility(8);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$429(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.vmu);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$43(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.x3i);
        appCompatImageView.setVisibility(8);
        appCompatImageView.setImportantForAccessibility(2);
        appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f08133b);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$430(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l3i);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$431(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ef__res_0x7f0a2162);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$432(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._4hi_res_0x7f0ac5d9);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$434(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pi4);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.m38);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 13.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 13.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.j6f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFBC66"));
        dmtTextView.setTextSize(2, 11.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$435(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        ViewGroup linearLayout = viewGroup2;
        if (viewGroup2 == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.ezq);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        linearLayout.setVisibility(8);
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", linearLayout);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.kz4);
        duxImageView.setImageResource(R.drawable.__res_0x7f082bb5);
        ImageViewCompat.setImageTintList(duxImageView, resources.getColorStateList(R.color.__res_0x7f060096));
        C0XNE.LIZJ(5, null);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(duxImageView);
        if (duxImageView.getParent() == null) {
            linearLayout.addView(duxImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.yxz);
        duxTextView.setGravity(17);
        duxTextView.setTextSize(2, 15.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060096));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$436(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new RecyclerView(context);
        }
        viewLIZ.setId(R.id.epe);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$437(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 12.0f);
        dmtTextView.setId(R.id.zym);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08171f);
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$438(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.h_e);
        duxImageView.setImageResource(R.drawable.__res_0x7f082b68);
        duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$439(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._47r_res_0x7f0ac9fe);
        viewLIZ.setAlpha(0.0f);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#111111"));
        viewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f113924));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$44(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.mte);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08173a);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setFontType("medium");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$440(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k66);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$441(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.ru1);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0831a2);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$442(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.m_d_res_0x7f0a58e9);
        frameLayout.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", frameLayout);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rro);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084943);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrm);
        appCompatImageView.setPadding((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495c);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams3);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rrq);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setText("去汽水听");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.setMarginEnd((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams4);
        }
        C1CPL.LIZ(linearLayout);
        if (linearLayout.getParent() == null) {
            frameLayout.addView(linearLayout, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$443(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rso);
        duxTextView.setGravity(17);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f06142c));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$444(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id._5e6_res_0x7f0acbc8);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f084ea6);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$445(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvx);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f113291);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$446(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id.d1s);
        commonItemViewX2C.setVisibility(8);
        commonItemViewX2C.setContentDescription(context.getResources().getString(R.string.__res_0x7f111567));
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131242186", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131826023", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_icon_tint", new C2234361CQl("2131100034", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:style_fit_large_font_mode", new C2234371CQm("true"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131105518", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$447(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout drawChildOptLinearLayout = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout", viewGroup);
        if (drawChildOptLinearLayout == null) {
            drawChildOptLinearLayout = new DrawChildOptLinearLayout(context);
        }
        drawChildOptLinearLayout.setId(R.id.kad);
        drawChildOptLinearLayout.setOrientation(1);
        drawChildOptLinearLayout.setVisibility(8);
        LinearLayout drawChildOptLinearLayout2 = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout", drawChildOptLinearLayout);
        if (drawChildOptLinearLayout2 == null) {
            drawChildOptLinearLayout2 = new DrawChildOptLinearLayout(context);
        }
        drawChildOptLinearLayout2.setOrientation(0);
        ViewGroup.LayoutParams layoutParamsLIZIZ = C1CPL.LIZIZ(drawChildOptLinearLayout, -1, -2);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", drawChildOptLinearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._2d9_res_0x7f0ab8b2);
        dmtTextView.setGravity(16);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ = C1CPL.LIZIZ(drawChildOptLinearLayout2, -2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.setMarginStart((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.topMargin = (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.setMarginEnd((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.bottomMargin = (int) TypedValue.applyDimension(1, 13.0f, resources.getDisplayMetrics());
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            drawChildOptLinearLayout2.addView(dmtTextView, marginLayoutParamsLIZIZ);
        }
        RecyclerView recyclerView = (RecyclerView) C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", drawChildOptLinearLayout2);
        if (recyclerView == null) {
            recyclerView = new RecyclerView(context);
        }
        recyclerView.setId(R.id.kac);
        recyclerView.setClipToPadding(false);
        recyclerView.setPadding(recyclerView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), recyclerView.getPaddingBottom());
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), (int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParamsLIZIZ2 = C1CPL.LIZIZ(drawChildOptLinearLayout2, -1, -2);
        C1CPL.LIZ(recyclerView);
        if (recyclerView.getParent() == null) {
            drawChildOptLinearLayout2.addView(recyclerView, layoutParamsLIZIZ2);
        }
        C1CPL.LIZ(drawChildOptLinearLayout2);
        if (drawChildOptLinearLayout2.getParent() == null) {
            drawChildOptLinearLayout.addView(drawChildOptLinearLayout2, layoutParamsLIZIZ);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", drawChildOptLinearLayout);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.kab);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0600f2));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ2 = C1CPL.LIZIZ(drawChildOptLinearLayout, -1, (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            marginLayoutParamsLIZIZ2.setMarginStart((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            marginLayoutParamsLIZIZ2.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            drawChildOptLinearLayout.addView(viewLIZ, marginLayoutParamsLIZIZ2);
        }
        C1CPL.LIZ(drawChildOptLinearLayout);
        return drawChildOptLinearLayout;
    }

    public static final View inflate$448(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.khc);
        appCompatImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f116005));
        appCompatImageView.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495e);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$449(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setClipChildren(false);
        frameLayout.setId(R.id.l3y);
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4c000000"));
        frameLayout.setVisibility(8);
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$45(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.FlippableViewPager", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FlippableViewPager(context);
        }
        viewLIZ.setId(R.id.viewpager);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$450(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.l3h);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$451(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.jgw);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$452(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id._0u_res_0x7f0a0485);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$453(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView animationImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.AnimationImageView", viewGroup);
        if (animationImageView == null) {
            animationImageView = new AnimationImageView(context);
        }
        animationImageView.setId(R.id.jbj);
        animationImageView.setVisibility(8);
        C1CPL.LIZ(animationImageView);
        return animationImageView;
    }

    public static final View inflate$457(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.ikr);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08171e);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$458(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.h_0_res_0x7f0a3916);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f081db3);
        duxTextView.setTextColor(resources.getColorStateList(R.color.white));
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        duxTextView.setVisibility(8);
        duxTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f081dc5), (Drawable) null, (Drawable) null, (Drawable) null);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$459(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.kf__res_0x7f0a4712);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082ba5);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$46(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 14.0f);
        dmtTextView.setId(R.id.djn);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f111382));
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 4.5f, resources.getDisplayMetrics()));
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f111381);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0606ba));
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f0826ca), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$460(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.qd5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$461(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ConstraintLayout constraintLayout = (ConstraintLayout) C2254381D5l.LIZ(context, "androidx.constraintlayout.widget.ConstraintLayout", viewGroup);
        if (constraintLayout == null) {
            constraintLayout = new ConstraintLayout(context);
        }
        constraintLayout.setId(R.id.h47);
        constraintLayout.setVisibility(8);
        C1CPL.LIZ(constraintLayout);
        return constraintLayout;
    }

    public static final View inflate$462(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.lfd);
        viewLIZ.setBackgroundResource(R.drawable.im_bg_xemoji_self_make);
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingTop(), viewLIZ.getPaddingRight(), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), viewLIZ.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), viewLIZ.getPaddingTop(), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$463(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setPadding((int) TypedValue.applyDimension(1, -16.0f, resources.getDisplayMetrics()), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, -16.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        linearLayout.setId(R.id.y_g);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$464(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.m_t);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f082a00);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.__res_0x7f060095));
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$465(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        ViewGroup relativeLayout = viewGroup2;
        if (viewGroup2 == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.yyz);
        relativeLayout.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingBottom());
        relativeLayout.setVisibility(8);
        View appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", relativeLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f08496f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 143.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()));
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.addRule(13, -1);
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            relativeLayout.addView(appCompatImageView, layoutParams2);
        }
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", relativeLayout);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        if (RelativeLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.addRule(13, -1);
        }
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView2 == null) {
            appCompatImageView2 = new AppCompatImageView(context);
        }
        appCompatImageView2.setId(R.id.rub);
        appCompatImageView2.setImageResource(R.drawable.__res_0x7f084961);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView2);
        if (appCompatImageView2.getParent() == null) {
            linearLayout.addView(appCompatImageView2, layoutParams4);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.ruc);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams5)) {
            layoutParams5.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams5)) {
            ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams5);
        }
        C1CPL.LIZ(linearLayout);
        if (linearLayout.getParent() == null) {
            relativeLayout.addView(linearLayout, layoutParams3);
        }
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    public static final View inflate$466(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rsf);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.vc__res_0x7f0a8c50);
        c818160VwR.setInflater(new AfS144S0000000_47(406));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (c818160VwR.getParent() == null) {
            linearLayout.addView(c818160VwR, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rse);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setMaxLines(1);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f06142c));
        duxTextView.setTextSize(2, 13.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$467(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvw);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11b5cf);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$468(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        CommonItemViewX2C commonItemViewX2C = (CommonItemViewX2C) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C", viewGroup);
        if (commonItemViewX2C == null) {
            commonItemViewX2C = new CommonItemViewX2C(context);
        }
        commonItemViewX2C.setId(R.id.rxw);
        commonItemViewX2C.setVisibility(8);
        C1CRD.LIZJ("app:left_icon", new C2234361CQl("2131243912", "drawable"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text", new C2234361CQl("2131845433", "string"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:left_text_color", new C2234361CQl("2131105518", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:right_text_color", new C2234361CQl("2131100056", "color"), commonItemViewX2C, layoutParams);
        C1CRD.LIZJ("app:yellow_dot_mode", new C2234371CQm("left_center"), commonItemViewX2C, layoutParams);
        C1CRD.LIZIZ(commonItemViewX2C, layoutParams);
        C1CPL.LIZ(commonItemViewX2C);
        return commonItemViewX2C;
    }

    public static final View inflate$469(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id._3e7_res_0x7f0abf27);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080548);
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        dmtTextView.setGravity(17);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), 0.0f, dmtTextView.getShadowDy(), dmtTextView.getShadowColor());
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), dmtTextView.getShadowDx(), 2.0f, dmtTextView.getShadowColor());
        dmtTextView.setShadowLayer(2.0f, dmtTextView.getShadowDx(), dmtTextView.getShadowDy(), dmtTextView.getShadowColor());
        dmtTextView.setText(R.string.__res_0x7f111f0d);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f061be9));
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f08069d), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$47(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.kn__res_0x7f0a4856);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$470(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout drawChildOptLinearLayout = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout", viewGroup);
        if (drawChildOptLinearLayout == null) {
            drawChildOptLinearLayout = new DrawChildOptLinearLayout(context);
        }
        drawChildOptLinearLayout.setId(R.id.wel);
        drawChildOptLinearLayout.setOrientation(1);
        drawChildOptLinearLayout.setVisibility(8);
        C1CPL.LIZ(drawChildOptLinearLayout);
        return drawChildOptLinearLayout;
    }

    public static final View inflate$471(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.a3_);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f083100);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$472(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id._07k_res_0x7f0ab0c0);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0824d9);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$473(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.o6c);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$474(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.v6_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$475(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.iy__res_0x7f0a3d78);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$476(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.z4);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$477(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.mi0);
        appCompatImageView.setPadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08146f);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$478(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.h46);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$479(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.qju);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$48(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rri);
        linearLayout.setOrientation(0);
        linearLayout.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), linearLayout.getPaddingBottom());
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084942);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrh);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084951);
        ImageViewCompat.setImageTintList(appCompatImageView, resources.getColorStateList(R.color.TextPrimary));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 17.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 17.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", linearLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.rrj);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setLines(1);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setText(R.string.__res_0x7f116741);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            linearLayout.addView(appCompatTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$480(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.muy);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setText(R.string.__res_0x7f114fc4);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.white));
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080f30);
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$482(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id._2zn_res_0x7f0abc16);
        appCompatTextView.setPadding((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), appCompatTextView.getPaddingBottom());
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()));
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0000"));
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        appCompatTextView.setVisibility(8);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$483(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d09b0, viewGroup, false, 0);
        viewLIZIZ.setId(R.id.pp9);
        viewLIZIZ.setVisibility(8);
        return viewLIZIZ;
    }

    public static final View inflate$484(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SmartImageView coverImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.widget.CoverImageView", viewGroup);
        if (coverImageView == null) {
            coverImageView = new CoverImageView(context);
        }
        coverImageView.setId(R.id.faj);
        coverImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("centerCrop"), coverImageView, layoutParams);
        C1CR2.LIZ(coverImageView, layoutParams);
        C1CPL.LIZ(coverImageView);
        return coverImageView;
    }

    public static final View inflate$485(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.k67);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$486(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrv);
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_START);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084954);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$487(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        SmartImageView smartImageView = (SmartImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.m_2);
        smartImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f1160b6));
        smartImageView.setPadding(smartImageView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), smartImageView.getPaddingRight(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        smartImageView.setVisibility(8);
        C1CR2.LIZIZ("app:actualImageScaleType", new C2234371CQm("fitCenter"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:failureImage", new C2234361CQl("2131249504", "drawable"), smartImageView, layoutParams);
        C1CR2.LIZIZ("app:failureImageScaleType", new C2234371CQm("fitCenter"), smartImageView, layoutParams);
        C1CR2.LIZ(smartImageView, layoutParams);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$488(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.t0l);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f084d05);
        duxTextView.setGravity(17);
        duxTextView.setTextColor(resources.getColorStateList(R.color.white));
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$489(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._1l__res_0x7f0ab3af);
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        dmtTextView.setGravity(17);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900"));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f085075), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$49(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.t_4_res_0x7f0a84e7);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060035));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$490(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.uvv);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084f31);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f11314f);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$492(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._1q__res_0x7f0ab479);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(8388611);
        dmtTextView.setMaxLines(2);
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), dmtTextView.getShadowDx(), dmtTextView.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06053a));
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), 0.0f, dmtTextView.getShadowDy(), dmtTextView.getShadowColor());
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), dmtTextView.getShadowDx(), 2.0f, dmtTextView.getShadowColor());
        dmtTextView.setShadowLayer(2.0f, dmtTextView.getShadowDx(), dmtTextView.getShadowDy(), dmtTextView.getShadowColor());
        dmtTextView.setText(R.string.__res_0x7f111f0d);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f061781));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$493(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout drawChildOptLinearLayout = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout", viewGroup);
        if (drawChildOptLinearLayout == null) {
            drawChildOptLinearLayout = new DrawChildOptLinearLayout(context);
        }
        drawChildOptLinearLayout.setId(R.id.fud);
        drawChildOptLinearLayout.setOrientation(1);
        drawChildOptLinearLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", drawChildOptLinearLayout);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.fue);
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060156));
        appCompatTextView.setTextSize(2, 15.0f);
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ = C1CPL.LIZIZ(drawChildOptLinearLayout, -1, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.topMargin = (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatTextView);
        if (appCompatTextView.getParent() == null) {
            drawChildOptLinearLayout.addView(appCompatTextView, marginLayoutParamsLIZIZ);
        }
        C1CPL.LIZ(drawChildOptLinearLayout);
        return drawChildOptLinearLayout;
    }

    public static final View inflate$494(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.gl7);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f080c67);
        duxTextView.setGravity(17);
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        duxTextView.setMaxLines(1);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics()));
        duxTextView.setText(R.string.__res_0x7f118604);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        duxTextView.setTextSize(1, 10.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$495(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._06v_res_0x7f0ab0a3);
        dmtTextView.setFontType("regular");
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$496(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.o1y);
        hSImageView.setBackgroundResource(R.drawable.__res_0x7f086a1f);
        hSImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$497(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.jq_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$498(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.ozp);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$499(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.z5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$5(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.nkc);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f081739);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxEms(12);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setText(R.string.__res_0x7f114fcf);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#18181b"));
        dmtTextView.setVisibility(8);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$50(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.u0q);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08514a);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$500(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.mzs);
        duxImageView.setVisibility(8);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$501(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.b9l);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$502(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 12.0f);
        dmtTextView.setId(R.id.kfk);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setMaxWidth((int) TypedValue.applyDimension(1, 80.0f, resources.getDisplayMetrics()));
        dmtTextView.setVisibility(8);
        dmtTextView.setSingleLine(true);
        dmtTextView.setGravity(17);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$504(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ConstraintLayout constraintLayout = (ConstraintLayout) C2254381D5l.LIZ(context, "androidx.constraintlayout.widget.ConstraintLayout", viewGroup);
        if (constraintLayout == null) {
            constraintLayout = new ConstraintLayout(context);
        }
        constraintLayout.setId(R.id.dnk);
        constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060261));
        constraintLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.kf__res_0x7f0a4712);
        c818160VwR.setInflater(new AfS144S0000000_47(459));
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.bottomToBottom = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.horizontalChainStyle = 2;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.leftToLeft = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.rightToLeft = R.id.djn;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.topToTop = 0;
        }
        if (c818160VwR.getParent() == null) {
            constraintLayout.addView(c818160VwR, layoutParams2);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id.djn);
        c818160VwR2.setInflater(new AfS144S0000000_47(46));
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.bottomToBottom = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.leftToRight = R.id.kf__res_0x7f0a4712;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.rightToRight = 0;
        }
        if (ConstraintLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.topToTop = 0;
        }
        if (c818160VwR2.getParent() == null) {
            constraintLayout.addView(c818160VwR2, layoutParams3);
        }
        C1CPL.LIZ(constraintLayout);
        return constraintLayout;
    }

    public static final View inflate$505(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView coverImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.widget.CoverImageView", viewGroup);
        if (coverImageView == null) {
            coverImageView = new CoverImageView(context);
        }
        coverImageView.setId(R.id.fak);
        coverImageView.setBackgroundResource(R.drawable.__res_0x7f0813e0);
        coverImageView.setVisibility(8);
        C1CPL.LIZ(coverImageView);
        return coverImageView;
    }

    public static final View inflate$506(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.lau);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$507(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.rrn);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f085f53);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rrk);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08495a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) resources.getDimension(R.dimen.__res_0x7f070add), (int) resources.getDimension(R.dimen.__res_0x7f070add));
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rrp);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLineHeight((int) TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()));
        dmtTextView.setLines(1);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060095));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$508(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ViewGroup frameLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rr7);
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.rrn);
        c818160VwR.setInflater(new AfS144S0000000_47(12));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        c818160VwR.LIZ(R.id.rrk);
        c818160VwR.LIZ(R.id.rrp);
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id.rri);
        c818160VwR2.setInflater(new AfS144S0000000_47(31));
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        c818160VwR2.LIZ(R.id.rrh);
        c818160VwR2.LIZ(R.id.rrj);
        if (c818160VwR2.getParent() == null) {
            frameLayout.addView(c818160VwR2, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$509(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.t3t);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$51(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.jbs);
        frameLayout.setVisibility(8);
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id.uvx);
        c818160VwR.setInflater(new AfS144S0000000_47(445));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (c818160VwR.getParent() == null) {
            frameLayout.addView(c818160VwR, layoutParams2);
        }
        C818160VwR c818160VwR2 = new C818160VwR(context);
        c818160VwR2.setId(R.id.uvw);
        c818160VwR2.setInflater(new AfS144S0000000_47(467));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (c818160VwR2.getParent() == null) {
            frameLayout.addView(c818160VwR2, layoutParams3);
        }
        C818160VwR c818160VwR3 = new C818160VwR(context);
        c818160VwR3.setId(R.id.uvv);
        c818160VwR3.setInflater(new AfS144S0000000_47(490));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((LinearLayout.LayoutParams) layoutParams4).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((DrawerLayout.LayoutParams) layoutParams4).gravity = 17;
        }
        if (c818160VwR3.getParent() == null) {
            frameLayout.addView(c818160VwR3, layoutParams4);
        }
        C818160VwR c818160VwR4 = new C818160VwR(context);
        c818160VwR4.setId(R.id._5j_res_0x7f0a0542);
        c818160VwR4.setInflater(new AfS144S0000000_47(114));
        ViewGroup.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (c818160VwR4.getParent() == null) {
            frameLayout.addView(c818160VwR4, layoutParams5);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$510(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.dux.badge.DuxBadgeView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DuxBadgeView(context);
        }
        viewLIZ.setId(R.id.vtk);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$511(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.xs_);
        dmtTextView.setContentDescription(context.getResources().getString(R.string.__res_0x7f113c5c));
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setText(R.string.__res_0x7f1112a8);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setVisibility(8);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$514(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.recyclerview.widget.RecyclerView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new RecyclerView(context);
        }
        viewLIZ.setId(R.id.recycler_view);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$515(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.rn__res_0x7f0a74dc);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f080c67);
        duxTextView.setClickable(false);
        duxTextView.setFocusable(false);
        duxTextView.setGravity(17);
        duxTextView.setMaxLines(1);
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics()));
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        duxTextView.setTextSize(1, 10.0f);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$516(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.vbh);
        hSImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$517(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.qsv);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$52(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.cno);
        linearLayout2.setVisibility(8);
        linearLayout2.setBackgroundResource(R.drawable.__res_0x7f08523b);
        linearLayout2.setOrientation(1);
        DuxCircleImageView duxCircleImageView = (DuxCircleImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.widget.DuxCircleImageView", linearLayout2);
        if (duxCircleImageView == null) {
            duxCircleImageView = new DuxCircleImageView(context);
        }
        duxCircleImageView.setImageResource(R.drawable.__res_0x7f085265);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(duxCircleImageView);
        if (duxCircleImageView.getParent() == null) {
            linearLayout2.addView(duxCircleImageView, layoutParams2);
        }
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", linearLayout2);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setText(R.string.__res_0x7f117569);
        duxTextView.setTextSize(1, 10.0f);
        duxTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        C1CPL.LIZ(duxTextView);
        if (duxTextView.getParent() == null) {
            linearLayout2.addView(duxTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$53(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        ViewGroup linearLayout = viewGroup2;
        if (viewGroup2 == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id._3qy_res_0x7f0ac108);
        linearLayout.setVisibility(8);
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._3qv_res_0x7f0ac105);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f06142c));
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setFontType("medium");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.weight = 1;
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams2);
        }
        C818160VwR c818160VwR = new C818160VwR(context);
        c818160VwR.setId(R.id._3qr_res_0x7f0ac101);
        c818160VwR.setInflater(new AfS144S0000000_47(427));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics());
        }
        if (c818160VwR.getParent() == null) {
            linearLayout.addView(c818160VwR, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$54(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView smartImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.lighten.loader.SmartImageView", viewGroup);
        if (smartImageView == null) {
            smartImageView = new SmartImageView(context);
        }
        smartImageView.setId(R.id.lkw);
        smartImageView.setVisibility(8);
        C1CPL.LIZ(smartImageView);
        return smartImageView;
    }

    public static final View inflate$55(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.vb5);
        hSImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$56(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.bw1);
        hSImageView.setVisibility(8);
        hSImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#303342"));
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$57(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.d1w);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f0812e8);
        duxTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(16);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setPadding(duxTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), duxTextView.getPaddingRight(), duxTextView.getPaddingBottom());
        duxTextView.setPadding(duxTextView.getPaddingLeft(), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        duxTextView.setMaxWidth((int) TypedValue.applyDimension(1, 120.0f, resources.getDisplayMetrics()));
        duxTextView.setMaxLines(1);
        duxTextView.setVisibility(8);
        if (TextView.class.isInstance(duxTextView)) {
            C1CPL.LIZLLL((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), duxTextView);
        } else {
            duxTextView.setMinimumHeight((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        }
        duxTextView.setShadowLayer(duxTextView.getShadowRadius(), duxTextView.getShadowDx(), duxTextView.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060261));
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f0813fc), (Drawable) null, (Drawable) null, (Drawable) null);
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$58(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.zwl);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$59(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (SimpleDraweeView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.bdo);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.setImageResource(R.drawable.icon);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$60(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id.ru3);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTextSize(2, 14.0f);
        duxTextView.setShadowLayer(duxTextView.getShadowRadius(), duxTextView.getShadowDx(), duxTextView.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060261));
        duxTextView.setMaxWidth((int) TypedValue.applyDimension(1, 360.0f, resources.getDisplayMetrics()));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setMaxLines(1);
        duxTextView.setVisibility(8);
        duxTextView.setIncludeFontPadding(false);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$61(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.x3l);
        appCompatTextView.setVisibility(8);
        appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
        appCompatTextView.setImportantForAccessibility(1);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f06103a));
        appCompatTextView.setTypeface(Typeface.create("sans-serif-medium", 0));
        appCompatTextView.setTextSize(1, 12.0f);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$62(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.kst);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$63(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.i11);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$64(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.ulm);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f080cb3);
        linearLayout.setContentDescription(context.getResources().getString(R.string.__res_0x7f111fb8));
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        dmtTextView.setGravity(17);
        dmtTextView.setImportantForAccessibility(2);
        dmtTextView.setText(R.string.__res_0x7f111fb7);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f0616ee));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f0829f2), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams2);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    public static final View inflate$65(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView appCompatImageView = (ImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.upe);
        appCompatImageView.setImportantForAccessibility(2);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$66(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new AdHalfWebPageMaskLayer(context);
        }
        viewLIZ.setId(R.id.g);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$67(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._4oo_res_0x7f0ac6f7);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setGravity(17);
        dmtTextView.setShadowLayer(dmtTextView.getShadowRadius(), dmtTextView.getShadowDx(), dmtTextView.getShadowDy(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57C70900"));
        dmtTextView.setBackgroundResource(R.drawable.im_hotspot_feed_bg_trending_lable);
        dmtTextView.setShadowLayer(1.5f, dmtTextView.getShadowDx(), dmtTextView.getShadowDy(), dmtTextView.getShadowColor());
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setTextSize(1, 11.5f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$68(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.wu__res_0x7f0a9576);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$69(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id.bvo);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060187));
        dmtTextView.setVisibility(8);
        dmtTextView.setFontType("regular");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$7(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.cu5);
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        dmtTextView.setGravity(17);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        dmtTextView.setText(R.string.__res_0x7f1100d0);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        dmtTextView.setTextSize(2, 12.0f);
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f08068e), (Drawable) null, (Drawable) null, (Drawable) null);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$70(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.z2u);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$71(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.rql);
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        frameLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084947);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", frameLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setGravity(16);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setLines(1);
        dmtTextView.setText(R.string.__res_0x7f115fd7);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        dmtTextView.setTextSize(2, 13.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 44.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 22.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            frameLayout.addView(dmtTextView, layoutParams3);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0600f2));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 0.5f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((LinearLayout.LayoutParams) layoutParams4).gravity = 80;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.gravity = 80;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams4)) {
            ((DrawerLayout.LayoutParams) layoutParams4).gravity = 80;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams4);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$72(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout duxPopoverLayout = (LinearLayout) C2254381D5l.LIZ(context, "com.bytedance.dux.popover.DuxPopoverLayout", viewGroup);
        if (duxPopoverLayout == null) {
            duxPopoverLayout = new DuxPopoverLayout(context);
        }
        duxPopoverLayout.setId(R.id.t7x);
        duxPopoverLayout.setVisibility(8);
        duxPopoverLayout.setGravity(17);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", duxPopoverLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setId(R.id.t7y);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.white));
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        ViewGroup.LayoutParams layoutParamsLIZIZ = C1CPL.LIZIZ(duxPopoverLayout, -2, -2);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            duxPopoverLayout.addView(dmtTextView, layoutParamsLIZIZ);
        }
        C1CPL.LIZ(duxPopoverLayout);
        return duxPopoverLayout;
    }

    public static final View inflate$73(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id.u1f);
        dmtTextView.setGravity(17);
        dmtTextView.setVisibility(8);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900"));
        dmtTextView.setCompoundDrawablesWithIntrinsicBounds(context.getResources().getDrawable(R.drawable.__res_0x7f085075), (Drawable) null, (Drawable) null, (Drawable) null);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$74(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.xs__res_0x7f0a9b80);
        frameLayout.setVisibility(8);
        frameLayout.setPadding(frameLayout.getPaddingLeft(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()));
        frameLayout.setPadding((int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 9.0f, resources.getDisplayMetrics()), frameLayout.getPaddingBottom());
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", frameLayout);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.xs__res_0x7f0a9b7f);
        appCompatImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f113c5c));
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f084fb2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginStart((int) resources.getDimension(R.dimen.__res_0x7f070961));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) resources.getDimension(R.dimen.__res_0x7f070961));
        }
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            frameLayout.addView(appCompatImageView, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    public static final View inflate$75(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.yb6);
        appCompatTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0600b5));
        appCompatTextView.setGravity(1);
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.TextReverse3));
        appCompatTextView.setTextSize(2, 14.0f);
        appCompatTextView.setVisibility(8);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$76(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup relativeLayout = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        if (relativeLayout == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.oi5);
        relativeLayout.setPadding((int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), relativeLayout.getPaddingBottom());
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        relativeLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.sticker.prop.view.CollapsingTextView", relativeLayout);
        if (viewLIZ == null) {
            viewLIZ = new CollapsingTextView(context);
        }
        viewLIZ.setId(R.id.d5h);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f080f8d);
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingTop(), viewLIZ.getPaddingRight(), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), viewLIZ.getPaddingTop(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), viewLIZ.getPaddingTop(), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            relativeLayout.addView(viewLIZ, layoutParams2);
        }
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    public static final View inflate$77(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.b8_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$78(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id._4f7_res_0x7f0ac5a2);
        hSImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061cef));
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$8(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (TextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.o_9_res_0x7f0a65ef);
        dmtTextView.setSingleLine(true);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$80(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        viewLIZ.setId(R.id.td4);
        viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0812e3);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$81(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView remoteImageView = (ImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.RemoteImageView", viewGroup);
        if (remoteImageView == null) {
            remoteImageView = new RemoteImageView(context);
        }
        remoteImageView.setId(R.id.bfq);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.setVisibility(8);
        C1CPL.LIZ(remoteImageView);
        return remoteImageView;
    }

    public static final View inflate$82(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", viewGroup);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.rtj);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f08150d);
        appCompatImageView.setFocusable(false);
        appCompatImageView.setFocusableInTouchMode(false);
        appCompatImageView.setVisibility(8);
        C1CPL.LIZ(appCompatImageView);
        return appCompatImageView;
    }

    public static final View inflate$84(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FrameLayout(context);
        }
        viewLIZ.setId(R.id.h_z_res_0x7f0a3915);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$85(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) C2254381D5l.LIZ(context, "com.facebook.drawee.view.SimpleDraweeView", viewGroup);
        if (simpleDraweeView == null) {
            simpleDraweeView = new SimpleDraweeView(context);
        }
        simpleDraweeView.setId(R.id.vlb);
        simpleDraweeView.setContentDescription(context.getResources().getString(R.string.__res_0x7f111fb7));
        simpleDraweeView.setImageResource(R.drawable.__res_0x7f080a3f);
        simpleDraweeView.setVisibility(8);
        C1CR9 c1cr9 = new C1CR9();
        c1cr9.LIZLLL("app:actualImageScaleType", new C2234371CQm("centerCrop"), simpleDraweeView);
        c1cr9.LIZJ(simpleDraweeView);
        C1CPL.LIZ(simpleDraweeView);
        return simpleDraweeView;
    }

    public static final View inflate$86(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setId(R.id.uqd);
        appCompatTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f061c0f));
        appCompatTextView.setVisibility(8);
        appCompatTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    public static final View inflate$89(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.v11);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$9(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.view.IMStubView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new IMStubView(context);
        }
        viewLIZ.setId(R.id.te5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$90(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id.sdh);
        dmtTextView.setBackgroundResource(R.drawable.im_bg_system_msg);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxWidth((int) TypedValue.applyDimension(1, 255.0f, resources.getDisplayMetrics()));
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), (int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), (int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060198));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(0));
        dmtTextView.setVisibility(8);
        dmtTextView.setFontType("regular");
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$91(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.rsl);
        dmtTextView.setText(R.string.__res_0x7f116008);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setTextSize(2, 11.0f);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setGravity(17);
        dmtTextView.setVisibility(8);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084944);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$92(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DmtTextView(context);
        }
        viewLIZ.setId(R.id.uwq);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$93(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.mate.add.MateButton", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MateButton(context);
        }
        viewLIZ.setId(R.id._5k_res_0x7f0a0543);
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingRight(), (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$94(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView duxImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.bytedance.dux.image.DuxImageView", viewGroup);
        if (duxImageView == null) {
            duxImageView = new DuxImageView(context);
        }
        duxImageView.setId(R.id.y1n);
        duxImageView.setVisibility(8);
        duxImageView.setBackgroundResource(R.drawable.__res_0x7f08524b);
        C1CPL.LIZ(duxImageView);
        return duxImageView;
    }

    public static final View inflate$95(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.zii);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setGravity(17);
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setTextSize(1, 11.0f);
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$97(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView hSImageView = (ImageView) C2254381D5l.LIZ(context, "com.bytedance.android.live.core.widget.HSImageView", viewGroup);
        if (hSImageView == null) {
            hSImageView = new HSImageView(context);
        }
        hSImageView.setId(R.id.qkp);
        hSImageView.setVisibility(8);
        C1CPL.LIZ(hSImageView);
        return hSImageView;
    }

    public static final View inflate$98(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        RelativeLayout relativeLayout = (RelativeLayout) C2254381D5l.LIZ(context, "android.widget.RelativeLayout", viewGroup);
        if (relativeLayout == null) {
            relativeLayout = new RelativeLayout(context);
        }
        relativeLayout.setId(R.id.pvr);
        relativeLayout.setGravity(8388613);
        relativeLayout.setVisibility(8);
        C1CPL.LIZ(relativeLayout);
        return relativeLayout;
    }

    public static final View inflate$99(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AppCompatTextView appCompatTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatTextView", viewGroup);
        if (appCompatTextView == null) {
            appCompatTextView = new AppCompatTextView(context);
        }
        appCompatTextView.setId(R.id.iia);
        appCompatTextView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        appCompatTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ff00"));
        appCompatTextView.setVisibility(8);
        appCompatTextView.setTextSize(2, 16.0f);
        C1CPL.LIZ(appCompatTextView);
        return appCompatTextView;
    }

    @Override // X.InterfaceC818170VwS
    public final View inflate(Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        switch (this.$t) {
            case 0:
                return inflate$0(this, context, viewGroup, z, layoutParams);
            case 1:
                return inflate$1(this, context, viewGroup, z, layoutParams);
            case 2:
                return inflate$2(this, context, viewGroup, z, layoutParams);
            case 3:
                return inflate$3(this, context, viewGroup, z, layoutParams);
            case 4:
                return inflate$4(this, context, viewGroup, z, layoutParams);
            case 5:
                return inflate$5(this, context, viewGroup, z, layoutParams);
            case 6:
                return inflate$6(this, context, viewGroup, z, layoutParams);
            case 7:
                return inflate$7(this, context, viewGroup, z, layoutParams);
            case 8:
                return inflate$8(this, context, viewGroup, z, layoutParams);
            case 9:
                return inflate$9(this, context, viewGroup, z, layoutParams);
            case 10:
                return inflate$10(this, context, viewGroup, z, layoutParams);
            case 11:
                return inflate$11(this, context, viewGroup, z, layoutParams);
            case 12:
                return inflate$12(this, context, viewGroup, z, layoutParams);
            case 13:
                return inflate$13(this, context, viewGroup, z, layoutParams);
            case 14:
                return inflate$14(this, context, viewGroup, z, layoutParams);
            case 15:
                return inflate$15(this, context, viewGroup, z, layoutParams);
            case 16:
                return inflate$16(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return inflate$17(this, context, viewGroup, z, layoutParams);
            case 18:
                return inflate$18(this, context, viewGroup, z, layoutParams);
            case 19:
                return inflate$19(this, context, viewGroup, z, layoutParams);
            case 20:
                return inflate$20(this, context, viewGroup, z, layoutParams);
            case 21:
                return inflate$21(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return inflate$22(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return inflate$23(this, context, viewGroup, z, layoutParams);
            case 24:
                return inflate$24(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return inflate$25(this, context, viewGroup, z, layoutParams);
            case 26:
                return inflate$26(this, context, viewGroup, z, layoutParams);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return inflate$27(this, context, viewGroup, z, layoutParams);
            case 28:
                return inflate$28(this, context, viewGroup, z, layoutParams);
            case 29:
                return inflate$29(this, context, viewGroup, z, layoutParams);
            case 30:
                return inflate$30(this, context, viewGroup, z, layoutParams);
            case 31:
                return inflate$31(this, context, viewGroup, z, layoutParams);
            case 32:
                return inflate$32(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return inflate$33(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return inflate$34(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return inflate$35(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return inflate$36(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return inflate$37(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return inflate$38(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return inflate$39(this, context, viewGroup, z, layoutParams);
            case 40:
                return inflate$40(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return inflate$41(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return inflate$42(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return inflate$43(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return inflate$44(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return inflate$45(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return inflate$46(this, context, viewGroup, z, layoutParams);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return inflate$47(this, context, viewGroup, z, layoutParams);
            case 48:
                return inflate$48(this, context, viewGroup, z, layoutParams);
            case 49:
                return inflate$49(this, context, viewGroup, z, layoutParams);
            case 50:
                return inflate$50(this, context, viewGroup, z, layoutParams);
            case 51:
                return inflate$51(this, context, viewGroup, z, layoutParams);
            case 52:
                return inflate$52(this, context, viewGroup, z, layoutParams);
            case 53:
                return inflate$53(this, context, viewGroup, z, layoutParams);
            case 54:
                return inflate$54(this, context, viewGroup, z, layoutParams);
            case 55:
                return inflate$55(this, context, viewGroup, z, layoutParams);
            case 56:
                return inflate$56(this, context, viewGroup, z, layoutParams);
            case 57:
                return inflate$57(this, context, viewGroup, z, layoutParams);
            case 58:
                return inflate$58(this, context, viewGroup, z, layoutParams);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return inflate$59(this, context, viewGroup, z, layoutParams);
            case 60:
                return inflate$60(this, context, viewGroup, z, layoutParams);
            case 61:
                return inflate$61(this, context, viewGroup, z, layoutParams);
            case BaseNotice.CREATOR /* 62 */:
                return inflate$62(this, context, viewGroup, z, layoutParams);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return inflate$63(this, context, viewGroup, z, layoutParams);
            case 64:
                return inflate$64(this, context, viewGroup, z, layoutParams);
            case 65:
                return inflate$65(this, context, viewGroup, z, layoutParams);
            case 66:
                return inflate$66(this, context, viewGroup, z, layoutParams);
            case 67:
                return inflate$67(this, context, viewGroup, z, layoutParams);
            case 68:
                return inflate$68(this, context, viewGroup, z, layoutParams);
            case 69:
                return inflate$69(this, context, viewGroup, z, layoutParams);
            case 70:
                return inflate$70(this, context, viewGroup, z, layoutParams);
            case 71:
                return inflate$71(this, context, viewGroup, z, layoutParams);
            case 72:
                return inflate$72(this, context, viewGroup, z, layoutParams);
            case 73:
                return inflate$73(this, context, viewGroup, z, layoutParams);
            case 74:
                return inflate$74(this, context, viewGroup, z, layoutParams);
            case 75:
                return inflate$75(this, context, viewGroup, z, layoutParams);
            case 76:
                return inflate$76(this, context, viewGroup, z, layoutParams);
            case 77:
                return inflate$77(this, context, viewGroup, z, layoutParams);
            case 78:
                return inflate$78(this, context, viewGroup, z, layoutParams);
            case 79:
                return inflate$79(this, context, viewGroup, z, layoutParams);
            case 80:
                return inflate$80(this, context, viewGroup, z, layoutParams);
            case 81:
                return inflate$81(this, context, viewGroup, z, layoutParams);
            case 82:
                return inflate$82(this, context, viewGroup, z, layoutParams);
            case 83:
                return inflate$83(this, context, viewGroup, z, layoutParams);
            case 84:
                return inflate$84(this, context, viewGroup, z, layoutParams);
            case 85:
                return inflate$85(this, context, viewGroup, z, layoutParams);
            case 86:
                return inflate$86(this, context, viewGroup, z, layoutParams);
            case 87:
                return inflate$87(this, context, viewGroup, z, layoutParams);
            case 88:
                return inflate$88(this, context, viewGroup, z, layoutParams);
            case 89:
                return inflate$89(this, context, viewGroup, z, layoutParams);
            case 90:
                return inflate$90(this, context, viewGroup, z, layoutParams);
            case 91:
                return inflate$91(this, context, viewGroup, z, layoutParams);
            case 92:
                return inflate$92(this, context, viewGroup, z, layoutParams);
            case 93:
                return inflate$93(this, context, viewGroup, z, layoutParams);
            case 94:
                return inflate$94(this, context, viewGroup, z, layoutParams);
            case 95:
                return inflate$95(this, context, viewGroup, z, layoutParams);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return inflate$96(this, context, viewGroup, z, layoutParams);
            case 97:
                return inflate$97(this, context, viewGroup, z, layoutParams);
            case 98:
                return inflate$98(this, context, viewGroup, z, layoutParams);
            case 99:
                return inflate$99(this, context, viewGroup, z, layoutParams);
            case 100:
                return inflate$100(this, context, viewGroup, z, layoutParams);
            case 101:
                return inflate$101(this, context, viewGroup, z, layoutParams);
            case 102:
                return inflate$102(this, context, viewGroup, z, layoutParams);
            case 103:
                return inflate$103(this, context, viewGroup, z, layoutParams);
            case 104:
                return inflate$104(this, context, viewGroup, z, layoutParams);
            case 105:
                return inflate$105(this, context, viewGroup, z, layoutParams);
            case 106:
                return inflate$106(this, context, viewGroup, z, layoutParams);
            case 107:
                return inflate$107(this, context, viewGroup, z, layoutParams);
            case 108:
                return inflate$108(this, context, viewGroup, z, layoutParams);
            case 109:
                return inflate$109(this, context, viewGroup, z, layoutParams);
            case 110:
                return inflate$110(this, context, viewGroup, z, layoutParams);
            case 111:
                return inflate$111(this, context, viewGroup, z, layoutParams);
            case 112:
                return inflate$112(this, context, viewGroup, z, layoutParams);
            case 113:
                return inflate$113(this, context, viewGroup, z, layoutParams);
            case 114:
                return inflate$114(this, context, viewGroup, z, layoutParams);
            case 115:
                return inflate$115(this, context, viewGroup, z, layoutParams);
            case 116:
                return inflate$116(this, context, viewGroup, z, layoutParams);
            case 117:
                return inflate$117(this, context, viewGroup, z, layoutParams);
            case 118:
                return inflate$118(this, context, viewGroup, z, layoutParams);
            case 119:
                return inflate$119(this, context, viewGroup, z, layoutParams);
            case 120:
                return inflate$120(this, context, viewGroup, z, layoutParams);
            case BuildConfig.VERSION_CODE /* 121 */:
                return inflate$121(this, context, viewGroup, z, layoutParams);
            case 122:
                return inflate$122(this, context, viewGroup, z, layoutParams);
            case 123:
                return inflate$123(this, context, viewGroup, z, layoutParams);
            case 124:
                return inflate$124(this, context, viewGroup, z, layoutParams);
            case 125:
                return inflate$125(this, context, viewGroup, z, layoutParams);
            case 126:
                return inflate$126(this, context, viewGroup, z, layoutParams);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return inflate$127(this, context, viewGroup, z, layoutParams);
            case 128:
                return inflate$128(this, context, viewGroup, z, layoutParams);
            case 129:
                return inflate$129(this, context, viewGroup, z, layoutParams);
            case 130:
                return inflate$130(this, context, viewGroup, z, layoutParams);
            case 131:
                return inflate$131(this, context, viewGroup, z, layoutParams);
            case 132:
                return inflate$132(this, context, viewGroup, z, layoutParams);
            case 133:
                return inflate$133(this, context, viewGroup, z, layoutParams);
            case 134:
                return inflate$134(this, context, viewGroup, z, layoutParams);
            case 135:
                return inflate$135(this, context, viewGroup, z, layoutParams);
            case 136:
                return inflate$136(this, context, viewGroup, z, layoutParams);
            case 137:
                return inflate$137(this, context, viewGroup, z, layoutParams);
            case 138:
                return inflate$138(this, context, viewGroup, z, layoutParams);
            case 139:
                return inflate$139(this, context, viewGroup, z, layoutParams);
            case 140:
                return inflate$140(this, context, viewGroup, z, layoutParams);
            case 141:
                return inflate$141(this, context, viewGroup, z, layoutParams);
            case 142:
                return inflate$142(this, context, viewGroup, z, layoutParams);
            case 143:
                return inflate$143(this, context, viewGroup, z, layoutParams);
            case 144:
                return inflate$144(this, context, viewGroup, z, layoutParams);
            case 145:
                return inflate$145(this, context, viewGroup, z, layoutParams);
            case 146:
                return inflate$146(this, context, viewGroup, z, layoutParams);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return inflate$147(this, context, viewGroup, z, layoutParams);
            case 148:
                return inflate$148(this, context, viewGroup, z, layoutParams);
            case 149:
                return inflate$149(this, context, viewGroup, z, layoutParams);
            case 150:
                return inflate$150(this, context, viewGroup, z, layoutParams);
            case 151:
                return inflate$151(this, context, viewGroup, z, layoutParams);
            case 152:
                return inflate$152(this, context, viewGroup, z, layoutParams);
            case 153:
                return inflate$153(this, context, viewGroup, z, layoutParams);
            case 154:
                return inflate$154(this, context, viewGroup, z, layoutParams);
            case 155:
                return inflate$155(this, context, viewGroup, z, layoutParams);
            case 156:
                return inflate$156(this, context, viewGroup, z, layoutParams);
            case 157:
                return inflate$157(this, context, viewGroup, z, layoutParams);
            case 158:
                return inflate$158(this, context, viewGroup, z, layoutParams);
            case 159:
                return inflate$159(this, context, viewGroup, z, layoutParams);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return inflate$160(this, context, viewGroup, z, layoutParams);
            case 161:
                return inflate$161(this, context, viewGroup, z, layoutParams);
            case 162:
                return inflate$162(this, context, viewGroup, z, layoutParams);
            case 163:
                return inflate$163(this, context, viewGroup, z, layoutParams);
            case 164:
                return inflate$164(this, context, viewGroup, z, layoutParams);
            case 165:
                return inflate$165(this, context, viewGroup, z, layoutParams);
            case 166:
                return inflate$166(this, context, viewGroup, z, layoutParams);
            case 167:
                return inflate$167(this, context, viewGroup, z, layoutParams);
            case 168:
                return inflate$168(this, context, viewGroup, z, layoutParams);
            case 169:
                return inflate$169(this, context, viewGroup, z, layoutParams);
            case 170:
                return inflate$170(this, context, viewGroup, z, layoutParams);
            case 171:
                return inflate$171(this, context, viewGroup, z, layoutParams);
            case 172:
                return inflate$172(this, context, viewGroup, z, layoutParams);
            case 173:
                return inflate$173(this, context, viewGroup, z, layoutParams);
            case 174:
                return inflate$174(this, context, viewGroup, z, layoutParams);
            case 175:
                return inflate$175(this, context, viewGroup, z, layoutParams);
            case 176:
                return inflate$176(this, context, viewGroup, z, layoutParams);
            case 177:
                return inflate$177(this, context, viewGroup, z, layoutParams);
            case 178:
                return inflate$178(this, context, viewGroup, z, layoutParams);
            case 179:
                return inflate$179(this, context, viewGroup, z, layoutParams);
            case 180:
                return inflate$180(this, context, viewGroup, z, layoutParams);
            case 181:
                return inflate$181(this, context, viewGroup, z, layoutParams);
            case 182:
                return inflate$182(this, context, viewGroup, z, layoutParams);
            case 183:
                return inflate$183(this, context, viewGroup, z, layoutParams);
            case 184:
                return inflate$184(this, context, viewGroup, z, layoutParams);
            case 185:
                return inflate$185(this, context, viewGroup, z, layoutParams);
            case 186:
                return inflate$186(this, context, viewGroup, z, layoutParams);
            case 187:
                return inflate$187(this, context, viewGroup, z, layoutParams);
            case 188:
                return inflate$188(this, context, viewGroup, z, layoutParams);
            case 189:
                return inflate$189(this, context, viewGroup, z, layoutParams);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return inflate$190(this, context, viewGroup, z, layoutParams);
            case 191:
                return inflate$191(this, context, viewGroup, z, layoutParams);
            case 192:
                return inflate$192(this, context, viewGroup, z, layoutParams);
            case 193:
                return inflate$193(this, context, viewGroup, z, layoutParams);
            case 194:
                return inflate$194(this, context, viewGroup, z, layoutParams);
            case 195:
                return inflate$195(this, context, viewGroup, z, layoutParams);
            case 196:
                return inflate$196(this, context, viewGroup, z, layoutParams);
            case 197:
                return inflate$197(this, context, viewGroup, z, layoutParams);
            case 198:
                return inflate$198(this, context, viewGroup, z, layoutParams);
            case 199:
                return inflate$199(this, context, viewGroup, z, layoutParams);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return inflate$200(this, context, viewGroup, z, layoutParams);
            case 201:
                return inflate$201(this, context, viewGroup, z, layoutParams);
            case 202:
                return inflate$202(this, context, viewGroup, z, layoutParams);
            case 203:
                return inflate$203(this, context, viewGroup, z, layoutParams);
            case 204:
                return inflate$204(this, context, viewGroup, z, layoutParams);
            case 205:
                return inflate$205(this, context, viewGroup, z, layoutParams);
            case 206:
                return inflate$206(this, context, viewGroup, z, layoutParams);
            case 207:
                return inflate$207(this, context, viewGroup, z, layoutParams);
            case 208:
                return inflate$208(this, context, viewGroup, z, layoutParams);
            case 209:
                return inflate$209(this, context, viewGroup, z, layoutParams);
            case 210:
                return inflate$210(this, context, viewGroup, z, layoutParams);
            case 211:
                return inflate$211(this, context, viewGroup, z, layoutParams);
            case 212:
                return inflate$212(this, context, viewGroup, z, layoutParams);
            case 213:
                return inflate$213(this, context, viewGroup, z, layoutParams);
            case 214:
                return inflate$214(this, context, viewGroup, z, layoutParams);
            case 215:
                return inflate$215(this, context, viewGroup, z, layoutParams);
            case 216:
                return inflate$216(this, context, viewGroup, z, layoutParams);
            case 217:
                return inflate$217(this, context, viewGroup, z, layoutParams);
            case 218:
                return inflate$218(this, context, viewGroup, z, layoutParams);
            case 219:
                return inflate$219(this, context, viewGroup, z, layoutParams);
            case 220:
                return inflate$220(this, context, viewGroup, z, layoutParams);
            case 221:
                return inflate$221(this, context, viewGroup, z, layoutParams);
            case 222:
                return inflate$222(this, context, viewGroup, z, layoutParams);
            case 223:
                return inflate$223(this, context, viewGroup, z, layoutParams);
            case 224:
                return inflate$224(this, context, viewGroup, z, layoutParams);
            case 225:
                return inflate$225(this, context, viewGroup, z, layoutParams);
            case 226:
                return inflate$226(this, context, viewGroup, z, layoutParams);
            case 227:
                return inflate$227(this, context, viewGroup, z, layoutParams);
            case 228:
                return inflate$228(this, context, viewGroup, z, layoutParams);
            case 229:
                return inflate$229(this, context, viewGroup, z, layoutParams);
            case 230:
                return inflate$230(this, context, viewGroup, z, layoutParams);
            case 231:
                return inflate$231(this, context, viewGroup, z, layoutParams);
            case 232:
                return inflate$232(this, context, viewGroup, z, layoutParams);
            case 233:
                return inflate$233(this, context, viewGroup, z, layoutParams);
            case 234:
                return inflate$234(this, context, viewGroup, z, layoutParams);
            case 235:
                return inflate$235(this, context, viewGroup, z, layoutParams);
            case 236:
                return inflate$236(this, context, viewGroup, z, layoutParams);
            case 237:
                return inflate$237(this, context, viewGroup, z, layoutParams);
            case 238:
                return inflate$238(this, context, viewGroup, z, layoutParams);
            case 239:
                return inflate$239(this, context, viewGroup, z, layoutParams);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return inflate$240(this, context, viewGroup, z, layoutParams);
            case 241:
                return inflate$241(this, context, viewGroup, z, layoutParams);
            case 242:
                return inflate$242(this, context, viewGroup, z, layoutParams);
            case 243:
                return inflate$243(this, context, viewGroup, z, layoutParams);
            case 244:
                return inflate$244(this, context, viewGroup, z, layoutParams);
            case 245:
                return inflate$245(this, context, viewGroup, z, layoutParams);
            case 246:
                return inflate$246(this, context, viewGroup, z, layoutParams);
            case 247:
                return inflate$247(this, context, viewGroup, z, layoutParams);
            case 248:
                return inflate$248(this, context, viewGroup, z, layoutParams);
            case 249:
                return inflate$249(this, context, viewGroup, z, layoutParams);
            case 250:
                return inflate$250(this, context, viewGroup, z, layoutParams);
            case 251:
                return inflate$251(this, context, viewGroup, z, layoutParams);
            case 252:
                return inflate$252(this, context, viewGroup, z, layoutParams);
            case 253:
                return inflate$253(this, context, viewGroup, z, layoutParams);
            case 254:
                return inflate$254(this, context, viewGroup, z, layoutParams);
            case 255:
                return inflate$255(this, context, viewGroup, z, layoutParams);
            case 256:
                return inflate$256(this, context, viewGroup, z, layoutParams);
            case 257:
                return inflate$257(this, context, viewGroup, z, layoutParams);
            case 258:
                return inflate$258(this, context, viewGroup, z, layoutParams);
            case 259:
                return inflate$259(this, context, viewGroup, z, layoutParams);
            case 260:
                return inflate$260(this, context, viewGroup, z, layoutParams);
            case 261:
                return inflate$261(this, context, viewGroup, z, layoutParams);
            case 262:
                return inflate$262(this, context, viewGroup, z, layoutParams);
            case 263:
                return inflate$263(this, context, viewGroup, z, layoutParams);
            case 264:
                return inflate$264(this, context, viewGroup, z, layoutParams);
            case 265:
                return inflate$265(this, context, viewGroup, z, layoutParams);
            case 266:
                return inflate$266(this, context, viewGroup, z, layoutParams);
            case 267:
                return inflate$267(this, context, viewGroup, z, layoutParams);
            case 268:
                return inflate$268(this, context, viewGroup, z, layoutParams);
            case 269:
                return inflate$269(this, context, viewGroup, z, layoutParams);
            case 270:
                return inflate$270(this, context, viewGroup, z, layoutParams);
            case 271:
                return inflate$271(this, context, viewGroup, z, layoutParams);
            case 272:
                return inflate$272(this, context, viewGroup, z, layoutParams);
            case 273:
                return inflate$273(this, context, viewGroup, z, layoutParams);
            case 274:
                return inflate$274(this, context, viewGroup, z, layoutParams);
            case 275:
                return inflate$275(this, context, viewGroup, z, layoutParams);
            case 276:
                return inflate$276(this, context, viewGroup, z, layoutParams);
            case 277:
                return inflate$277(this, context, viewGroup, z, layoutParams);
            case 278:
                return inflate$278(this, context, viewGroup, z, layoutParams);
            case 279:
                return inflate$279(this, context, viewGroup, z, layoutParams);
            case 280:
                return inflate$280(this, context, viewGroup, z, layoutParams);
            case 281:
                return inflate$281(this, context, viewGroup, z, layoutParams);
            case 282:
                return inflate$282(this, context, viewGroup, z, layoutParams);
            case 283:
                return inflate$283(this, context, viewGroup, z, layoutParams);
            case 284:
                return inflate$284(this, context, viewGroup, z, layoutParams);
            case 285:
                return inflate$285(this, context, viewGroup, z, layoutParams);
            case 286:
                return inflate$286(this, context, viewGroup, z, layoutParams);
            case 287:
                return inflate$287(this, context, viewGroup, z, layoutParams);
            case 288:
                return inflate$288(this, context, viewGroup, z, layoutParams);
            case 289:
                return inflate$289(this, context, viewGroup, z, layoutParams);
            case 290:
                return inflate$290(this, context, viewGroup, z, layoutParams);
            case 291:
                return inflate$291(this, context, viewGroup, z, layoutParams);
            case 292:
                return inflate$292(this, context, viewGroup, z, layoutParams);
            case 293:
                return inflate$293(this, context, viewGroup, z, layoutParams);
            case 294:
                return inflate$294(this, context, viewGroup, z, layoutParams);
            case 295:
                return inflate$295(this, context, viewGroup, z, layoutParams);
            case 296:
                return inflate$296(this, context, viewGroup, z, layoutParams);
            case 297:
                return inflate$297(this, context, viewGroup, z, layoutParams);
            case 298:
                return inflate$298(this, context, viewGroup, z, layoutParams);
            case 299:
                return inflate$299(this, context, viewGroup, z, layoutParams);
            case 300:
                return inflate$300(this, context, viewGroup, z, layoutParams);
            case 301:
                return inflate$301(this, context, viewGroup, z, layoutParams);
            case 302:
                return inflate$302(this, context, viewGroup, z, layoutParams);
            case 303:
                return inflate$303(this, context, viewGroup, z, layoutParams);
            case 304:
                return inflate$304(this, context, viewGroup, z, layoutParams);
            case 305:
                return inflate$305(this, context, viewGroup, z, layoutParams);
            case 306:
                return inflate$306(this, context, viewGroup, z, layoutParams);
            case 307:
                return inflate$307(this, context, viewGroup, z, layoutParams);
            case 308:
                return inflate$308(this, context, viewGroup, z, layoutParams);
            case 309:
                return inflate$309(this, context, viewGroup, z, layoutParams);
            case 310:
                return inflate$310(this, context, viewGroup, z, layoutParams);
            case 311:
                return inflate$311(this, context, viewGroup, z, layoutParams);
            case 312:
                return inflate$312(this, context, viewGroup, z, layoutParams);
            case 313:
                return inflate$313(this, context, viewGroup, z, layoutParams);
            case 314:
                return inflate$314(this, context, viewGroup, z, layoutParams);
            case 315:
                return inflate$315(this, context, viewGroup, z, layoutParams);
            case 316:
                return inflate$316(this, context, viewGroup, z, layoutParams);
            case 317:
                return inflate$317(this, context, viewGroup, z, layoutParams);
            case 318:
                return inflate$318(this, context, viewGroup, z, layoutParams);
            case 319:
                return inflate$319(this, context, viewGroup, z, layoutParams);
            case 320:
                return inflate$320(this, context, viewGroup, z, layoutParams);
            case 321:
                return inflate$321(this, context, viewGroup, z, layoutParams);
            case 322:
                return inflate$322(this, context, viewGroup, z, layoutParams);
            case 323:
                return inflate$323(this, context, viewGroup, z, layoutParams);
            case 324:
                return inflate$324(this, context, viewGroup, z, layoutParams);
            case 325:
                return inflate$325(this, context, viewGroup, z, layoutParams);
            case 326:
                return inflate$326(this, context, viewGroup, z, layoutParams);
            case 327:
                return inflate$327(this, context, viewGroup, z, layoutParams);
            case 328:
                return inflate$328(this, context, viewGroup, z, layoutParams);
            case 329:
                return inflate$329(this, context, viewGroup, z, layoutParams);
            case 330:
                return inflate$330(this, context, viewGroup, z, layoutParams);
            case 331:
                return inflate$331(this, context, viewGroup, z, layoutParams);
            case 332:
                return inflate$332(this, context, viewGroup, z, layoutParams);
            case 333:
                return inflate$333(this, context, viewGroup, z, layoutParams);
            case 334:
                return inflate$334(this, context, viewGroup, z, layoutParams);
            case 335:
                return inflate$335(this, context, viewGroup, z, layoutParams);
            case 336:
                return inflate$336(this, context, viewGroup, z, layoutParams);
            case 337:
                return inflate$337(this, context, viewGroup, z, layoutParams);
            case 338:
                return inflate$338(this, context, viewGroup, z, layoutParams);
            case 339:
                return inflate$339(this, context, viewGroup, z, layoutParams);
            case 340:
                return inflate$340(this, context, viewGroup, z, layoutParams);
            case 341:
                return inflate$341(this, context, viewGroup, z, layoutParams);
            case 342:
                return inflate$342(this, context, viewGroup, z, layoutParams);
            case 343:
                return inflate$343(this, context, viewGroup, z, layoutParams);
            case 344:
                return inflate$344(this, context, viewGroup, z, layoutParams);
            case 345:
                return inflate$345(this, context, viewGroup, z, layoutParams);
            case 346:
                return inflate$346(this, context, viewGroup, z, layoutParams);
            case 347:
                return inflate$347(this, context, viewGroup, z, layoutParams);
            case 348:
                return inflate$348(this, context, viewGroup, z, layoutParams);
            case 349:
                return inflate$349(this, context, viewGroup, z, layoutParams);
            case 350:
                return inflate$350(this, context, viewGroup, z, layoutParams);
            case 351:
                return inflate$351(this, context, viewGroup, z, layoutParams);
            case 352:
                return inflate$352(this, context, viewGroup, z, layoutParams);
            case 353:
                return inflate$353(this, context, viewGroup, z, layoutParams);
            case 354:
                return inflate$354(this, context, viewGroup, z, layoutParams);
            case 355:
                return inflate$355(this, context, viewGroup, z, layoutParams);
            case 356:
                return inflate$356(this, context, viewGroup, z, layoutParams);
            case 357:
                return inflate$357(this, context, viewGroup, z, layoutParams);
            case 358:
                return inflate$358(this, context, viewGroup, z, layoutParams);
            case 359:
                return inflate$359(this, context, viewGroup, z, layoutParams);
            case 360:
                return inflate$360(this, context, viewGroup, z, layoutParams);
            case 361:
                return inflate$361(this, context, viewGroup, z, layoutParams);
            case 362:
                return inflate$362(this, context, viewGroup, z, layoutParams);
            case 363:
                return inflate$363(this, context, viewGroup, z, layoutParams);
            case 364:
                return inflate$364(this, context, viewGroup, z, layoutParams);
            case 365:
                return inflate$365(this, context, viewGroup, z, layoutParams);
            case 366:
                return inflate$366(this, context, viewGroup, z, layoutParams);
            case 367:
                return inflate$367(this, context, viewGroup, z, layoutParams);
            case 368:
                return inflate$368(this, context, viewGroup, z, layoutParams);
            case 369:
                return inflate$369(this, context, viewGroup, z, layoutParams);
            case 370:
                return inflate$370(this, context, viewGroup, z, layoutParams);
            case 371:
                return inflate$371(this, context, viewGroup, z, layoutParams);
            case 372:
                return inflate$372(this, context, viewGroup, z, layoutParams);
            case 373:
                return inflate$373(this, context, viewGroup, z, layoutParams);
            case 374:
                return inflate$374(this, context, viewGroup, z, layoutParams);
            case 375:
                return inflate$375(this, context, viewGroup, z, layoutParams);
            case 376:
                return inflate$376(this, context, viewGroup, z, layoutParams);
            case 377:
                return inflate$377(this, context, viewGroup, z, layoutParams);
            case 378:
                return inflate$378(this, context, viewGroup, z, layoutParams);
            case 379:
                return inflate$379(this, context, viewGroup, z, layoutParams);
            case 380:
                return inflate$380(this, context, viewGroup, z, layoutParams);
            case 381:
                return inflate$381(this, context, viewGroup, z, layoutParams);
            case 382:
                return inflate$382(this, context, viewGroup, z, layoutParams);
            case 383:
                return inflate$383(this, context, viewGroup, z, layoutParams);
            case 384:
                return inflate$384(this, context, viewGroup, z, layoutParams);
            case 385:
                return inflate$385(this, context, viewGroup, z, layoutParams);
            case 386:
                return inflate$386(this, context, viewGroup, z, layoutParams);
            case 387:
                return inflate$387(this, context, viewGroup, z, layoutParams);
            case 388:
                return inflate$388(this, context, viewGroup, z, layoutParams);
            case 389:
                return inflate$389(this, context, viewGroup, z, layoutParams);
            case 390:
                return inflate$390(this, context, viewGroup, z, layoutParams);
            case 391:
                return inflate$391(this, context, viewGroup, z, layoutParams);
            case 392:
                return inflate$392(this, context, viewGroup, z, layoutParams);
            case 393:
                return inflate$393(this, context, viewGroup, z, layoutParams);
            case 394:
                return inflate$394(this, context, viewGroup, z, layoutParams);
            case 395:
                return inflate$395(this, context, viewGroup, z, layoutParams);
            case 396:
                return inflate$396(this, context, viewGroup, z, layoutParams);
            case 397:
                return inflate$397(this, context, viewGroup, z, layoutParams);
            case 398:
                return inflate$398(this, context, viewGroup, z, layoutParams);
            case 399:
                return inflate$399(this, context, viewGroup, z, layoutParams);
            case 400:
                return inflate$400(this, context, viewGroup, z, layoutParams);
            case 401:
                return inflate$401(this, context, viewGroup, z, layoutParams);
            case 402:
                return inflate$402(this, context, viewGroup, z, layoutParams);
            case 403:
                return inflate$403(this, context, viewGroup, z, layoutParams);
            case 404:
                return inflate$404(this, context, viewGroup, z, layoutParams);
            case 405:
                return inflate$405(this, context, viewGroup, z, layoutParams);
            case 406:
                return inflate$406(this, context, viewGroup, z, layoutParams);
            case 407:
                return inflate$407(this, context, viewGroup, z, layoutParams);
            case 408:
                return inflate$408(this, context, viewGroup, z, layoutParams);
            case 409:
                return inflate$409(this, context, viewGroup, z, layoutParams);
            case 410:
                return inflate$410(this, context, viewGroup, z, layoutParams);
            case 411:
                return inflate$411(this, context, viewGroup, z, layoutParams);
            case 412:
                return inflate$412(this, context, viewGroup, z, layoutParams);
            case 413:
                return inflate$413(this, context, viewGroup, z, layoutParams);
            case 414:
                return inflate$414(this, context, viewGroup, z, layoutParams);
            case 415:
                return inflate$415(this, context, viewGroup, z, layoutParams);
            case 416:
                return inflate$416(this, context, viewGroup, z, layoutParams);
            case 417:
                return inflate$417(this, context, viewGroup, z, layoutParams);
            case 418:
                return inflate$418(this, context, viewGroup, z, layoutParams);
            case 419:
                return inflate$419(this, context, viewGroup, z, layoutParams);
            case 420:
                return inflate$420(this, context, viewGroup, z, layoutParams);
            case 421:
                return inflate$421(this, context, viewGroup, z, layoutParams);
            case 422:
                return inflate$422(this, context, viewGroup, z, layoutParams);
            case 423:
                return inflate$423(this, context, viewGroup, z, layoutParams);
            case 424:
                return inflate$424(this, context, viewGroup, z, layoutParams);
            case 425:
                return inflate$425(this, context, viewGroup, z, layoutParams);
            case 426:
                return inflate$426(this, context, viewGroup, z, layoutParams);
            case 427:
                return inflate$427(this, context, viewGroup, z, layoutParams);
            case 428:
                return inflate$428(this, context, viewGroup, z, layoutParams);
            case 429:
                return inflate$429(this, context, viewGroup, z, layoutParams);
            case 430:
                return inflate$430(this, context, viewGroup, z, layoutParams);
            case 431:
                return inflate$431(this, context, viewGroup, z, layoutParams);
            case 432:
                return inflate$432(this, context, viewGroup, z, layoutParams);
            case 433:
                return inflate$433(this, context, viewGroup, z, layoutParams);
            case 434:
                return inflate$434(this, context, viewGroup, z, layoutParams);
            case 435:
                return inflate$435(this, context, viewGroup, z, layoutParams);
            case 436:
                return inflate$436(this, context, viewGroup, z, layoutParams);
            case 437:
                return inflate$437(this, context, viewGroup, z, layoutParams);
            case 438:
                return inflate$438(this, context, viewGroup, z, layoutParams);
            case 439:
                return inflate$439(this, context, viewGroup, z, layoutParams);
            case 440:
                return inflate$440(this, context, viewGroup, z, layoutParams);
            case 441:
                return inflate$441(this, context, viewGroup, z, layoutParams);
            case 442:
                return inflate$442(this, context, viewGroup, z, layoutParams);
            case 443:
                return inflate$443(this, context, viewGroup, z, layoutParams);
            case 444:
                return inflate$444(this, context, viewGroup, z, layoutParams);
            case 445:
                return inflate$445(this, context, viewGroup, z, layoutParams);
            case 446:
                return inflate$446(this, context, viewGroup, z, layoutParams);
            case 447:
                return inflate$447(this, context, viewGroup, z, layoutParams);
            case 448:
                return inflate$448(this, context, viewGroup, z, layoutParams);
            case 449:
                return inflate$449(this, context, viewGroup, z, layoutParams);
            case 450:
                return inflate$450(this, context, viewGroup, z, layoutParams);
            case 451:
                return inflate$451(this, context, viewGroup, z, layoutParams);
            case 452:
                return inflate$452(this, context, viewGroup, z, layoutParams);
            case 453:
                return inflate$453(this, context, viewGroup, z, layoutParams);
            case 454:
                return inflate$454(this, context, viewGroup, z, layoutParams);
            case 455:
                return inflate$455(this, context, viewGroup, z, layoutParams);
            case 456:
                return inflate$456(this, context, viewGroup, z, layoutParams);
            case 457:
                return inflate$457(this, context, viewGroup, z, layoutParams);
            case 458:
                return inflate$458(this, context, viewGroup, z, layoutParams);
            case 459:
                return inflate$459(this, context, viewGroup, z, layoutParams);
            case 460:
                return inflate$460(this, context, viewGroup, z, layoutParams);
            case 461:
                return inflate$461(this, context, viewGroup, z, layoutParams);
            case 462:
                return inflate$462(this, context, viewGroup, z, layoutParams);
            case 463:
                return inflate$463(this, context, viewGroup, z, layoutParams);
            case 464:
                return inflate$464(this, context, viewGroup, z, layoutParams);
            case 465:
                return inflate$465(this, context, viewGroup, z, layoutParams);
            case 466:
                return inflate$466(this, context, viewGroup, z, layoutParams);
            case 467:
                return inflate$467(this, context, viewGroup, z, layoutParams);
            case 468:
                return inflate$468(this, context, viewGroup, z, layoutParams);
            case 469:
                return inflate$469(this, context, viewGroup, z, layoutParams);
            case 470:
                return inflate$470(this, context, viewGroup, z, layoutParams);
            case 471:
                return inflate$471(this, context, viewGroup, z, layoutParams);
            case 472:
                return inflate$472(this, context, viewGroup, z, layoutParams);
            case 473:
                return inflate$473(this, context, viewGroup, z, layoutParams);
            case 474:
                return inflate$474(this, context, viewGroup, z, layoutParams);
            case 475:
                return inflate$475(this, context, viewGroup, z, layoutParams);
            case 476:
                return inflate$476(this, context, viewGroup, z, layoutParams);
            case 477:
                return inflate$477(this, context, viewGroup, z, layoutParams);
            case 478:
                return inflate$478(this, context, viewGroup, z, layoutParams);
            case 479:
                return inflate$479(this, context, viewGroup, z, layoutParams);
            case 480:
                return inflate$480(this, context, viewGroup, z, layoutParams);
            case 481:
                return inflate$481(this, context, viewGroup, z, layoutParams);
            case 482:
                return inflate$482(this, context, viewGroup, z, layoutParams);
            case 483:
                return inflate$483(this, context, viewGroup, z, layoutParams);
            case 484:
                return inflate$484(this, context, viewGroup, z, layoutParams);
            case 485:
                return inflate$485(this, context, viewGroup, z, layoutParams);
            case 486:
                return inflate$486(this, context, viewGroup, z, layoutParams);
            case 487:
                return inflate$487(this, context, viewGroup, z, layoutParams);
            case 488:
                return inflate$488(this, context, viewGroup, z, layoutParams);
            case 489:
                return inflate$489(this, context, viewGroup, z, layoutParams);
            case 490:
                return inflate$490(this, context, viewGroup, z, layoutParams);
            case 491:
                return inflate$491(this, context, viewGroup, z, layoutParams);
            case 492:
                return inflate$492(this, context, viewGroup, z, layoutParams);
            case 493:
                return inflate$493(this, context, viewGroup, z, layoutParams);
            case 494:
                return inflate$494(this, context, viewGroup, z, layoutParams);
            case 495:
                return inflate$495(this, context, viewGroup, z, layoutParams);
            case 496:
                return inflate$496(this, context, viewGroup, z, layoutParams);
            case 497:
                return inflate$497(this, context, viewGroup, z, layoutParams);
            case 498:
                return inflate$498(this, context, viewGroup, z, layoutParams);
            case 499:
                return inflate$499(this, context, viewGroup, z, layoutParams);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return inflate$500(this, context, viewGroup, z, layoutParams);
            case 501:
                return inflate$501(this, context, viewGroup, z, layoutParams);
            case 502:
                return inflate$502(this, context, viewGroup, z, layoutParams);
            case 503:
                return inflate$503(this, context, viewGroup, z, layoutParams);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return inflate$504(this, context, viewGroup, z, layoutParams);
            case 505:
                return inflate$505(this, context, viewGroup, z, layoutParams);
            case 506:
                return inflate$506(this, context, viewGroup, z, layoutParams);
            case 507:
                return inflate$507(this, context, viewGroup, z, layoutParams);
            case 508:
                return inflate$508(this, context, viewGroup, z, layoutParams);
            case 509:
                return inflate$509(this, context, viewGroup, z, layoutParams);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return inflate$510(this, context, viewGroup, z, layoutParams);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return inflate$511(this, context, viewGroup, z, layoutParams);
            case 512:
                return inflate$512(this, context, viewGroup, z, layoutParams);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return inflate$513(this, context, viewGroup, z, layoutParams);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return inflate$514(this, context, viewGroup, z, layoutParams);
            case 515:
                return inflate$515(this, context, viewGroup, z, layoutParams);
            case 516:
                return inflate$516(this, context, viewGroup, z, layoutParams);
            case 517:
                return inflate$517(this, context, viewGroup, z, layoutParams);
            default:
                return null;
        }
    }

    public AfS144S0000000_47(int i) {
        this.$t = i;
    }

    public static final View inflate$155(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new VideoImageMixedView(context, null);
        }
        viewLIZ.setId(R.id.rf_);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$182(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.VideoDownloadStatusBar", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new VideoDownloadStatusBar(context, null);
        }
        viewLIZ.setId(R.id.ge__res_0x7f0a2dd5);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$455(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.translation.ui.TranslationStatusView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new TranslationStatusView(context, null);
        }
        viewLIZ.setId(R.id._054_res_0x7f0ab084);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$83(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.LongPressLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new LongPressLayout(context, null);
        }
        viewLIZ.setId(R.id.p23);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$87(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new DisLikeAwemeLayout(context, null);
        }
        viewLIZ.setId(R.id.f8x);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$118(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new StickerHeaderLoraUgcRefImageDescriptionLayout(context, null, 6);
        }
        viewLIZ.setId(R.id.y4d);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$125(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ug.guide.GuideView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new GuideView(context, null, 0);
        }
        viewLIZ.setId(R.id.m4x);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$170(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "om.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new RelatedSearchLayout(context, null, 6);
        }
        viewLIZ.setId(R.id._4vj_res_0x7f0ac80e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$179(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new WelfareActivityView(context, null, 6);
        }
        viewLIZ.setId(R.id._4_h_res_0x7f0aca96);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$181(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.android.livesdk.radio.VideoThemeView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new VideoThemeView(context, null, 6);
        }
        viewLIZ.setVisibility(8);
        viewLIZ.setId(R.id.vcc);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$185(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.TreasureBoxView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new TreasureBoxView(context, null, 6);
        }
        viewLIZ.setId(R.id._06h_res_0x7f0ab095);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$231(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        AudioControlView audioControlView = (AudioControlView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.AudioControlView", viewGroup);
        if (audioControlView == null) {
            audioControlView = new AudioControlView(context, null);
        }
        audioControlView.setId(R.id.a9__res_0x7f0a0c45);
        audioControlView.setAlpha(0.0f);
        audioControlView.setVisibility(8);
        audioControlView.setForegroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.Secondary));
        C1CPL.LIZ(audioControlView);
        return audioControlView;
    }

    public static final View inflate$248(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        NewVideoPlayerProgressbar newVideoPlayerProgressbar = (NewVideoPlayerProgressbar) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.ui.NewVideoPlayerProgressbar", viewGroup);
        if (newVideoPlayerProgressbar == null) {
            newVideoPlayerProgressbar = new NewVideoPlayerProgressbar(context, null);
        }
        newVideoPlayerProgressbar.setId(R.id._4hu_res_0x7f0ac5e5);
        newVideoPlayerProgressbar.setVisibility(8);
        newVideoPlayerProgressbar.setReachedBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060095));
        newVideoPlayerProgressbar.setReachedProgressBarHeight(TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(newVideoPlayerProgressbar);
        return newVideoPlayerProgressbar;
    }

    public static final View inflate$259(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImageView sugCompletionView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.discover.widget.SugCompletionView", viewGroup);
        if (sugCompletionView == null) {
            sugCompletionView = new SugCompletionView(context, null);
        }
        sugCompletionView.setId(R.id.nm3);
        sugCompletionView.setContentDescription(context.getResources().getString(R.string.__res_0x7f117994));
        sugCompletionView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        sugCompletionView.setImageResource(R.drawable.__res_0x7f0855ec);
        sugCompletionView.setVisibility(8);
        C1CPL.LIZ(sugCompletionView);
        return sugCompletionView;
    }

    public static final View inflate$26(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarNewFriendsIcon", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FamiliarNewFriendsIcon(context, null, 6);
        }
        viewLIZ.setId(R.id.h_5_res_0x7f0a391b);
        viewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f112ece));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$270(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.live.ui.LiveSimpleToast", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new LiveSimpleToast(context, null, 6);
        }
        viewLIZ.setId(R.id.o98);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$344(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.MainRefreshLoadingLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MainRefreshLoadingLayout(context, null, 6);
        }
        viewLIZ.setId(R.id.qe__res_0x7f0a6d2e);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$360(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        MainTitleBar mainTitleBar = (MainTitleBar) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar", viewGroup);
        if (mainTitleBar == null) {
            mainTitleBar = new MainTitleBar(context, null, 6);
        }
        mainTitleBar.setId(R.id.etj);
        mainTitleBar.setGravity(16);
        mainTitleBar.setVisibility(8);
        C1CPL.LIZ(mainTitleBar);
        return mainTitleBar;
    }

    public static final View inflate$372(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new LiveCastControlLayout(context, null, 6);
        }
        viewLIZ.setId(R.id.c7p);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0603d9));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$400(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new CornerExtensionsView(context, null, 6);
        }
        viewLIZ.setId(R.id.on1);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$420(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView", viewGroup);
        if (doubleColorBallAnimationView == null) {
            doubleColorBallAnimationView = new DoubleColorBallAnimationView(context, null);
        }
        doubleColorBallAnimationView.setId(R.id._00__res_0x7f0aafc2);
        doubleColorBallAnimationView.setGravity(17);
        doubleColorBallAnimationView.setVisibility(8);
        C1CPL.LIZ(doubleColorBallAnimationView);
        return doubleColorBallAnimationView;
    }

    public static final View inflate$422(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.main.guide.LuckyBagGuideView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new LuckyBagGuideView(context, null, 6);
        }
        viewLIZ.setId(R.id.s_i_res_0x7f0a7e99);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$433(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.AdCouponView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new AdCouponView(context, null, 6);
        }
        viewLIZ.setId(R.id.yv);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$481(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarAddFriendsIcon", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FamiliarAddFriendsIcon(context, null, 6);
        }
        viewLIZ.setId(R.id.h7g);
        viewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f112ece));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$503(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarFriendsIcon", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FamiliarFriendsIcon(context, null, 6);
        }
        viewLIZ.setId(R.id.h9z);
        viewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f112ece));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$512(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        LinearLayout publishImShareSettingItem = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem", viewGroup);
        if (publishImShareSettingItem == null) {
            publishImShareSettingItem = new PublishImShareSettingItem(context, null, 6);
        }
        publishImShareSettingItem.setId(R.id.lcn);
        publishImShareSettingItem.setOrientation(1);
        publishImShareSettingItem.setVisibility(8);
        C1CPL.LIZ(publishImShareSettingItem);
        return publishImShareSettingItem;
    }

    public static final View inflate$6(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarIMDotIcon", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new FamiliarIMDotIcon(context, null, 6);
        }
        viewLIZ.setId(R.id.h_z);
        viewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f112ecf));
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$79(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        TagLayout tagLayout = (TagLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.base.ui.TagLayout", viewGroup);
        if (tagLayout == null) {
            tagLayout = new TagLayout(context, null);
        }
        tagLayout.setId(R.id._2z_res_0x7f0a04da);
        tagLayout.setVisibility(8);
        C1CPL.LIZ(tagLayout);
        return tagLayout;
    }

    public static final View inflate$88(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        ImImageView imImageView = (ImImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.exview.ImImageView", viewGroup);
        if (imImageView == null) {
            imImageView = new ImImageView(context);
        }
        imImageView.setId(R.id.e5d);
        imImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imImageView.setVisibility(8);
        C2234261CQb.LIZ("app:from2", new C2234371CQm("im_item_msg_share_photos_opt.xml"), imImageView, layoutParams);
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        C1CPL.LIZ(imImageView);
        return imImageView;
    }

    public static final View inflate$96(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new StickerHeaderLoraUgcDescriptionLayout(context, null, 6);
        }
        viewLIZ.setId(R.id.y4c);
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$223(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ImageView sugCompletionView = (AppCompatImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.discover.widget.SugCompletionView", viewGroup);
        if (sugCompletionView == null) {
            sugCompletionView = new SugCompletionView(context, null);
        }
        sugCompletionView.setId(R.id.nm3);
        sugCompletionView.setContentDescription(context.getResources().getString(R.string.__res_0x7f117994));
        sugCompletionView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        sugCompletionView.setImageResource(R.drawable.__res_0x7f082ae1);
        ImageViewCompat.setImageTintList(sugCompletionView, resources.getColorStateList(R.color.__res_0x7f060187));
        sugCompletionView.setVisibility(8);
        C1CPL.LIZ(sugCompletionView);
        return sugCompletionView;
    }

    public static final View inflate$289(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.live.multitab.MultiTabEmptyTipView", viewGroup);
        if (viewLIZ == null) {
            viewLIZ = new MultiTabEmptyTipView(context, null, 6);
        }
        viewLIZ.setId(R.id.ho7);
        viewLIZ.setPadding(viewLIZ.getPaddingLeft(), viewLIZ.getPaddingTop(), (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingBottom());
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), viewLIZ.getPaddingTop(), viewLIZ.getPaddingRight(), viewLIZ.getPaddingBottom());
        viewLIZ.setVisibility(8);
        C1CPL.LIZ(viewLIZ);
        return viewLIZ;
    }

    public static final View inflate$304(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView", viewGroup);
        if (doubleColorBallAnimationView == null) {
            doubleColorBallAnimationView = new DoubleColorBallAnimationView(context, null);
        }
        doubleColorBallAnimationView.setId(R.id.pxs);
        doubleColorBallAnimationView.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        doubleColorBallAnimationView.setVisibility(8);
        C1CPL.LIZ(doubleColorBallAnimationView);
        return doubleColorBallAnimationView;
    }

    public static final View inflate$378(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._3gd_res_0x7f0abf59);
        duxTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        duxTextView.setTextSize(2, 12.0f);
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setVisibility(8);
        duxTextView.setGravity(17);
        if (TextView.class.isInstance(duxTextView)) {
            duxTextView.setMinWidth((int) TypedValue.applyDimension(2, 36.0f, resources.getDisplayMetrics()));
        } else {
            duxTextView.setMinimumWidth((int) TypedValue.applyDimension(2, 36.0f, resources.getDisplayMetrics()));
        }
        boolean zIsInstance = TextView.class.isInstance(duxTextView);
        int iApplyDimension = (int) TypedValue.applyDimension(2, 19.0f, resources.getDisplayMetrics());
        if (zIsInstance) {
            C1CPL.LIZLLL(iApplyDimension, duxTextView);
        } else {
            duxTextView.setMinimumHeight(iApplyDimension);
        }
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$42(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LiveCircleView liveCircleView = (LiveCircleView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.LiveCircleView", viewGroup);
        if (liveCircleView == null) {
            liveCircleView = new LiveCircleView(context, null);
        }
        liveCircleView.setId(R.id._3zx_res_0x7f0ac272);
        liveCircleView.setPadding((int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        liveCircleView.setVisibility(8);
        liveCircleView.setStrokeWidth((int) TypedValue.applyDimension(1, 1.2f, resources.getDisplayMetrics()));
        C1CPL.LIZ(liveCircleView);
        return liveCircleView;
    }

    public static final View inflate$513(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        context.getResources();
        com.airbnb.lottie.LottieAnimationView lottieAnimationView = (com.airbnb.lottie.LottieAnimationView) C2254381D5l.LIZ(context, "com.airbnb.lottie.LottieAnimationView", viewGroup);
        if (lottieAnimationView == null) {
            lottieAnimationView = new com.airbnb.lottie.LottieAnimationView(context);
        }
        lottieAnimationView.setId(R.id._1h1_res_0x7f0ab301);
        lottieAnimationView.setVisibility(8);
        C2234481CQx.LIZ("app:lottie_autoPlay", new C2234371CQm("false"), lottieAnimationView, layoutParams);
        C2234481CQx.LIZ("app:lottie_fileName", new C2234371CQm("lottie/ktv_tuning_complete.json"), lottieAnimationView, layoutParams);
        C2234481CQx.LIZ("app:lottie_repeatCount", new C2234371CQm("0"), lottieAnimationView, layoutParams);
        C2234481CQx.LIZ("app:lottie_loop", new C2234371CQm("false"), lottieAnimationView, layoutParams);
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        C1CPL.LIZ(lottieAnimationView);
        return lottieAnimationView;
    }

    public static final View inflate$167(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", viewGroup);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id.cfq);
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f081719);
        dmtTextView.setGravity(17);
        if (TextView.class.isInstance(dmtTextView)) {
            dmtTextView.setMinWidth((int) TypedValue.applyDimension(1, 143.0f, resources.getDisplayMetrics()));
        } else {
            dmtTextView.setMinimumWidth((int) TypedValue.applyDimension(1, 143.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), dmtTextView.getPaddingBottom());
        dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()), dmtTextView.getPaddingBottom());
        dmtTextView.setText(R.string.__res_0x7f113095);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTextSize(1, 15.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setVisibility(8);
        C1CPL.LIZ(dmtTextView);
        return dmtTextView;
    }

    public static final View inflate$188(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pfa);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f081719);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.music.ui.CheckableImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new CheckableImageView(context, null);
        }
        viewLIZ.setId(R.id._0m9_res_0x7f0aad79);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._1yn_res_0x7f0ab5a2);
        dmtTextView.setText(R.string.__res_0x7f1102f9);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$23(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.v2h);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setVisibility(8);
        LinearLayout feedShareIconView = (LinearLayout) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.FeedShareIconView", linearLayout2);
        if (feedShareIconView == null) {
            feedShareIconView = new FeedShareIconView(context, null);
        }
        feedShareIconView.setId(R.id.ij_);
        feedShareIconView.setGravity(17);
        feedShareIconView.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 53.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 21.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(feedShareIconView);
        if (feedShareIconView.getParent() == null) {
            linearLayout2.addView(feedShareIconView, layoutParams2);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    public static final View inflate$253(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        TextView duxTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.dux.text.DuxTextView", viewGroup);
        if (duxTextView == null) {
            duxTextView = new DuxTextView(context);
        }
        duxTextView.setId(R.id._064_res_0x7f0ab0ac);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f080de2);
        duxTextView.setPadding((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), duxTextView.getPaddingTop(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), duxTextView.getPaddingBottom());
        if (TextView.class.isInstance(duxTextView)) {
            duxTextView.setMinWidth((int) TypedValue.applyDimension(1, 80.0f, resources.getDisplayMetrics()));
        } else {
            duxTextView.setMinimumWidth((int) TypedValue.applyDimension(1, 80.0f, resources.getDisplayMetrics()));
        }
        duxTextView.setGravity(17);
        duxTextView.setTextSize(2, 13.0f);
        duxTextView.setLineHeight((int) TypedValue.applyDimension(1, 18.2f, resources.getDisplayMetrics()));
        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
        duxTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        duxTextView.setMaxLines(1);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setVisibility(8);
        C1CPL.LIZ(duxTextView);
        return duxTextView;
    }

    public static final View inflate$314(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Resources resources = context.getResources();
        TextView touchWatcherDmtEditText = (AppCompatEditText) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText", viewGroup);
        if (touchWatcherDmtEditText == null) {
            touchWatcherDmtEditText = new TouchWatcherDmtEditText(context);
        }
        touchWatcherDmtEditText.setId(R.id.hxf);
        touchWatcherDmtEditText.setBackgroundDrawable(null);
        touchWatcherDmtEditText.setGravity(8388627);
        touchWatcherDmtEditText.setHint(context.getResources().getString(R.string.__res_0x7f118c97));
        touchWatcherDmtEditText.setInputType(131073);
        touchWatcherDmtEditText.setMinLines(1);
        touchWatcherDmtEditText.setPadding((int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), touchWatcherDmtEditText.getPaddingTop(), touchWatcherDmtEditText.getPaddingRight(), touchWatcherDmtEditText.getPaddingBottom());
        touchWatcherDmtEditText.setPadding(touchWatcherDmtEditText.getPaddingLeft(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), touchWatcherDmtEditText.getPaddingRight(), touchWatcherDmtEditText.getPaddingBottom());
        touchWatcherDmtEditText.setPadding(touchWatcherDmtEditText.getPaddingLeft(), touchWatcherDmtEditText.getPaddingTop(), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), touchWatcherDmtEditText.getPaddingBottom());
        touchWatcherDmtEditText.setPadding(touchWatcherDmtEditText.getPaddingLeft(), touchWatcherDmtEditText.getPaddingTop(), touchWatcherDmtEditText.getPaddingRight(), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        touchWatcherDmtEditText.setTextColor(resources.getColorStateList(R.color.__res_0x7f0616ee));
        touchWatcherDmtEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0616f2));
        if (Build.VERSION.SDK_INT <= 28) {
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f085f06);
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(touchWatcherDmtEditText, numValueOf);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1CPL.LIZJ(TextView.class, Drawable.class), touchWatcherDmtEditText, new Object[]{context.getResources().getDrawable(R.drawable.__res_0x7f085f06)});
        }
        touchWatcherDmtEditText.setTextSize(2, 17.0f);
        touchWatcherDmtEditText.setTypeface(Typeface.defaultFromStyle(1));
        touchWatcherDmtEditText.setVisibility(8);
        C1CPL.LIZ(touchWatcherDmtEditText);
        return touchWatcherDmtEditText;
    }

    public static final View inflate$342(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pfa);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f081719);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.music.ui.CheckableImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new CheckableImageView(context, null);
        }
        viewLIZ.setId(R.id._0m9_res_0x7f0aad79);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams2);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._1yn_res_0x7f0ab5a2);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setText(R.string.__res_0x7f1102f9);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$145(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.i1f);
        frameLayout.setVisibility(8);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", frameLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setId(R.id._22b_res_0x7f0abc83);
        dmtTextView.setText(R.string.__res_0x7f117256);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.ConstTextInverse));
        dmtTextView.setTextSize(1, 16.0f);
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            frameLayout.addView(dmtTextView, layoutParams2);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView", frameLayout);
        if (viewLIZ == null) {
            viewLIZ = new DoubleColorBallAnimationView(context, null);
        }
        viewLIZ.setId(R.id.pxs);
        viewLIZ.setPadding((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 8388629;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 8388629;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 8388629;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            frameLayout.addView(viewLIZ, layoutParams3);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$302(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", viewGroup);
        ViewGroup frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.i3l);
        frameLayout.setVisibility(8);
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081f4f);
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", frameLayout);
        if (linearLayout == null) {
            linearLayout = new LinearLayout(context);
        }
        linearLayout.setId(R.id.pnf);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f081719);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 144.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 17;
        }
        View viewLIZ = C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.music.ui.CheckableImageView", linearLayout);
        if (viewLIZ == null) {
            viewLIZ = new CheckableImageView(context, null);
        }
        viewLIZ.setId(R.id.sis);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout.addView(viewLIZ, layoutParams3);
        }
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 15.0f);
        dmtTextView.setId(R.id._2s__res_0x7f0abb15);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextReverse));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setText(R.string.__res_0x7f11603c);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout.addView(dmtTextView, layoutParams4);
        }
        C1CPL.LIZ(linearLayout);
        if (linearLayout.getParent() == null) {
            frameLayout.addView(linearLayout, layoutParams2);
        }
        C1CPL.LIZ(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$36(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.y44);
        linearLayout2.setBackgroundResource(R.drawable.__res_0x7f080a85);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingBottom());
        linearLayout2.setVisibility(8);
        ImageView checkableImageView = (SimpleDraweeView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.music.ui.CheckableImageView", linearLayout2);
        if (checkableImageView == null) {
            checkableImageView = new CheckableImageView(context, null);
        }
        checkableImageView.setId(R.id.y45);
        checkableImageView.setImageResource(R.drawable.__res_0x7f084239);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams2)) {
            ((DrawerLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        C1CPL.LIZ(checkableImageView);
        if (checkableImageView.getParent() == null) {
            linearLayout2.addView(checkableImageView, layoutParams2);
        }
        DmtTextView dmtTextView = (DmtTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 13.0f);
        dmtTextView.setId(R.id._3a2_res_0x7f0abe82);
        dmtTextView.setText(R.string.__res_0x7f1185ee);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextPrimary));
        dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
        dmtTextView.setFontType("medium");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics());
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout2.addView(dmtTextView, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final View inflate$456(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        RoundImageView roundImageView = (RoundImageView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView", viewGroup);
        if (roundImageView == null) {
            roundImageView = new RoundImageView(context);
        }
        roundImageView.setId(R.id.qer);
        roundImageView.setBackgroundResource(R.drawable.__res_0x7f081346);
        roundImageView.setPadding((int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        roundImageView.setVisibility(8);
        C2234341CQj c2234341CQj = new C2234341CQj("4", "dp");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context2 = roundImageView.getContext();
        String strLJFF = C2234381CQn.LJFF("app:radius");
        switch (strLJFF.hashCode()) {
            case -938578798:
                if (strLJFF.equals("radius")) {
                    Intrinsics.checkNotNull(context2);
                    roundImageView.updateRadius(Float.valueOf(C2234381CQn.LIZJ(context2, c2234341CQj)), null, null, null, null);
                    break;
                }
                Context context3 = roundImageView.getContext();
                String simpleName = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                C2234381CQn.LJI(context3, simpleName, "app:radius");
                throw null;
            case -693639489:
                if (strLJFF.equals("radiusBottomRight")) {
                    Intrinsics.checkNotNull(context2);
                    roundImageView.updateRadius(null, null, null, null, Float.valueOf(C2234381CQn.LIZJ(context2, c2234341CQj)));
                    break;
                }
                Context context32 = roundImageView.getContext();
                String simpleName2 = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                C2234381CQn.LJI(context32, simpleName2, "app:radius");
                throw null;
            case 115989252:
                if (strLJFF.equals("radiusBottomLeft")) {
                    Intrinsics.checkNotNull(context2);
                    roundImageView.updateRadius(null, null, null, Float.valueOf(C2234381CQn.LIZJ(context2, c2234341CQj)), null);
                    break;
                }
                Context context322 = roundImageView.getContext();
                String simpleName22 = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName22, "getSimpleName(...)");
                C2234381CQn.LJI(context322, simpleName22, "app:radius");
                throw null;
            case 147809802:
                if (strLJFF.equals("radiusTopLeft")) {
                    Intrinsics.checkNotNull(context2);
                    roundImageView.updateRadius(null, Float.valueOf(C2234381CQn.LIZJ(context2, c2234341CQj)), null, null, null);
                    break;
                }
                Context context3222 = roundImageView.getContext();
                String simpleName222 = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName222, "getSimpleName(...)");
                C2234381CQn.LJI(context3222, simpleName222, "app:radius");
                throw null;
            case 292797561:
                if (strLJFF.equals("radiusTopRight")) {
                    Intrinsics.checkNotNull(context2);
                    roundImageView.updateRadius(null, null, Float.valueOf(C2234381CQn.LIZJ(context2, c2234341CQj)), null, null);
                    break;
                }
                Context context32222 = roundImageView.getContext();
                String simpleName2222 = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2222, "getSimpleName(...)");
                C2234381CQn.LJI(context32222, simpleName2222, "app:radius");
                throw null;
            default:
                Context context322222 = roundImageView.getContext();
                String simpleName22222 = C1CQS.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName22222, "getSimpleName(...)");
                C2234381CQn.LJI(context322222, simpleName22222, "app:radius");
                throw null;
        }
        C1CPL.LIZ(roundImageView);
        return roundImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$298(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.t3t);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        TextView sizeChangeTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ui.SizeChangeTextView", linearLayout2);
        if (sizeChangeTextView == null) {
            sizeChangeTextView = new SizeChangeTextView(context);
        }
        sizeChangeTextView.setTextSize(2, 11.0f);
        sizeChangeTextView.setId(R.id.tsr);
        sizeChangeTextView.setEllipsize(TextUtils.TruncateAt.END);
        sizeChangeTextView.setMaxLines(1);
        sizeChangeTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        }
        sizeChangeTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(sizeChangeTextView);
        if (sizeChangeTextView.getParent() == null) {
            linearLayout2.addView(sizeChangeTextView, layoutParams2);
        }
        ViewGroup followFeedTagGroup = (ViewGroup) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.newfollow.ui.FollowFeedTagGroup", linearLayout2);
        if (followFeedTagGroup == null) {
            followFeedTagGroup = new FollowFeedTagGroup(context, null);
        }
        followFeedTagGroup.setId(R.id.t_v);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        TextView sizeChangeTextView2 = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ui.SizeChangeTextView", followFeedTagGroup);
        if (sizeChangeTextView2 == null) {
            sizeChangeTextView2 = new SizeChangeTextView(context);
        }
        sizeChangeTextView2.setTextSize(2, 11.0f);
        sizeChangeTextView2.setId(R.id.dmj);
        sizeChangeTextView2.setEllipsize(TextUtils.TruncateAt.END);
        sizeChangeTextView2.setMaxLines(1);
        sizeChangeTextView2.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ = C1CPL.LIZIZ(followFeedTagGroup, -2, -1);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()));
        }
        sizeChangeTextView2.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(sizeChangeTextView2);
        if (sizeChangeTextView2.getParent() == null) {
            followFeedTagGroup.addView(sizeChangeTextView2, marginLayoutParamsLIZIZ);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", followFeedTagGroup);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.divider);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060098));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ2 = C1CPL.LIZIZ(followFeedTagGroup, (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(2, 8.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((LinearLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((FrameLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((DrawerLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            marginLayoutParamsLIZIZ2.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            followFeedTagGroup.addView(viewLIZ, marginLayoutParamsLIZIZ2);
        }
        TextView sizeChangeTextView3 = (AppCompatTextView) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.ui.SizeChangeTextView", followFeedTagGroup);
        if (sizeChangeTextView3 == null) {
            sizeChangeTextView3 = new SizeChangeTextView(context);
        }
        sizeChangeTextView3.setTextSize(2, 11.0f);
        sizeChangeTextView3.setId(R.id.l_3_res_0x7f0a52a5);
        sizeChangeTextView3.setEllipsize(TextUtils.TruncateAt.END);
        sizeChangeTextView3.setMaxLines(1);
        sizeChangeTextView3.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ3 = C1CPL.LIZIZ(followFeedTagGroup, -2, (int) TypedValue.applyDimension(2, 14.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ3)) {
            marginLayoutParamsLIZIZ3.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        }
        sizeChangeTextView3.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(sizeChangeTextView3);
        if (sizeChangeTextView3.getParent() == null) {
            followFeedTagGroup.addView(sizeChangeTextView3, marginLayoutParamsLIZIZ3);
        }
        LinearLayout linearLayout3 = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", followFeedTagGroup);
        if (linearLayout3 == null) {
            linearLayout3 = new LinearLayout(context);
        }
        linearLayout3.setId(R.id.e_4_res_0x7f0a263d);
        linearLayout3.setOrientation(0);
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ4 = C1CPL.LIZIZ(followFeedTagGroup, -2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ4)) {
            marginLayoutParamsLIZIZ4.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        }
        C1CPL.LIZ(linearLayout3);
        if (linearLayout3.getParent() == null) {
            followFeedTagGroup.addView(linearLayout3, marginLayoutParamsLIZIZ4);
        }
        C1CPL.LIZ(followFeedTagGroup);
        if (followFeedTagGroup.getParent() == null) {
            linearLayout2.addView(followFeedTagGroup, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View inflate$454(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        float f;
        float f2;
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        LinearLayout linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.t3t);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(2, 11.0f);
        dmtTextView.setId(R.id.tsr);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams2)) {
            layoutParams2.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        }
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout2.addView(dmtTextView, layoutParams2);
        }
        ViewGroup followFeedTagGroup = (ViewGroup) C2254381D5l.LIZ(context, "com.ss.android.ugc.aweme.newfollow.ui.FollowFeedTagGroup", linearLayout2);
        if (followFeedTagGroup == null) {
            followFeedTagGroup = new FollowFeedTagGroup(context, null);
        }
        followFeedTagGroup.setId(R.id.t_v);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams3)) {
            ((DrawerLayout.LayoutParams) layoutParams3).gravity = 16;
        }
        TextView dmtTextView2 = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", followFeedTagGroup);
        if (dmtTextView2 == null) {
            dmtTextView2 = new DmtTextView(context);
        }
        dmtTextView2.setTextSize(2, 11.0f);
        dmtTextView2.setId(R.id.dmj);
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ = C1CPL.LIZIZ(followFeedTagGroup, -2, -1);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ)) {
            marginLayoutParamsLIZIZ.rightMargin = (int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics());
        }
        dmtTextView2.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView2);
        if (dmtTextView2.getParent() == null) {
            followFeedTagGroup.addView(dmtTextView2, marginLayoutParamsLIZIZ);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", followFeedTagGroup);
        if (viewLIZ == null) {
            viewLIZ = new AppCompatImageView(context);
        }
        viewLIZ.setId(R.id.divider);
        viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060098));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ2 = C1CPL.LIZIZ(followFeedTagGroup, (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(2, 8.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((LinearLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (FrameLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((FrameLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            ((DrawerLayout.LayoutParams) marginLayoutParamsLIZIZ2).gravity = 16;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            marginLayoutParamsLIZIZ2.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ2)) {
            marginLayoutParamsLIZIZ2.rightMargin = (int) TypedValue.applyDimension(1, 7.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            followFeedTagGroup.addView(viewLIZ, marginLayoutParamsLIZIZ2);
        }
        TextView dmtTextView3 = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", followFeedTagGroup);
        if (dmtTextView3 == null) {
            dmtTextView3 = new DmtTextView(context);
        }
        dmtTextView3.setTextSize(2, 11.0f);
        dmtTextView3.setId(R.id.l_3_res_0x7f0a52a5);
        dmtTextView3.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView3.setMaxLines(1);
        dmtTextView3.setTextColor(resources.getColorStateList(R.color.__res_0x7f060097));
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ3 = C1CPL.LIZIZ(followFeedTagGroup, -2, (int) TypedValue.applyDimension(2, 14.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ3)) {
            f = 5.0f;
            marginLayoutParamsLIZIZ3.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        } else {
            f = 5.0f;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ3)) {
            marginLayoutParamsLIZIZ3.rightMargin = (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
        }
        dmtTextView3.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView3);
        if (dmtTextView3.getParent() == null) {
            followFeedTagGroup.addView(dmtTextView3, marginLayoutParamsLIZIZ3);
        }
        LinearLayout linearLayout3 = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", followFeedTagGroup);
        if (linearLayout3 == null) {
            linearLayout3 = new LinearLayout(context);
        }
        linearLayout3.setId(R.id.e_4_res_0x7f0a263d);
        linearLayout3.setOrientation(0);
        ViewGroup.MarginLayoutParams marginLayoutParamsLIZIZ4 = C1CPL.LIZIZ(followFeedTagGroup, -2, -2);
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ4)) {
            f2 = 5.0f;
            marginLayoutParamsLIZIZ4.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics()));
        } else {
            f2 = 5.0f;
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(marginLayoutParamsLIZIZ4)) {
            marginLayoutParamsLIZIZ4.rightMargin = (int) TypedValue.applyDimension(1, f2, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(linearLayout3);
        if (linearLayout3.getParent() == null) {
            followFeedTagGroup.addView(linearLayout3, marginLayoutParamsLIZIZ4);
        }
        C1CPL.LIZ(followFeedTagGroup);
        if (followFeedTagGroup.getParent() == null) {
            linearLayout2.addView(followFeedTagGroup, layoutParams3);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.view.ViewGroup$LayoutParams, android.widget.FrameLayout$LayoutParams, java.lang.Object] */
    public static final View inflate$491(AfS144S0000000_47 afS144S0000000_47, Context context, ViewGroup viewGroup, boolean z, ViewGroup.LayoutParams layoutParams) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) C2254381D5l.LIZ(context, "android.widget.LinearLayout", viewGroup);
        ?? linearLayout2 = linearLayout;
        if (linearLayout == null) {
            linearLayout2 = new LinearLayout(context);
        }
        linearLayout2.setId(R.id.wr1);
        linearLayout2.setBackgroundResource(R.drawable.__res_0x7f080d0f);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        linearLayout2.setVisibility(8);
        TextView dmtTextView = (AppCompatTextView) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.DmtTextView", linearLayout2);
        if (dmtTextView == null) {
            dmtTextView = new DmtTextView(context);
        }
        dmtTextView.setTextSize(1, 14.0f);
        dmtTextView.setId(R.id.wr2);
        dmtTextView.setText(R.string.__res_0x7f112090);
        dmtTextView.setTextColor(resources.getColorStateList(R.color.TextSecondary));
        dmtTextView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        dmtTextView.setLineSpacing(TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()), 1.0f);
        C1CPL.LIZ(dmtTextView);
        if (dmtTextView.getParent() == null) {
            linearLayout2.addView(dmtTextView, layoutParams2);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) C2254381D5l.LIZ(context, "androidx.appcompat.widget.AppCompatImageView", linearLayout2);
        if (appCompatImageView == null) {
            appCompatImageView = new AppCompatImageView(context);
        }
        appCompatImageView.setId(R.id.nnf);
        appCompatImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f114dfe));
        appCompatImageView.setImageResource(R.drawable.__res_0x7f085307);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()));
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            layoutParams3.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        }
        if (ViewGroup.MarginLayoutParams.class.isInstance(layoutParams3)) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
        }
        C1CPL.LIZ(appCompatImageView);
        if (appCompatImageView.getParent() == null) {
            linearLayout2.addView(appCompatImageView, layoutParams3);
        }
        View viewLIZ = C2254381D5l.LIZ(context, "android.view.View", linearLayout2);
        if (viewLIZ == null) {
            viewLIZ = new View(context);
        }
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams4)) {
            layoutParams4.weight = 1;
        }
        C1CPL.LIZ(viewLIZ);
        if (viewLIZ.getParent() == null) {
            linearLayout2.addView(viewLIZ, layoutParams4);
        }
        ViewGroup viewGroup2 = (ViewGroup) C2254381D5l.LIZ(context, "android.widget.FrameLayout", linearLayout2);
        ?? frameLayout = viewGroup2;
        if (viewGroup2 == null) {
            frameLayout = new FrameLayout(context);
        }
        frameLayout.setId(R.id.r1l);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -1);
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) C2254381D5l.LIZ(context, "com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch", frameLayout);
        if (dmtSettingSwitch == null) {
            dmtSettingSwitch = new DmtSettingSwitch(context, null);
        }
        dmtSettingSwitch.setId(R.id.zq__res_0x7f0aa7cc);
        dmtSettingSwitch.setPadding((int) TypedValue.applyDimension(1, 77.0f, resources.getDisplayMetrics()), dmtSettingSwitch.getPaddingTop(), dmtSettingSwitch.getPaddingRight(), dmtSettingSwitch.getPaddingBottom());
        dmtSettingSwitch.setPadding((int) TypedValue.applyDimension(1, 77.0f, resources.getDisplayMetrics()), dmtSettingSwitch.getPaddingTop(), dmtSettingSwitch.getPaddingRight(), dmtSettingSwitch.getPaddingBottom());
        dmtSettingSwitch.setPadding(dmtSettingSwitch.getPaddingLeft(), dmtSettingSwitch.getPaddingTop(), (int) TypedValue.applyDimension(1, 77.0f, resources.getDisplayMetrics()), dmtSettingSwitch.getPaddingBottom());
        dmtSettingSwitch.setPadding(dmtSettingSwitch.getPaddingLeft(), dmtSettingSwitch.getPaddingTop(), (int) TypedValue.applyDimension(1, 77.0f, resources.getDisplayMetrics()), dmtSettingSwitch.getPaddingBottom());
        ?? layoutParams6 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()));
        if (LinearLayout.LayoutParams.class.isInstance(layoutParams6)) {
            ((LinearLayout.LayoutParams) layoutParams6).gravity = 17;
        }
        if (FrameLayout.LayoutParams.class.isInstance(layoutParams6)) {
            ((FrameLayout.LayoutParams) layoutParams6).gravity = 17;
        }
        if (DrawerLayout.LayoutParams.class.isInstance(layoutParams6)) {
            ((DrawerLayout.LayoutParams) layoutParams6).gravity = 17;
        }
        C2234331CQi.LIZIZ("android:backgroundTint", new C2234361CQl("2131107186", "color"), dmtSettingSwitch, layoutParams6);
        C2234331CQi.LIZIZ("app:thumb", new C2234361CQl("2131234064", "drawable"), dmtSettingSwitch, layoutParams6);
        C2234331CQi.LIZIZ("app:track_padding", new C2234341CQj("3", "dp"), dmtSettingSwitch, layoutParams6);
        C2234331CQi.LIZIZ("app:track_radius", new C2234341CQj("42", "dp"), dmtSettingSwitch, layoutParams6);
        C2234331CQi.LIZIZ("app:track_tint", new C2234361CQl("2131101462", "color"), dmtSettingSwitch, layoutParams6);
        C1CPL.LIZ(dmtSettingSwitch);
        if (dmtSettingSwitch.getParent() == null) {
            frameLayout.addView(dmtSettingSwitch, layoutParams6);
        }
        C1CPL.LIZ(frameLayout);
        if (frameLayout.getParent() == null) {
            linearLayout2.addView(frameLayout, layoutParams5);
        }
        C1CPL.LIZ(linearLayout2);
        return linearLayout2;
    }
}
