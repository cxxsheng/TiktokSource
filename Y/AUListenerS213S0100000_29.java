package Y;

import X.AbstractC1375110lmM;
import X.C1361020lPd;
import X.C1361030lPe;
import X.C1367710laQ;
import X.C1374850llw;
import X.C1392530mES;
import X.C1392540mET;
import X.C1392560mEV;
import X.C1392570mEW;
import X.C1392670mEg;
import X.C1398560mOB;
import X.C1398700mOP;
import X.C1399090mP2;
import X.C1399120mP5;
import X.C1399130mP6;
import X.C1399560mPn;
import X.C1404060mX3;
import X.C1406610mbA;
import X.C14GE;
import X.C1668370tPM;
import X.C1878450ysC;
import X.C20612815eV;
import X.C2235331CUe;
import X.C2253581D2j;
import X.C2278671E0w;
import X.C2306361F9j;
import X.RunnableC1356680lId;
import X.RunnableC1394730mI0;
import X.ViewOnTouchListenerC1362840lSZ;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.format.live.rips.forground.FormatLiveForegroundUI;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.TipMVIView;
import com.bytedance.android.livesdk.floatwindow.AbsFloatView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.format.panel.view.FormatGiftListWidget;
import com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftListWidgetNew;
import com.bytedance.android.livesdk.widget.rollingTextView.RollingTextView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchStableView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.pdp.container.GoodsDetailInternalPopupController;
import com.im.infra.utils.IMExtKt;
import com.minigame.merge.miniapp.business.gamegift.FloatBallLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseValueAnimator;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedTipsPresenter;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationButton;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.storyflow.Story2AudioProgressPresenter;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView;
import com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.LynxXGVideoView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.rlv.MDLyricsSentenceItemView;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.easteregg.CommentEasterEggView;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FShareVideoView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelIconNativeAnimationHelper;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileUserInfoProgressViewHelper;
import com.ss.android.ugc.aweme.rewarded_ad.draw.utils.rolling.ScrollingTextView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import com.ss.android.ugc.aweme.tools.infini.moment.component.InfiniMomentImportGuideScene;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishPhotosMusicBeatStrategy;
import com.ss.android.ugc.jingxuan.preview.video.ExpandableButtonView;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public class AUListenerS213S0100000_29 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
            case 32:
                onAnimationUpdate$32(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onAnimationUpdate$33(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onAnimationUpdate$34(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onAnimationUpdate$35(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onAnimationUpdate$36(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onAnimationUpdate$37(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onAnimationUpdate$38(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onAnimationUpdate$39(this, valueAnimator);
                break;
            case 40:
                onAnimationUpdate$40(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onAnimationUpdate$41(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onAnimationUpdate$42(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onAnimationUpdate$43(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onAnimationUpdate$44(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onAnimationUpdate$45(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onAnimationUpdate$46(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onAnimationUpdate$47(this, valueAnimator);
                break;
            case 48:
                onAnimationUpdate$48(this, valueAnimator);
                break;
            case 49:
                onAnimationUpdate$49(this, valueAnimator);
                break;
            case 50:
                onAnimationUpdate$50(this, valueAnimator);
                break;
            case 51:
                onAnimationUpdate$51(this, valueAnimator);
                break;
            case 52:
                onAnimationUpdate$52(this, valueAnimator);
                break;
            case 53:
                onAnimationUpdate$53(this, valueAnimator);
                break;
            case 54:
                onAnimationUpdate$54(this, valueAnimator);
                break;
            case 55:
                onAnimationUpdate$55(this, valueAnimator);
                break;
            case 56:
                onAnimationUpdate$56(this, valueAnimator);
                break;
            case 57:
                onAnimationUpdate$57(this, valueAnimator);
                break;
            case 58:
                onAnimationUpdate$58(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onAnimationUpdate$59(this, valueAnimator);
                break;
            case 60:
                onAnimationUpdate$60(this, valueAnimator);
                break;
            case 61:
                onAnimationUpdate$61(this, valueAnimator);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onAnimationUpdate$62(this, valueAnimator);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onAnimationUpdate$63(this, valueAnimator);
                break;
            case 64:
                onAnimationUpdate$64(this, valueAnimator);
                break;
            case 65:
                onAnimationUpdate$65(this, valueAnimator);
                break;
            case 66:
                onAnimationUpdate$66(this, valueAnimator);
                break;
            case 67:
                onAnimationUpdate$67(this, valueAnimator);
                break;
            case 68:
                onAnimationUpdate$68(this, valueAnimator);
                break;
            case 69:
                onAnimationUpdate$69(this, valueAnimator);
                break;
            case 70:
                onAnimationUpdate$70(this, valueAnimator);
                break;
            case 71:
                onAnimationUpdate$71(this, valueAnimator);
                break;
            case 72:
                onAnimationUpdate$72(this, valueAnimator);
                break;
            case 73:
                onAnimationUpdate$73(this, valueAnimator);
                break;
            case 74:
                onAnimationUpdate$74(this, valueAnimator);
                break;
            case 75:
                onAnimationUpdate$75(this, valueAnimator);
                break;
            case 76:
                onAnimationUpdate$76(this, valueAnimator);
                break;
            case 77:
                onAnimationUpdate$77(this, valueAnimator);
                break;
            case 78:
                onAnimationUpdate$78(this, valueAnimator);
                break;
            case 79:
                onAnimationUpdate$79(this, valueAnimator);
                break;
            case 80:
                onAnimationUpdate$80(this, valueAnimator);
                break;
            case 81:
                onAnimationUpdate$81(this, valueAnimator);
                break;
            case 82:
                onAnimationUpdate$82(this, valueAnimator);
                break;
            case 83:
                onAnimationUpdate$83(this, valueAnimator);
                break;
            case 84:
                onAnimationUpdate$84(this, valueAnimator);
                break;
            case 85:
                onAnimationUpdate$85(this, valueAnimator);
                break;
            case 86:
                onAnimationUpdate$86(this, valueAnimator);
                break;
            case 87:
                onAnimationUpdate$87(this, valueAnimator);
                break;
            case 88:
                onAnimationUpdate$88(this, valueAnimator);
                break;
            case 89:
                onAnimationUpdate$89(this, valueAnimator);
                break;
            case 90:
                onAnimationUpdate$90(this, valueAnimator);
                break;
            case 91:
                onAnimationUpdate$91(this, valueAnimator);
                break;
            case 92:
                onAnimationUpdate$92(this, valueAnimator);
                break;
            case 93:
                onAnimationUpdate$93(this, valueAnimator);
                break;
            case 94:
                onAnimationUpdate$94(this, valueAnimator);
                break;
            case 95:
                onAnimationUpdate$95(this, valueAnimator);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onAnimationUpdate$96(this, valueAnimator);
                break;
            case 97:
                onAnimationUpdate$97(this, valueAnimator);
                break;
            case 98:
                onAnimationUpdate$98(this, valueAnimator);
                break;
            case 99:
                onAnimationUpdate$99(this, valueAnimator);
                break;
            case 100:
                onAnimationUpdate$100(this, valueAnimator);
                break;
            case 101:
                onAnimationUpdate$101(this, valueAnimator);
                break;
            case 102:
                onAnimationUpdate$102(this, valueAnimator);
                break;
            case 103:
                onAnimationUpdate$103(this, valueAnimator);
                break;
            case 104:
                onAnimationUpdate$104(this, valueAnimator);
                break;
            case 105:
                onAnimationUpdate$105(this, valueAnimator);
                break;
            case 106:
                onAnimationUpdate$106(this, valueAnimator);
                break;
            case 107:
                onAnimationUpdate$107(this, valueAnimator);
                break;
            case 108:
                onAnimationUpdate$108(this, valueAnimator);
                break;
            case 109:
                onAnimationUpdate$109(this, valueAnimator);
                break;
            case 110:
                onAnimationUpdate$110(this, valueAnimator);
                break;
            case 111:
                onAnimationUpdate$111(this, valueAnimator);
                break;
            case 112:
                onAnimationUpdate$112(this, valueAnimator);
                break;
            case 113:
                onAnimationUpdate$113(this, valueAnimator);
                break;
            case 114:
                onAnimationUpdate$114(this, valueAnimator);
                break;
            case 115:
                onAnimationUpdate$115(this, valueAnimator);
                break;
            case 116:
                onAnimationUpdate$116(this, valueAnimator);
                break;
            case 117:
                onAnimationUpdate$117(this, valueAnimator);
                break;
            case 118:
                onAnimationUpdate$118(this, valueAnimator);
                break;
            case 119:
                onAnimationUpdate$119(this, valueAnimator);
                break;
            case 120:
                onAnimationUpdate$120(this, valueAnimator);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onAnimationUpdate$121(this, valueAnimator);
                break;
            case 122:
                onAnimationUpdate$122(this, valueAnimator);
                break;
            case 123:
                onAnimationUpdate$123(this, valueAnimator);
                break;
            case 124:
                onAnimationUpdate$124(this, valueAnimator);
                break;
            case 125:
                onAnimationUpdate$125(this, valueAnimator);
                break;
            case 126:
                onAnimationUpdate$126(this, valueAnimator);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onAnimationUpdate$127(this, valueAnimator);
                break;
            case 128:
                onAnimationUpdate$128(this, valueAnimator);
                break;
            case 129:
                onAnimationUpdate$129(this, valueAnimator);
                break;
        }
    }

    public AUListenerS213S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$110(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((SwipeAnimationImageView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$113(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((AIEraseTouchView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$33(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseValueAnimator) aUListenerS213S0100000_29.l0).LJIIIZ.invoke(it);
    }

    public static final void onAnimationUpdate$43(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1404060mX3) aUListenerS213S0100000_29.l0).LLIFFJFJJ();
    }

    public static final void onAnimationUpdate$0(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C2278671E0w) aUListenerS213S0100000_29.l0).LIZ.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$104(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        C2235331CUe c2235331CUe = ((C1374850llw) aUListenerS213S0100000_29.l0).LJII;
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c2235331CUe.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$105(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        C2235331CUe c2235331CUe = ((C1374850llw) aUListenerS213S0100000_29.l0).LJII;
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c2235331CUe.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$114(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((InfiniMomentImportGuideScene) aUListenerS213S0100000_29.l0).a;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$118(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        C1392670mEg c1392670mEg = (C1392670mEg) aUListenerS213S0100000_29.l0;
        c1392670mEg.getClass();
        ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c1392670mEg.invalidate();
    }

    public static final void onAnimationUpdate$119(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        C1392670mEg c1392670mEg = (C1392670mEg) aUListenerS213S0100000_29.l0;
        c1392670mEg.getClass();
        ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c1392670mEg.invalidate();
    }

    public static final void onAnimationUpdate$120(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button buttonCollapsed = ((ExpandableButtonView) aUListenerS213S0100000_29.l0).getButtonCollapsed();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        buttonCollapsed.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$121(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button buttonCollapsed = ((ExpandableButtonView) aUListenerS213S0100000_29.l0).getButtonCollapsed();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        buttonCollapsed.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$122(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1367710laQ c1367710laQ = (C1367710laQ) aUListenerS213S0100000_29.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1367710laQ.LIZ(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$127(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((C1406610mbA) aUListenerS213S0100000_29.l0).LIZ.setPlayProgress(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$128(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((BaseBarrageItemView) aUListenerS213S0100000_29.l0).getMItemView().setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = ((FormatGiftListWidget) aUListenerS213S0100000_29.l0).h;
        if (imageView != null) {
            imageView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = ((VSGiftListWidgetNew) aUListenerS213S0100000_29.l0).h;
        if (imageView != null) {
            imageView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C1668370tPM) aUListenerS213S0100000_29.l0).LIZ.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$29(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((GoodsDetailInternalPopupController) aUListenerS213S0100000_29.l0).LIZIZ;
        if (frameLayout != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((AbsFloatView) aUListenerS213S0100000_29.l0).updateX(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$30(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((GoodsDetailInternalPopupController) aUListenerS213S0100000_29.l0).LIZIZ;
        if (frameLayout != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$34(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Query queryT = ((AdDetailFeedTipsPresenter) aUListenerS213S0100000_29.l0).T();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        queryT.alpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$35(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Query queryT = ((AdDetailFeedTipsPresenter) aUListenerS213S0100000_29.l0).T();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        queryT.alpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$37(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator p) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(p, "p");
        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) aUListenerS213S0100000_29.l0;
        if (c2PreviewViewModel != null && (liveData = c2PreviewViewModel.f8792m) != null) {
            Object animatedValue = p.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            liveData.setValue(animatedValue);
        }
    }

    public static final void onAnimationUpdate$38(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IMExtKt.setValueSafely(((C2OtherEntranceViewModel) aUListenerS213S0100000_29.l0).g, Float.valueOf(it.getAnimatedFraction()));
    }

    public static final void onAnimationUpdate$4(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AbsFloatView) aUListenerS213S0100000_29.l0).getContentView().setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$48(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        TextView textViewLJJI = ((BaseNativeButtonView) aUListenerS213S0100000_29.l0).LJJI();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textViewLJJI.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$49(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        RemoteImageView remoteImageView = ((LynxXGVideoView) aUListenerS213S0100000_29.l0).w;
        if (remoteImageView != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            remoteImageView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$53(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZLLL;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$54(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZJ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$63(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C14GE) aUListenerS213S0100000_29.l0).LIZIZ(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$64(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIIJ.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$65(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIIJJI.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$66(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIIL.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$71(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = (ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0;
        View view = viewOnTouchListenerC1362840lSZ.k;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewOnTouchListenerC1362840lSZ.LJFF(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$72(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = (ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0;
        View view = viewOnTouchListenerC1362840lSZ.k;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewOnTouchListenerC1362840lSZ.LJFF(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$73(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).r;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$76(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = (ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0;
        View view = viewOnTouchListenerC1362840lSZ.k;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewOnTouchListenerC1362840lSZ.LJFF(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$77(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1399560mPn) aUListenerS213S0100000_29.l0).LIZ.getState() != SeekBarState.State.DRAGGING) {
            ((C1399560mPn) aUListenerS213S0100000_29.l0).LIZ.invalidate();
        }
    }

    public static final void onAnimationUpdate$80(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZLLL;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$81(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZJ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$84(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((C20612815eV) aUListenerS213S0100000_29.l0).LIZJ;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$93(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        SmartImageView smartImageView = ((PastMemoryLoadingFragment) aUListenerS213S0100000_29.l0).coverIv;
        if (smartImageView != null) {
            smartImageView.setAlpha(animatedFraction);
        }
        ViewGroup viewGroup = ((PastMemoryLoadingFragment) aUListenerS213S0100000_29.l0).loadingContainer;
        if (viewGroup != null) {
            viewGroup.setAlpha(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$97(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        ((TabLayout) aUListenerS213S0100000_29.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$98(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        ProgressSegmentView progressSegmentView = (ProgressSegmentView) aUListenerS213S0100000_29.l0;
        int i = ProgressSegmentView.E;
        progressSegmentView.getClass();
        progressSegmentView.u = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        progressSegmentView.invalidate();
    }

    public static final void onAnimationUpdate$99(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        ProgressSegmentView progressSegmentView = (ProgressSegmentView) aUListenerS213S0100000_29.l0;
        int i = ProgressSegmentView.E;
        progressSegmentView.getClass();
        progressSegmentView.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        progressSegmentView.invalidate();
    }

    public static final void onAnimationUpdate$10(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$100(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((SlideSlipBottomStickerScene) aUListenerS213S0100000_29.l0).o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            view = null;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$101(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((SlideSlipBottomStickerScene) aUListenerS213S0100000_29.l0).o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            view = null;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$102(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C2306361F9j) aUListenerS213S0100000_29.l0).V;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            view = null;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$103(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C2306361F9j) aUListenerS213S0100000_29.l0).V;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            view = null;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$106(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LottieAnimationView lottieAnimationView = ((DraftTransConnectScene) aUListenerS213S0100000_29.l0).e;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavConnectAnimator");
            lottieAnimationView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue() / 240.0f);
    }

    public static final void onAnimationUpdate$107(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LottieAnimationView lottieAnimationView = ((DraftTransConnectScene) aUListenerS213S0100000_29.l0).e;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavConnectAnimator");
            lottieAnimationView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue() / 240.0f);
    }

    public static final void onAnimationUpdate$108(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LottieAnimationView lottieAnimationView = ((DraftTransConnectScene) aUListenerS213S0100000_29.l0).e;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavConnectAnimator");
            lottieAnimationView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue() / 240.0f);
    }

    public static final void onAnimationUpdate$11(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$111(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = ((InfiniBrushSceneV2) aUListenerS213S0100000_29.l0).a;
        if (viewGroup != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            viewGroup.setAlpha(((Float) animatedValue).floatValue());
        }
        ViewGroup viewGroup2 = ((InfiniBrushSceneV2) aUListenerS213S0100000_29.l0).b;
        if (viewGroup2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            viewGroup2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$112(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = ((InfiniBrushSceneV2) aUListenerS213S0100000_29.l0).a;
        if (viewGroup != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            viewGroup.setAlpha(((Float) animatedValue).floatValue());
        }
        ViewGroup viewGroup2 = ((InfiniBrushSceneV2) aUListenerS213S0100000_29.l0).b;
        if (viewGroup2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            viewGroup2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$115(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = (InfiniAbstractSlidesMusicBeatStrategy) aUListenerS213S0100000_29.l0;
        Function2<? super Integer, ? super Float, Unit> function2 = infiniAbstractSlidesMusicBeatStrategy.LJJI;
        if (function2 != null) {
            function2.invoke(((Function0) infiniAbstractSlidesMusicBeatStrategy.LJJIIZI.getValue()).invoke(), Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$116(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = (InfiniPhotosMusicBeatStrategy) aUListenerS213S0100000_29.l0;
        Function2<? super Integer, ? super Float, Unit> function2 = infiniPhotosMusicBeatStrategy.LJJIFFI;
        if (function2 != null) {
            function2.invoke(((Function0) infiniPhotosMusicBeatStrategy.LJJIJ.getValue()).invoke(), Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$117(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        InfiniPublishPhotosMusicBeatStrategy infiniPublishPhotosMusicBeatStrategy = (InfiniPublishPhotosMusicBeatStrategy) aUListenerS213S0100000_29.l0;
        Function2<? super Integer, ? super Float, Unit> function2 = infiniPublishPhotosMusicBeatStrategy.LJJIFFI;
        if (function2 != null) {
            function2.invoke(infiniPublishPhotosMusicBeatStrategy.LJJIIZ.invoke(), Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$126(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        RunnableC1356680lId runnableC1356680lId = (RunnableC1356680lId) aUListenerS213S0100000_29.l0;
        if (runnableC1356680lId.a.f3459m.getLayoutParams() != null) {
            runnableC1356680lId.a.f3459m.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            runnableC1356680lId.a.f3459m.requestLayout();
        }
    }

    public static final void onAnimationUpdate$129(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CommentEasterEggView commentEasterEggView = (CommentEasterEggView) aUListenerS213S0100000_29.l0;
        float f = commentEasterEggView.j;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        commentEasterEggView.k = (long) (f * ((Float) animatedValue).floatValue());
        ((CommentEasterEggView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$13(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = ((FormatLiveForegroundUI) aUListenerS213S0100000_29.l0).bottomMaskView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = iIntValue;
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            view.requestLayout();
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$21(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$22(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$23(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$24(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.width = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$25(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.leftMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$26(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$27(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup displayRoot = ((PinchStableView) aUListenerS213S0100000_29.l0).getDisplayRoot();
        Intrinsics.checkNotNullExpressionValue(displayRoot, "access$getDisplayRoot(...)");
        ViewGroup.LayoutParams layoutParams = displayRoot.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(displayRoot, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$28(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((GoodsDetailInternalPopupController) aUListenerS213S0100000_29.l0).LIZJ;
        if (frameLayout != null) {
            float fLIZIZ = C1878450ysC.LIZIZ(frameLayout.getContext());
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setTranslationX(fLIZIZ * ((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((GoodsDetailInternalPopupController) aUListenerS213S0100000_29.l0).LIZJ;
        if (frameLayout != null) {
            float fLIZIZ = C1878450ysC.LIZIZ(frameLayout.getContext());
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setTranslationX(fLIZIZ * ((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$32(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinearLayout linearLayout = ((FloatBallLayout) aUListenerS213S0100000_29.l0).d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
            linearLayout = null;
        }
        IndicatorExternalsKt.LIZ(linearLayout, Integer.parseInt(it.getAnimatedValue().toString()));
    }

    public static final void onAnimationUpdate$36(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdIndicationButton adIndicationButton = (AdIndicationButton) aUListenerS213S0100000_29.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        adIndicationButton.setBgColor(((Integer) animatedValue).intValue());
        ((AdIndicationButton) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$39(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ColorDrawable) ((C2OtherEntranceViewModel) aUListenerS213S0100000_29.l0).f8789m.getValue()).setAlpha((int) ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$40(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        IAudioViewContext iAudioViewContext;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            C1399130mP6 c1399130mP6 = ((Story2AudioProgressPresenter) aUListenerS213S0100000_29.l0).n;
            if (c1399130mP6 != null && (iAudioViewContext = c1399130mP6.a) != null) {
                iAudioViewContext.setPlayProgress(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$41(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            DuxImageView duxImageView = ((C1399090mP2) aUListenerS213S0100000_29.l0).n;
            if (duxImageView != null) {
                duxImageView.setRotation(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$42(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        IAudioViewContext iAudioViewContext;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            C1399130mP6 c1399130mP6 = ((C1398560mOB) aUListenerS213S0100000_29.l0).n;
            if (c1399130mP6 != null && (iAudioViewContext = c1399130mP6.a) != null) {
                iAudioViewContext.setPlayProgress(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$44(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            DuxImageView duxImageView = ((C1399120mP5) aUListenerS213S0100000_29.l0).b;
            if (duxImageView != null) {
                duxImageView.setRotation(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$45(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).setBgColorWhenNotRelease(((Float) animatedValue).floatValue());
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$46(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).setBgColorWhenRelease(((Float) animatedValue).floatValue());
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$47(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).setBgColorWhenStart(((Float) animatedValue).floatValue());
        ((AudioRecordAnimView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$5(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        ((RunnableC1394730mI0) aUListenerS213S0100000_29.l0).a.setTextAlpha((int) ((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 255.0f));
        ((RunnableC1394730mI0) aUListenerS213S0100000_29.l0).a.invalidate();
    }

    public static final void onAnimationUpdate$50(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            TextView textView = ((MDLyricsSentenceItemView) aUListenerS213S0100000_29.l0).d;
            if (textView != null) {
                textView.setScaleX(fFloatValue);
                textView.setScaleY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$51(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            TextView textView = ((MDLyricsSentenceItemView) aUListenerS213S0100000_29.l0).d;
            if (textView != null) {
                textView.setScaleX(fFloatValue);
                textView.setScaleY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$52(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AudioEmojiPlayView audioEmojiPlayView = (AudioEmojiPlayView) aUListenerS213S0100000_29.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        audioEmojiPlayView.o = ((Integer) animatedValue).intValue();
        ((AudioEmojiPlayView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$55(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$56(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1361020lPd) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$57(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        LottieAnimationView lottieAnimationViewWV = ((F2FFragmentV2) aUListenerS213S0100000_29.l0).wV();
        if (lottieAnimationViewWV != null) {
            lottieAnimationViewWV.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$58(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        TextView action = ((F2FShareVideoView) aUListenerS213S0100000_29.l0).getAction();
        if (action != null) {
            action.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$59(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        View subtitleLayout = ((F2FShareVideoView) aUListenerS213S0100000_29.l0).getSubtitleLayout();
        if (subtitleLayout != null) {
            subtitleLayout.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppHotAtmosphereView miniAppHotAtmosphereView = (MiniAppHotAtmosphereView) aUListenerS213S0100000_29.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        miniAppHotAtmosphereView.f = ((Float) animatedValue).floatValue();
        ((MiniAppHotAtmosphereView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$60(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        View subtitleLayout = ((F2FShareVideoView) aUListenerS213S0100000_29.l0).getSubtitleLayout();
        if (subtitleLayout != null) {
            subtitleLayout.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$61(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        View titleLayout = ((F2FShareVideoView) aUListenerS213S0100000_29.l0).getTitleLayout();
        if (titleLayout != null) {
            titleLayout.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$62(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        View titleLayout = ((F2FShareVideoView) aUListenerS213S0100000_29.l0).getTitleLayout();
        if (titleLayout != null) {
            titleLayout.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$67(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIIL.setTranslationY(fFloatValue);
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIIJJI.setTranslationY(fFloatValue);
    }

    public static final void onAnimationUpdate$68(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIILJJIL.setTranslationX(((Float) animatedValue).floatValue());
        ((AbstractC1375110lmM) aUListenerS213S0100000_29.l0).LJIILJJIL.setAlpha(it.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$69(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        DmtTextView dmtTextView = ((C2253581D2j) aUListenerS213S0100000_29.l0).h;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
        }
        DmtTextView dmtTextView2 = ((C2253581D2j) aUListenerS213S0100000_29.l0).h;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$70(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayout = ((C2253581D2j) aUListenerS213S0100000_29.l0).e;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
        }
        LinearLayout linearLayout2 = ((C2253581D2j) aUListenerS213S0100000_29.l0).e;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$74(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).r;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleX(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).r;
        if (imageView2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            imageView2.setScaleY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$75(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).r;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleX(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).r;
        if (imageView2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            imageView2.setScaleY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$79(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        LinearLayout linearLayout = ((NewMsgTipsUI) aUListenerS213S0100000_29.l0).mNewMessageBgView;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
            linearLayout = null;
        }
        IndicatorExternalsKt.LIZ(linearLayout, iIntValue);
    }

    public static final void onAnimationUpdate$82(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$83(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1361030lPe) aUListenerS213S0100000_29.l0).LIZIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$85(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ContactSelectFragment contactSelectFragment = (ContactSelectFragment) aUListenerS213S0100000_29.l0;
        if (contactSelectFragment.f10825Y) {
            iIntValue = contactSelectFragment.K;
        }
        contactSelectFragment.setPeekHeight(iIntValue);
        ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10822J = iIntValue;
    }

    public static final void onAnimationUpdate$88(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ContactSelectFragment contactSelectFragment = (ContactSelectFragment) aUListenerS213S0100000_29.l0;
        if (contactSelectFragment.f10825Y) {
            iIntValue = contactSelectFragment.K;
        }
        contactSelectFragment.setPeekHeight(iIntValue);
        ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10822J = iIntValue;
    }

    public static final void onAnimationUpdate$9(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Float f;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            GiftMVIPanelView giftMVIPanelView = (GiftMVIPanelView) aUListenerS213S0100000_29.l0;
            float fFloatValue = f.floatValue();
            View view = giftMVIPanelView.LJJ;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = (int) fFloatValue;
            }
            View view2 = giftMVIPanelView.LJJ;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$91(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = ((StreakLabelIconNativeAnimationHelper) aUListenerS213S0100000_29.l0).b;
        if (imageView != null) {
            imageView.setScaleX(fFloatValue);
        }
        ImageView imageView2 = ((StreakLabelIconNativeAnimationHelper) aUListenerS213S0100000_29.l0).b;
        if (imageView2 != null) {
            imageView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$92(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float mBSViewRealHeight = ((BottomSheetNestedLayoutV2) aUListenerS213S0100000_29.l0).getMBSViewRealHeight();
        Function2<? super Float, ? super Float, Unit> function2 = ((BottomSheetNestedLayoutV2) aUListenerS213S0100000_29.l0).x;
        if (function2 != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            function2.invoke(Float.valueOf(mBSViewRealHeight - ((Float) animatedValue).floatValue()), Float.valueOf(mBSViewRealHeight));
        }
    }

    public static final void onAnimationUpdate$94(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ProgressBar progressBar = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJIILJJIL;
        if (progressBar != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            progressBar.setProgress(((Integer) animatedValue).intValue());
        }
        ProfileUserInfoProgressViewHelper profileUserInfoProgressViewHelper = (ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        profileUserInfoProgressViewHelper.LIZIZ(((Integer) animatedValue2).intValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        C1392530mES c1392530mES = ((ScrollingTextView) aUListenerS213S0100000_29.l0).d;
        float animatedFraction = it.getAnimatedFraction();
        Iterator it2 = ((ArrayList) c1392530mES.LIZJ).iterator();
        while (it2.hasNext()) {
            C1392540mET c1392540mET = (C1392540mET) it2.next();
            if (c1392540mET.LJFF.length() != 0) {
                c1392540mET.LJIIIZ = RangesKt___RangesKt.coerceAtMost((int) (animatedFraction / c1392540mET.LJI), c1392540mET.LJFF.length() - 2);
                c1392540mET.LJIIIIZZ = RangesKt___RangesKt.coerceAtMost(r2 - r0, 1.0f) * (-1.0d) * c1392540mET.LIZ.LIZLLL;
                if (c1392540mET.LJ > 0) {
                    float f2 = c1392540mET.LJII;
                    float f3 = c1392540mET.LIZJ;
                    f = ((f2 - f3) * animatedFraction) + f3;
                } else {
                    f = 0.0f;
                }
                c1392540mET.LIZJ = f;
            }
        }
        ((ScrollingTextView) aUListenerS213S0100000_29.l0).requestLayout();
        ((ScrollingTextView) aUListenerS213S0100000_29.l0).invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$109(Y.AUListenerS213S0100000_29 r2, android.animation.ValueAnimator r3) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r1 = r3.getAnimatedValue()
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L4c
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L4c
            int r3 = r1.intValue()
            java.lang.Object r2 = r2.l0
            X.0llq r2 = (X.C1374790llq) r2
            int r0 = r2.LJ
            if (r0 <= r3) goto L1e
            return
        L1e:
            r2.LJ = r3
            android.widget.ProgressBar r0 = r2.LIZ
            if (r0 == 0) goto L27
            r0.setProgress(r3)
        L27:
            android.widget.TextView r1 = r2.LIZIZ
            r0 = 31
            if (r3 < 0) goto L55
            if (r3 >= r0) goto L4d
            r0 = 2131821679(0x7f11046f, float:1.9276108E38)
        L32:
            r1.setText(r0)
            android.widget.TextView r2 = r2.LIZJ
            if (r2 == 0) goto L4c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 37
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
        L4c:
            return
        L4d:
            r0 = 61
            if (r3 >= r0) goto L55
            r0 = 2131821680(0x7f110470, float:1.927611E38)
            goto L32
        L55:
            r0 = 2131821678(0x7f11046e, float:1.9276106E38)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS213S0100000_29.onAnimationUpdate$109(Y.AUListenerS213S0100000_29, android.animation.ValueAnimator):void");
    }

    public static final void onAnimationUpdate$123(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        C1392560mEV c1392560mEV = ((RollingTextView) aUListenerS213S0100000_29.l0).d;
        float animatedFraction = it.getAnimatedFraction();
        Iterator it2 = ((ArrayList) c1392560mEV.LIZJ).iterator();
        while (it2.hasNext()) {
            C1392570mEW c1392570mEW = (C1392570mEW) it2.next();
            if (c1392570mEW.LJFF != c1392570mEW.LJ) {
                c1392570mEW.LJIIIIZZ = (c1392570mEW.LIZ.LIZLLL * animatedFraction * c1392570mEW.LIZJ.getValue()) + (c1392570mEW.LJII * (1.0d - animatedFraction));
                if (c1392570mEW.LJFF > 0) {
                    float f2 = c1392570mEW.LJI;
                    float f3 = c1392570mEW.LIZLLL;
                    f = ((f2 - f3) * animatedFraction) + f3;
                } else {
                    f = 0.0f;
                }
                c1392570mEW.LIZLLL = f;
            }
        }
        ((RollingTextView) aUListenerS213S0100000_29.l0).requestLayout();
        ((RollingTextView) aUListenerS213S0100000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$124(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1398700mOP) aUListenerS213S0100000_29.l0).LIZ.isFakeDragging()) {
            ViewPager2 viewPager2 = ((C1398700mOP) aUListenerS213S0100000_29.l0).LIZ;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            viewPager2.fakeDragBy((iIntValue - r2.LIZJ) * ((C1398700mOP) aUListenerS213S0100000_29.l0).LIZIZ);
        }
        C1398700mOP c1398700mOP = (C1398700mOP) aUListenerS213S0100000_29.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        c1398700mOP.LIZJ = ((Integer) animatedValue2).intValue();
    }

    public static final void onAnimationUpdate$125(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1398700mOP) aUListenerS213S0100000_29.l0).LIZ.isFakeDragging()) {
            ViewPager2 viewPager2 = ((C1398700mOP) aUListenerS213S0100000_29.l0).LIZ;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            viewPager2.fakeDragBy((iIntValue - r2.LIZJ) * ((C1398700mOP) aUListenerS213S0100000_29.l0).LIZIZ);
        }
        C1398700mOP c1398700mOP = (C1398700mOP) aUListenerS213S0100000_29.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        c1398700mOP.LIZJ = ((Integer) animatedValue2).intValue();
    }

    public static final void onAnimationUpdate$7(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = ((TipMVIView) aUListenerS213S0100000_29.l0).LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) value).setAlpha(((Float) animatedValue).floatValue());
        TextView textViewLJIILLIIL = ((TipMVIView) aUListenerS213S0100000_29.l0).LJIILLIIL();
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textViewLJIILLIIL.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$78(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        View view = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).k;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        View view2 = ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).f3265m;
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setAlpha(((Float) animatedValue2).floatValue());
        for (View view3 : ((ViewOnTouchListenerC1362840lSZ) aUListenerS213S0100000_29.l0).n) {
            Object animatedValue3 = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
            view3.setAlpha(((Float) animatedValue3).floatValue());
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = ((TipMVIView) aUListenerS213S0100000_29.l0).LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) value).setAlpha(((Float) animatedValue).floatValue());
        TextView textViewLJIILLIIL = ((TipMVIView) aUListenerS213S0100000_29.l0).LJIILLIIL();
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textViewLJIILLIIL.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$86(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10827t;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = CreateGroupAndShareSelectFragment.S;
                layoutParams.width = (int) (fFloatValue * CreateGroupAndShareSelectFragment.T);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10827t;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$87(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10827t;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = CreateGroupAndShareSelectFragment.S;
                layoutParams.width = (int) (fFloatValue * CreateGroupAndShareSelectFragment.T);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = ((ContactSelectFragment) aUListenerS213S0100000_29.l0).f10827t;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$89(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((CreateGroupAndShareSelectFragment) aUListenerS213S0100000_29.l0).C;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = CreateGroupAndShareSelectFragment.S;
                layoutParams.width = (int) (fFloatValue * CreateGroupAndShareSelectFragment.T);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = ((CreateGroupAndShareSelectFragment) aUListenerS213S0100000_29.l0).C;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$90(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((CreateGroupAndShareSelectFragment) aUListenerS213S0100000_29.l0).C;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = CreateGroupAndShareSelectFragment.S;
                layoutParams.width = (int) (fFloatValue * CreateGroupAndShareSelectFragment.T);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = ((CreateGroupAndShareSelectFragment) aUListenerS213S0100000_29.l0).C;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$96(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII == null) {
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue >= 250) {
            if (iIntValue <= 275) {
                ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII.setAlpha(1 - ((iIntValue - 250) / 25.0f));
                return;
            }
            if (iIntValue <= 275) {
                return;
            }
            if (iIntValue < 300) {
                ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII.setText(R.string.__res_0x7f116e80);
                ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII.setAlpha(0.0f);
            } else {
                if (iIntValue < 300) {
                    return;
                }
                if (iIntValue <= 400) {
                    ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII.setAlpha((iIntValue - 300) / 100.0f);
                } else {
                    ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJII.setAlpha(1.0f);
                }
            }
        }
    }

    public static final void onAnimationUpdate$95(AUListenerS213S0100000_29 aUListenerS213S0100000_29, ValueAnimator animation) {
        View view;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ProfileUserInfoProgressViewHelper profileUserInfoProgressViewHelper = (ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0;
        if (profileUserInfoProgressViewHelper.LIZLLL != null) {
            if (profileUserInfoProgressViewHelper.LJIILIIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCompletedBackTranslateValue");
            }
            View view2 = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LIZLLL;
            float animatedFraction = animation.getAnimatedFraction();
            int[] iArr = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJIILIIL;
            int[] iArr2 = null;
            if (iArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCompletedBackTranslateValue");
                iArr = null;
            }
            view2.setTranslationX(animatedFraction * iArr[0]);
            View view3 = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LIZLLL;
            float animatedFraction2 = animation.getAnimatedFraction();
            int[] iArr3 = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJIILIIL;
            if (iArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCompletedBackTranslateValue");
            } else {
                iArr2 = iArr3;
            }
            view3.setTranslationY(animatedFraction2 * iArr2[1]);
        }
        DuxImageView duxImageView = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJFF;
        if (duxImageView != null) {
            duxImageView.setScaleX(1 - animation.getAnimatedFraction());
        }
        if (iIntValue >= 75 && iIntValue <= 125 && (view = ((ProfileUserInfoProgressViewHelper) aUListenerS213S0100000_29.l0).LJ) != null) {
            view.setAlpha((iIntValue - 75) / 50.0f);
        }
    }
}
