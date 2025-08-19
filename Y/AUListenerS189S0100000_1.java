package Y;

import O.O;
import X.AnonymousClass0404;
import X.C04CP;
import X.C1044620dBJ;
import X.C10949049w;
import X.C1135110fXG;
import X.C1230580i1F;
import X.C1230620i1J;
import X.C1740710vI2;
import X.C1FIV;
import X.C2209891BUi;
import X.C2209901BUj;
import X.C294510BZm;
import X.C597220NNt;
import X.C952603hB;
import X.InterfaceC1133320fUN;
import X.InterfaceC968203jh;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.window.base.view.ECWindowLiveCircleView;
import com.bytedance.android.format.live.preview.background.DiagonalSweepView;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.baseui.TitleMarqueeTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.InviteGuideEffectView;
import com.bytedance.android.live.profit.format.voicechat.view.AlphaMaskView;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdk.common.MatchMarqueeTextView;
import com.bytedance.android.livesdk.common.MatchTitleTextView;
import com.bytedance.android.livesdk.gift.platform.core.ui.SpecialCombView;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelLinkerSeatListView;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelRingView;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder.ChannelMemberListItemViewBinder;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.anchorv3.commentv2.view.CommentExpandableTextView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusLayout;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.FakeLoadingView;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeTitleBarPresenter;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.CustomMarqueeView;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.LunaCustomMarqueeView;
import com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent;
import com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.utils.SmallWindowHelper;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.view.SweepHighLightDuxTextView;
import com.ss.android.ugc.aweme.profile.ui.widget.AvatarLiveCircleView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalScaleAnimHelper;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.LineToRectView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneRecordBtnView;
import com.ss.android.ugc.aweme.trade.goods.view.ShimmerView;
import com.ss.android.ugc.aweme.ug.guide.PlayView;
import com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public class AUListenerS189S0100000_1 implements ValueAnimator.AnimatorUpdateListener {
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
            case 130:
                onAnimationUpdate$130(this, valueAnimator);
                break;
            case 131:
                onAnimationUpdate$131(this, valueAnimator);
                break;
            case 132:
                onAnimationUpdate$132(this, valueAnimator);
                break;
            case 133:
                onAnimationUpdate$133(this, valueAnimator);
                break;
            case 134:
                onAnimationUpdate$134(this, valueAnimator);
                break;
            case 135:
                onAnimationUpdate$135(this, valueAnimator);
                break;
            case 136:
                onAnimationUpdate$136(this, valueAnimator);
                break;
            case 137:
                onAnimationUpdate$137(this, valueAnimator);
                break;
            case 138:
                onAnimationUpdate$138(this, valueAnimator);
                break;
            case 139:
                onAnimationUpdate$139(this, valueAnimator);
                break;
            case 140:
                onAnimationUpdate$140(this, valueAnimator);
                break;
            case 141:
                onAnimationUpdate$141(this, valueAnimator);
                break;
            case 142:
                onAnimationUpdate$142(this, valueAnimator);
                break;
            case 143:
                onAnimationUpdate$143(this, valueAnimator);
                break;
            case 144:
                onAnimationUpdate$144(this, valueAnimator);
                break;
            case 145:
                onAnimationUpdate$145(this, valueAnimator);
                break;
            case 146:
                onAnimationUpdate$146(this, valueAnimator);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onAnimationUpdate$147(this, valueAnimator);
                break;
            case 148:
                onAnimationUpdate$148(this, valueAnimator);
                break;
            case 149:
                onAnimationUpdate$149(this, valueAnimator);
                break;
            case 150:
                onAnimationUpdate$150(this, valueAnimator);
                break;
            case 151:
                onAnimationUpdate$151(this, valueAnimator);
                break;
            case 152:
                onAnimationUpdate$152(this, valueAnimator);
                break;
            case 153:
                onAnimationUpdate$153(this, valueAnimator);
                break;
            case 154:
                onAnimationUpdate$154(this, valueAnimator);
                break;
            case 155:
                onAnimationUpdate$155(this, valueAnimator);
                break;
            case 156:
                onAnimationUpdate$156(this, valueAnimator);
                break;
            case 157:
                onAnimationUpdate$157(this, valueAnimator);
                break;
            case 158:
                onAnimationUpdate$158(this, valueAnimator);
                break;
            case 159:
                onAnimationUpdate$159(this, valueAnimator);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onAnimationUpdate$160(this, valueAnimator);
                break;
            case 161:
                onAnimationUpdate$161(this, valueAnimator);
                break;
            case 162:
                onAnimationUpdate$162(this, valueAnimator);
                break;
            case 163:
                onAnimationUpdate$163(this, valueAnimator);
                break;
            case 164:
                onAnimationUpdate$164(this, valueAnimator);
                break;
            case 165:
                onAnimationUpdate$165(this, valueAnimator);
                break;
            case 166:
                onAnimationUpdate$166(this, valueAnimator);
                break;
            case 167:
                onAnimationUpdate$167(this, valueAnimator);
                break;
            case 168:
                onAnimationUpdate$168(this, valueAnimator);
                break;
            case 169:
                onAnimationUpdate$169(this, valueAnimator);
                break;
            case 170:
                onAnimationUpdate$170(this, valueAnimator);
                break;
            case 171:
                onAnimationUpdate$171(this, valueAnimator);
                break;
            case 172:
                onAnimationUpdate$172(this, valueAnimator);
                break;
            case 173:
                onAnimationUpdate$173(this, valueAnimator);
                break;
            case 174:
                onAnimationUpdate$174(this, valueAnimator);
                break;
            case 175:
                onAnimationUpdate$175(this, valueAnimator);
                break;
            case 176:
                onAnimationUpdate$176(this, valueAnimator);
                break;
            case 177:
                onAnimationUpdate$177(this, valueAnimator);
                break;
            case 178:
                onAnimationUpdate$178(this, valueAnimator);
                break;
            case 179:
                onAnimationUpdate$179(this, valueAnimator);
                break;
            case 180:
                onAnimationUpdate$180(this, valueAnimator);
                break;
            case 181:
                onAnimationUpdate$181(this, valueAnimator);
                break;
            case 182:
                onAnimationUpdate$182(this, valueAnimator);
                break;
            case 183:
                onAnimationUpdate$183(this, valueAnimator);
                break;
            case 184:
                onAnimationUpdate$184(this, valueAnimator);
                break;
            case 185:
                onAnimationUpdate$185(this, valueAnimator);
                break;
            case 186:
                onAnimationUpdate$186(this, valueAnimator);
                break;
            case 187:
                onAnimationUpdate$187(this, valueAnimator);
                break;
            case 188:
                onAnimationUpdate$188(this, valueAnimator);
                break;
            case 189:
                onAnimationUpdate$189(this, valueAnimator);
                break;
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                onAnimationUpdate$190(this, valueAnimator);
                break;
            case 191:
                onAnimationUpdate$191(this, valueAnimator);
                break;
            case 192:
                onAnimationUpdate$192(this, valueAnimator);
                break;
            case 193:
                onAnimationUpdate$193(this, valueAnimator);
                break;
            case 194:
                onAnimationUpdate$194(this, valueAnimator);
                break;
            case 195:
                onAnimationUpdate$195(this, valueAnimator);
                break;
            case 196:
                onAnimationUpdate$196(this, valueAnimator);
                break;
            case 197:
                onAnimationUpdate$197(this, valueAnimator);
                break;
            case 198:
                onAnimationUpdate$198(this, valueAnimator);
                break;
            case 199:
                onAnimationUpdate$199(this, valueAnimator);
                break;
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                onAnimationUpdate$200(this, valueAnimator);
                break;
            case 201:
                onAnimationUpdate$201(this, valueAnimator);
                break;
            case 202:
                onAnimationUpdate$202(this, valueAnimator);
                break;
            case 203:
                onAnimationUpdate$203(this, valueAnimator);
                break;
            case 204:
                onAnimationUpdate$204(this, valueAnimator);
                break;
            case 205:
                onAnimationUpdate$205(this, valueAnimator);
                break;
            case 206:
                onAnimationUpdate$206(this, valueAnimator);
                break;
            case 207:
                onAnimationUpdate$207(this, valueAnimator);
                break;
            case 208:
                onAnimationUpdate$208(this, valueAnimator);
                break;
            case 209:
                onAnimationUpdate$209(this, valueAnimator);
                break;
            case 210:
                onAnimationUpdate$210(this, valueAnimator);
                break;
            case 211:
                onAnimationUpdate$211(this, valueAnimator);
                break;
            case 212:
                onAnimationUpdate$212(this, valueAnimator);
                break;
            case 213:
                onAnimationUpdate$213(this, valueAnimator);
                break;
            case 214:
                onAnimationUpdate$214(this, valueAnimator);
                break;
            case 215:
                onAnimationUpdate$215(this, valueAnimator);
                break;
            case 216:
                onAnimationUpdate$216(this, valueAnimator);
                break;
            case 217:
                onAnimationUpdate$217(this, valueAnimator);
                break;
            case 218:
                onAnimationUpdate$218(this, valueAnimator);
                break;
            case 219:
                onAnimationUpdate$219(this, valueAnimator);
                break;
            case 220:
                onAnimationUpdate$220(this, valueAnimator);
                break;
            case 221:
                onAnimationUpdate$221(this, valueAnimator);
                break;
            case 222:
                onAnimationUpdate$222(this, valueAnimator);
                break;
            case 223:
                onAnimationUpdate$223(this, valueAnimator);
                break;
            case 224:
                onAnimationUpdate$224(this, valueAnimator);
                break;
            case 225:
                onAnimationUpdate$225(this, valueAnimator);
                break;
            case 226:
                onAnimationUpdate$226(this, valueAnimator);
                break;
            case 227:
                onAnimationUpdate$227(this, valueAnimator);
                break;
            case 228:
                onAnimationUpdate$228(this, valueAnimator);
                break;
            case 229:
                onAnimationUpdate$229(this, valueAnimator);
                break;
            case 230:
                onAnimationUpdate$230(this, valueAnimator);
                break;
            case 231:
                onAnimationUpdate$231(this, valueAnimator);
                break;
            case 232:
                onAnimationUpdate$232(this, valueAnimator);
                break;
            case 233:
                onAnimationUpdate$233(this, valueAnimator);
                break;
            case 234:
                onAnimationUpdate$234(this, valueAnimator);
                break;
            case 235:
                onAnimationUpdate$235(this, valueAnimator);
                break;
            case 236:
                onAnimationUpdate$236(this, valueAnimator);
                break;
            case 237:
                onAnimationUpdate$237(this, valueAnimator);
                break;
            case 238:
                onAnimationUpdate$238(this, valueAnimator);
                break;
            case 239:
                onAnimationUpdate$239(this, valueAnimator);
                break;
            case ReportExperiment.MASK_REPORT /* 240 */:
                onAnimationUpdate$240(this, valueAnimator);
                break;
            case 241:
                onAnimationUpdate$241(this, valueAnimator);
                break;
            case 242:
                onAnimationUpdate$242(this, valueAnimator);
                break;
            case 243:
                onAnimationUpdate$243(this, valueAnimator);
                break;
            case 244:
                onAnimationUpdate$244(this, valueAnimator);
                break;
            case 245:
                onAnimationUpdate$245(this, valueAnimator);
                break;
            case 246:
                onAnimationUpdate$246(this, valueAnimator);
                break;
            case 247:
                onAnimationUpdate$247(this, valueAnimator);
                break;
            case 248:
                onAnimationUpdate$248(this, valueAnimator);
                break;
            case 249:
                onAnimationUpdate$249(this, valueAnimator);
                break;
            case 250:
                onAnimationUpdate$250(this, valueAnimator);
                break;
            case 251:
                onAnimationUpdate$251(this, valueAnimator);
                break;
            case 252:
                onAnimationUpdate$252(this, valueAnimator);
                break;
            case 253:
                onAnimationUpdate$253(this, valueAnimator);
                break;
            case 254:
                onAnimationUpdate$254(this, valueAnimator);
                break;
            case 255:
                onAnimationUpdate$255(this, valueAnimator);
                break;
            case 256:
                onAnimationUpdate$256(this, valueAnimator);
                break;
            case 257:
                onAnimationUpdate$257(this, valueAnimator);
                break;
            case 258:
                onAnimationUpdate$258(this, valueAnimator);
                break;
            case 259:
                onAnimationUpdate$259(this, valueAnimator);
                break;
            case 260:
                onAnimationUpdate$260(this, valueAnimator);
                break;
            case 261:
                onAnimationUpdate$261(this, valueAnimator);
                break;
            case 262:
                onAnimationUpdate$262(this, valueAnimator);
                break;
            case 263:
                onAnimationUpdate$263(this, valueAnimator);
                break;
            case 264:
                onAnimationUpdate$264(this, valueAnimator);
                break;
            case 265:
                onAnimationUpdate$265(this, valueAnimator);
                break;
            case 266:
                onAnimationUpdate$266(this, valueAnimator);
                break;
            case 267:
                onAnimationUpdate$267(this, valueAnimator);
                break;
            case 268:
                onAnimationUpdate$268(this, valueAnimator);
                break;
            case 269:
                onAnimationUpdate$269(this, valueAnimator);
                break;
            case 270:
                onAnimationUpdate$270(this, valueAnimator);
                break;
            case 271:
                onAnimationUpdate$271(this, valueAnimator);
                break;
            case 272:
                onAnimationUpdate$272(this, valueAnimator);
                break;
            case 273:
                onAnimationUpdate$273(this, valueAnimator);
                break;
            case 274:
                onAnimationUpdate$274(this, valueAnimator);
                break;
            case 275:
                onAnimationUpdate$275(this, valueAnimator);
                break;
            case 276:
                onAnimationUpdate$276(this, valueAnimator);
                break;
            case 277:
                onAnimationUpdate$277(this, valueAnimator);
                break;
            case 278:
                onAnimationUpdate$278(this, valueAnimator);
                break;
            case 279:
                onAnimationUpdate$279(this, valueAnimator);
                break;
            case 280:
                onAnimationUpdate$280(this, valueAnimator);
                break;
            case 281:
                onAnimationUpdate$281(this, valueAnimator);
                break;
            case 282:
                onAnimationUpdate$282(this, valueAnimator);
                break;
            case 283:
                onAnimationUpdate$283(this, valueAnimator);
                break;
            case 284:
                onAnimationUpdate$284(this, valueAnimator);
                break;
            case 285:
                onAnimationUpdate$285(this, valueAnimator);
                break;
            case 286:
                onAnimationUpdate$286(this, valueAnimator);
                break;
            case 287:
                onAnimationUpdate$287(this, valueAnimator);
                break;
            case 288:
                onAnimationUpdate$288(this, valueAnimator);
                break;
            case 289:
                onAnimationUpdate$289(this, valueAnimator);
                break;
            case 290:
                onAnimationUpdate$290(this, valueAnimator);
                break;
            case 291:
                onAnimationUpdate$291(this, valueAnimator);
                break;
            case 292:
                onAnimationUpdate$292(this, valueAnimator);
                break;
            case 293:
                onAnimationUpdate$293(this, valueAnimator);
                break;
            case 294:
                onAnimationUpdate$294(this, valueAnimator);
                break;
            case 295:
                onAnimationUpdate$295(this, valueAnimator);
                break;
            case 296:
                onAnimationUpdate$296(this, valueAnimator);
                break;
            case 297:
                onAnimationUpdate$297(this, valueAnimator);
                break;
            case 298:
                onAnimationUpdate$298(this, valueAnimator);
                break;
            case 299:
                onAnimationUpdate$299(this, valueAnimator);
                break;
            case 300:
                onAnimationUpdate$300(this, valueAnimator);
                break;
            case 301:
                onAnimationUpdate$301(this, valueAnimator);
                break;
            case 302:
                onAnimationUpdate$302(this, valueAnimator);
                break;
            case 303:
                onAnimationUpdate$303(this, valueAnimator);
                break;
            case 304:
                onAnimationUpdate$304(this, valueAnimator);
                break;
            case 305:
                onAnimationUpdate$305(this, valueAnimator);
                break;
            case 306:
                onAnimationUpdate$306(this, valueAnimator);
                break;
            case 307:
                onAnimationUpdate$307(this, valueAnimator);
                break;
            case 308:
                onAnimationUpdate$308(this, valueAnimator);
                break;
            case 309:
                onAnimationUpdate$309(this, valueAnimator);
                break;
            case 310:
                onAnimationUpdate$310(this, valueAnimator);
                break;
            case 311:
                onAnimationUpdate$311(this, valueAnimator);
                break;
            case 312:
                onAnimationUpdate$312(this, valueAnimator);
                break;
            case 313:
                onAnimationUpdate$313(this, valueAnimator);
                break;
            case 314:
                onAnimationUpdate$314(this, valueAnimator);
                break;
            case 315:
                onAnimationUpdate$315(this, valueAnimator);
                break;
            case 316:
                onAnimationUpdate$316(this, valueAnimator);
                break;
            case 317:
                onAnimationUpdate$317(this, valueAnimator);
                break;
            case 318:
                onAnimationUpdate$318(this, valueAnimator);
                break;
            case 319:
                onAnimationUpdate$319(this, valueAnimator);
                break;
            case 320:
                onAnimationUpdate$320(this, valueAnimator);
                break;
            case 321:
                onAnimationUpdate$321(this, valueAnimator);
                break;
            case 322:
                onAnimationUpdate$322(this, valueAnimator);
                break;
            case 323:
                onAnimationUpdate$323(this, valueAnimator);
                break;
            case 324:
                onAnimationUpdate$324(this, valueAnimator);
                break;
            case 325:
                onAnimationUpdate$325(this, valueAnimator);
                break;
            case 326:
                onAnimationUpdate$326(this, valueAnimator);
                break;
            case 327:
                onAnimationUpdate$327(this, valueAnimator);
                break;
            case 328:
                onAnimationUpdate$328(this, valueAnimator);
                break;
            case 329:
                onAnimationUpdate$329(this, valueAnimator);
                break;
            case 330:
                onAnimationUpdate$330(this, valueAnimator);
                break;
            case 331:
                onAnimationUpdate$331(this, valueAnimator);
                break;
            case 332:
                onAnimationUpdate$332(this, valueAnimator);
                break;
            case 333:
                onAnimationUpdate$333(this, valueAnimator);
                break;
            case 334:
                onAnimationUpdate$334(this, valueAnimator);
                break;
            case 335:
                onAnimationUpdate$335(this, valueAnimator);
                break;
            case 336:
                onAnimationUpdate$336(this, valueAnimator);
                break;
            case 337:
                onAnimationUpdate$337(this, valueAnimator);
                break;
            case 338:
                onAnimationUpdate$338(this, valueAnimator);
                break;
            case 339:
                onAnimationUpdate$339(this, valueAnimator);
                break;
            case 340:
                onAnimationUpdate$340(this, valueAnimator);
                break;
            case 341:
                onAnimationUpdate$341(this, valueAnimator);
                break;
            case 342:
                onAnimationUpdate$342(this, valueAnimator);
                break;
            case 343:
                onAnimationUpdate$343(this, valueAnimator);
                break;
            case 344:
                onAnimationUpdate$344(this, valueAnimator);
                break;
            case 345:
                onAnimationUpdate$345(this, valueAnimator);
                break;
            case 346:
                onAnimationUpdate$346(this, valueAnimator);
                break;
            case 347:
                onAnimationUpdate$347(this, valueAnimator);
                break;
            case 348:
                onAnimationUpdate$348(this, valueAnimator);
                break;
            case 349:
                onAnimationUpdate$349(this, valueAnimator);
                break;
            case 350:
                onAnimationUpdate$350(this, valueAnimator);
                break;
            case 351:
                onAnimationUpdate$351(this, valueAnimator);
                break;
            case 352:
                onAnimationUpdate$352(this, valueAnimator);
                break;
            case 353:
                onAnimationUpdate$353(this, valueAnimator);
                break;
            case 354:
                onAnimationUpdate$354(this, valueAnimator);
                break;
            case 355:
                onAnimationUpdate$355(this, valueAnimator);
                break;
            case 356:
                onAnimationUpdate$356(this, valueAnimator);
                break;
            case 357:
                onAnimationUpdate$357(this, valueAnimator);
                break;
            case 358:
                onAnimationUpdate$358(this, valueAnimator);
                break;
            case 359:
                onAnimationUpdate$359(this, valueAnimator);
                break;
            case 360:
                onAnimationUpdate$360(this, valueAnimator);
                break;
            case 361:
                onAnimationUpdate$361(this, valueAnimator);
                break;
            case 362:
                onAnimationUpdate$362(this, valueAnimator);
                break;
            case 363:
                onAnimationUpdate$363(this, valueAnimator);
                break;
            case 364:
                onAnimationUpdate$364(this, valueAnimator);
                break;
            case 365:
                onAnimationUpdate$365(this, valueAnimator);
                break;
            case 366:
                onAnimationUpdate$366(this, valueAnimator);
                break;
            case 367:
                onAnimationUpdate$367(this, valueAnimator);
                break;
            case 368:
                onAnimationUpdate$368(this, valueAnimator);
                break;
            case 369:
                onAnimationUpdate$369(this, valueAnimator);
                break;
            case 370:
                onAnimationUpdate$370(this, valueAnimator);
                break;
            case 371:
                onAnimationUpdate$371(this, valueAnimator);
                break;
            case 372:
                onAnimationUpdate$372(this, valueAnimator);
                break;
            case 373:
                onAnimationUpdate$373(this, valueAnimator);
                break;
            case 374:
                onAnimationUpdate$374(this, valueAnimator);
                break;
            case 375:
                onAnimationUpdate$375(this, valueAnimator);
                break;
            case 376:
                onAnimationUpdate$376(this, valueAnimator);
                break;
            case 377:
                onAnimationUpdate$377(this, valueAnimator);
                break;
            case 378:
                onAnimationUpdate$378(this, valueAnimator);
                break;
            case 379:
                onAnimationUpdate$379(this, valueAnimator);
                break;
            case 380:
                onAnimationUpdate$380(this, valueAnimator);
                break;
            case 381:
                onAnimationUpdate$381(this, valueAnimator);
                break;
            case 382:
                onAnimationUpdate$382(this, valueAnimator);
                break;
            case 383:
                onAnimationUpdate$383(this, valueAnimator);
                break;
            case 384:
                onAnimationUpdate$384(this, valueAnimator);
                break;
            case 385:
                onAnimationUpdate$385(this, valueAnimator);
                break;
            case 386:
                onAnimationUpdate$386(this, valueAnimator);
                break;
            case 387:
                onAnimationUpdate$387(this, valueAnimator);
                break;
            case 388:
                onAnimationUpdate$388(this, valueAnimator);
                break;
            case 389:
                onAnimationUpdate$389(this, valueAnimator);
                break;
            case 390:
                onAnimationUpdate$390(this, valueAnimator);
                break;
            case 391:
                onAnimationUpdate$391(this, valueAnimator);
                break;
            case 392:
                onAnimationUpdate$392(this, valueAnimator);
                break;
            case 393:
                onAnimationUpdate$393(this, valueAnimator);
                break;
            case 394:
                onAnimationUpdate$394(this, valueAnimator);
                break;
            case 395:
                onAnimationUpdate$395(this, valueAnimator);
                break;
            case 396:
                onAnimationUpdate$396(this, valueAnimator);
                break;
            case 397:
                onAnimationUpdate$397(this, valueAnimator);
                break;
            case 398:
                onAnimationUpdate$398(this, valueAnimator);
                break;
        }
    }

    public AUListenerS189S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$222(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(animation);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        textView.setTextColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Drawable drawable = (Drawable) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        drawable.setTint(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$101(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$102(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object parent = ((View) aUListenerS189S0100000_1.l0).getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).invalidate();
    }

    public static final void onAnimationUpdate$104(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$105(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$106(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$108(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayout = (LinearLayout) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        linearLayout.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$110(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$111(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        IHomeBottomTabAbility iHomeBottomTabAbility = (IHomeBottomTabAbility) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        iHomeBottomTabAbility.gb(((Float) animatedValue).floatValue(), "SwitchFragmentAnimUtils");
    }

    public static final void onAnimationUpdate$119(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ImageView) aUListenerS189S0100000_1.l0).setRotation(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$12(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$120(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$122(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$123(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$124(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$13(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$134(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$135(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$136(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$137(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$138(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$139(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$140(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setTranslationY(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$141(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$142(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null && (view = (View) aUListenerS189S0100000_1.l0) != null) {
            view.setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$143(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null && (view = (View) aUListenerS189S0100000_1.l0) != null) {
            view.setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$144(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setTranslationY(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$147(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$149(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Task.call(new ACallableS101S0200000_1((RelativeLayout) aUListenerS189S0100000_1.l0, animation, 2), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onAnimationUpdate$151(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(1.0f - ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$158(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (iIntValue >= 0 && iIntValue <= 640) {
            ((ECWindowLiveCircleView) aUListenerS189S0100000_1.l0).setFraction((iIntValue * 1.0f) / 640.0f);
        }
    }

    public static final void onAnimationUpdate$160(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$161(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$162(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$168(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        recyclerView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$169(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS189S0100000_1.l0;
        if (recyclerView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            recyclerView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$170(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS189S0100000_1.l0;
        if (recyclerView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            recyclerView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$175(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$176(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$177(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$179(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ImageView imageView = (ImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setRotation(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$18(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C952603hB c952603hB = (C952603hB) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c952603hB.LIZIZ = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$185(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$186(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$189(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function2.invoke(null, animatedValue);
    }

    public static final void onAnimationUpdate$19(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C952603hB c952603hB = (C952603hB) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c952603hB.LIZJ = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$190(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Float f = (Float) value.getAnimatedValue();
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$195(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue() * 0.01f);
    }

    public static final void onAnimationUpdate$198(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimate) {
        Intrinsics.checkNotNullParameter(valueAnimate, "valueAnimate");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = valueAnimate.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$199(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((CompilationRecommendPageComponent) aUListenerS189S0100000_1.l0).f11301m;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        ConstraintLayout constraintLayout = (ConstraintLayout) aUListenerS189S0100000_1.l0;
        if (constraintLayout != null) {
            constraintLayout.setAlpha(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$200(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((CompilationRecommendUIPresenter) aUListenerS189S0100000_1.l0).getView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$201(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((CompilationRecommendUIPresenter) aUListenerS189S0100000_1.l0).getView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$202(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$203(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$204(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$205(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$208(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SweepHighLightDuxTextView sweepHighLightDuxTextView = (SweepHighLightDuxTextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        sweepHighLightDuxTextView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$209(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SweepHighLightDuxTextView sweepHighLightDuxTextView = (SweepHighLightDuxTextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        sweepHighLightDuxTextView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$21(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setTranslationX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$210(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SweepHighLightDuxTextView sweepHighLightDuxTextView = (SweepHighLightDuxTextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        sweepHighLightDuxTextView.setGradientOffset(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$211(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$212(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$213(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$214(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$215(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$216(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        textView.setTextColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$220(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
    }

    public static final void onAnimationUpdate$221(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$235(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$238(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$240(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        SmartImageView smartImageView = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).H;
        if (smartImageView != null) {
            IndicatorExternalsKt.LIZ(smartImageView, iIntValue);
        }
    }

    public static final void onAnimationUpdate$242(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$245(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$246(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$247(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$250(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$251(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$252(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$253(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$254(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$255(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$256(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$257(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$258(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$259(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$26(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            InviteGuideEffectView inviteGuideEffectView = (InviteGuideEffectView) aUListenerS189S0100000_1.l0;
            inviteGuideEffectView.c = f.floatValue();
            inviteGuideEffectView.invalidate();
        }
    }

    public static final void onAnimationUpdate$261(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$262(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() > 0.9f) {
            ((LottieAnimationView) aUListenerS189S0100000_1.l0).setAlpha(0.0f);
        }
    }

    public static final void onAnimationUpdate$263(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$267(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        PlayView playView = (PlayView) aUListenerS189S0100000_1.l0;
        playView.n = (-playView.f) * fFloatValue;
        playView.invalidate();
    }

    public static final void onAnimationUpdate$269(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        marginLayoutParams.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$27(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((InviteGuideEffectView) aUListenerS189S0100000_1.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$270(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$271(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$272(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$273(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$274(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$277(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$278(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$279(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$280(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$283(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            lottieAnimationView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$286(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            lottieAnimationView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$289(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$290(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            lottieAnimationView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$292(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            lottieAnimationView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$295(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$296(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$297(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$298(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$299(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$300(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$303(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$304(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$307(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$308(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$309(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$310(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$313(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$314(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$315(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$316(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$317(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$318(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$326(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$328(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$330(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$332(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$334(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$335(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ImageView) aUListenerS189S0100000_1.l0).setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$336(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        if (((View) aUListenerS189S0100000_1.l0).getVisibility() != 0) {
            ((View) aUListenerS189S0100000_1.l0).setVisibility(0);
        }
    }

    public static final void onAnimationUpdate$337(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$338(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$341(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$344(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(it.getAnimatedFraction()));
    }

    public static final void onAnimationUpdate$345(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        View view = (View) aUListenerS189S0100000_1.l0;
        view.setX(pointF.x);
        view.setY(pointF.y);
    }

    public static final void onAnimationUpdate$348(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$35(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$353(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C10949049w c10949049w = (C10949049w) aUListenerS189S0100000_1.l0;
        c10949049w.g = fFloatValue / c10949049w.a;
        c10949049w.invalidate();
    }

    public static final void onAnimationUpdate$354(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$355(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$356(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$357(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$36(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$361(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        CustomMarqueeView customMarqueeView = (CustomMarqueeView) aUListenerS189S0100000_1.l0;
        customMarqueeView.d = animatedFraction;
        customMarqueeView.invalidate();
    }

    public static final void onAnimationUpdate$362(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        LunaCustomMarqueeView lunaCustomMarqueeView = (LunaCustomMarqueeView) aUListenerS189S0100000_1.l0;
        lunaCustomMarqueeView.d = animatedFraction;
        lunaCustomMarqueeView.invalidate();
    }

    public static final void onAnimationUpdate$364(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setTranslationX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$365(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        recyclerView.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$368(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$37(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$372(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MDMarqueeView) aUListenerS189S0100000_1.l0).setMCurrentAnimPercent(it.getAnimatedFraction());
        ((MDMarqueeView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$373(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue > 0) {
            ((TeenScrollMentionTextView) aUListenerS189S0100000_1.l0).setHeight(iIntValue);
        }
    }

    public static final void onAnimationUpdate$377(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        marginLayoutParams.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$378(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$38(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((Function1) aUListenerS189S0100000_1.l0).invoke(Integer.valueOf(((Integer) animatedValue).intValue()));
    }

    public static final void onAnimationUpdate$380(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$384(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((View) aUListenerS189S0100000_1.l0).setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$386(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$388(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$39(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$392(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$393(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$394(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        FrameLayout frameLayout = (FrameLayout) aUListenerS189S0100000_1.l0;
        if (frameLayout != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$395(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Intrinsics.checkNotNull(valueAnimator.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        ((FrameLayout) aUListenerS189S0100000_1.l0).setTranslationX(((Integer) r1).intValue());
    }

    public static final void onAnimationUpdate$396(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Intrinsics.checkNotNull(valueAnimator.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        ((View) aUListenerS189S0100000_1.l0).setTranslationX(((Integer) r1).intValue());
    }

    public static final void onAnimationUpdate$397(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$398(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((FilterContainerView) aUListenerS189S0100000_1.l0).scrollTo(((Integer) animatedValue).intValue(), 0);
    }

    public static final void onAnimationUpdate$40(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$43(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((View) aUListenerS189S0100000_1.l0).getBackground().setTint(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$44(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        HSImageView hSImageView = (HSImageView) aUListenerS189S0100000_1.l0;
        hSImageView.setX(pointF.x);
        hSImageView.setY(pointF.y);
    }

    public static final void onAnimationUpdate$50(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$51(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function2.invoke(null, animatedValue);
    }

    public static final void onAnimationUpdate$52(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS189S0100000_1.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function2.invoke(null, animatedValue);
    }

    public static final void onAnimationUpdate$57(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$58(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(animatedValue);
    }

    public static final void onAnimationUpdate$63(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$64(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$65(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$66(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$67(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$68(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$69(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$75(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$93(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdBonusLayout adBonusLayout = (AdBonusLayout) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        adBonusLayout.setCurrentBlingTranslation(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$96(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$97(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            C1044620dBJ.LJJJLL(view, ((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = ((InterfaceC968203jh) aUListenerS189S0100000_1.l0).LIZ();
        if (viewLIZ != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            viewLIZ.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$100(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$103(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(((Float) animatedValue).floatValue()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.pu.loc2.IMLocationConstraintLayout$getCircleAnimator$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void onAnimationUpdate$107(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue > 0) {
            ((TextView) aUListenerS189S0100000_1.l0).getLayoutParams().height = iIntValue;
            ((TextView) aUListenerS189S0100000_1.l0).requestLayout();
        }
    }

    public static final void onAnimationUpdate$109(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ViewGroup) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams2.bottomMargin = (int) (-DuxUnitExtensionKt.dp2px(((Float) animatedValue).floatValue()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ViewGroup) aUListenerS189S0100000_1.l0, layoutParams2);
    }

    public static final void onAnimationUpdate$11(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$112(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        View containerView = ((ITopTabAbility) aUListenerS189S0100000_1.l0).getContainerView();
        if (containerView != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            containerView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$114(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((CardView) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((CardView) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$115(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((ImageView) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(iIntValue);
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ImageView) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$116(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((CardView) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((CardView) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$117(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((ImageView) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(iIntValue);
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ImageView) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$118(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((View) aUListenerS189S0100000_1.l0).getLayoutParams().height = ((Integer) animatedValue).intValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$121(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$125(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        TextView textViewVV = ((F2FFragmentV2) aUListenerS189S0100000_1.l0).vV();
        if (textViewVV != null) {
            textViewVV.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$126(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$127(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        View view;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue > 0.0f && (view = (View) ((WeakReference) aUListenerS189S0100000_1.l0).get()) != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$128(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        ScrollMentionTextView scrollMentionTextView;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue > 0 && (scrollMentionTextView = (ScrollMentionTextView) ((WeakReference) aUListenerS189S0100000_1.l0).get()) != null) {
            scrollMentionTextView.setHeight(iIntValue);
        }
    }

    public static final void onAnimationUpdate$129(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        View view;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue > 0 && (view = (View) ((WeakReference) aUListenerS189S0100000_1.l0).get()) != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iIntValue);
        }
    }

    public static final void onAnimationUpdate$130(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
        if (iIntValue == 0) {
            ((View) aUListenerS189S0100000_1.l0).setVisibility(8);
        }
    }

    public static final void onAnimationUpdate$131(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$132(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1230580i1F) aUListenerS189S0100000_1.l0).z;
        if (viewGroup != null) {
            viewGroup.setAlpha(1 - fFloatValue);
        }
        FakeLoadingView fakeLoadingView = ((C1230580i1F) aUListenerS189S0100000_1.l0).u;
        if (fakeLoadingView != null) {
            fakeLoadingView.setAlpha(1 - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$133(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1230620i1J) aUListenerS189S0100000_1.l0).E;
        if (viewGroup != null) {
            viewGroup.setAlpha(1 - fFloatValue);
        }
        ViewGroup viewGroup2 = ((C1230620i1J) aUListenerS189S0100000_1.l0).C;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1 - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$145(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.width = (int) ((Float) animatedValue).floatValue();
        ((LinearLayout) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$146(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.width = (int) ((Float) animatedValue).floatValue();
        ((LinearLayout) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$148(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$15(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.pro14.pre.ut.ECProductCardFunctionUtils$getDisappearAnimator$alphaAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$150(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (View view : (List) aUListenerS189S0100000_1.l0) {
            if (view != null) {
                view.setAlpha(1.0f - fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$152(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$153(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            View view = (View) aUListenerS189S0100000_1.l0;
            int iIntValue = num.intValue();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iIntValue;
                }
                view.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$154(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((AnonymousClass0404) aUListenerS189S0100000_1.l0).getLayoutParams().height = ((Integer) animatedValue).intValue();
        ((AnonymousClass0404) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$155(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((TemplateTagView) aUListenerS189S0100000_1.l0, R.id.kfb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = iIntValue;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams());
        }
    }

    public static final void onAnimationUpdate$156(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$157(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$159(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$163(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Object animatedValue = p0.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        View view = (View) aUListenerS189S0100000_1.l0;
        view.getLayoutParams().height = ((Integer) animatedValue).intValue();
        view.requestLayout();
    }

    public static final void onAnimationUpdate$164(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null && textView.getVisibility() == 0) {
            ((TextView) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$165(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        DuxBadgeView duxBadgeView;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DuxBadgeView duxBadgeView2 = (DuxBadgeView) aUListenerS189S0100000_1.l0;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0 && (duxBadgeView = (DuxBadgeView) aUListenerS189S0100000_1.l0) != null) {
            duxBadgeView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$166(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        DuxBadgeView duxBadgeView;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DuxBadgeView duxBadgeView2 = (DuxBadgeView) aUListenerS189S0100000_1.l0;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0 && (duxBadgeView = (DuxBadgeView) aUListenerS189S0100000_1.l0) != null) {
            duxBadgeView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$167(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((RecyclerView) aUListenerS189S0100000_1.l0).getVisibility() == 0 && (recyclerView = (RecyclerView) aUListenerS189S0100000_1.l0) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            recyclerView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DiagonalSweepView diagonalSweepView = (DiagonalSweepView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        diagonalSweepView.e = ((Float) animatedValue).floatValue();
        ((DiagonalSweepView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$171(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() > 0 && (layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams()) != null) {
            View view = (View) aUListenerS189S0100000_1.l0;
            layoutParams.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void onAnimationUpdate$172(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() > 0 && (layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams()) != null) {
            View view = (View) aUListenerS189S0100000_1.l0;
            layoutParams.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void onAnimationUpdate$178(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$180(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ImageView imageView = (ImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setScaleX(((Float) animatedValue).floatValue());
        ImageView imageView2 = (ImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$181(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$182(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$187(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RemoteImageView remoteImageView = (RemoteImageView) aUListenerS189S0100000_1.l0;
        if (remoteImageView != null) {
            remoteImageView.setScaleX(fFloatValue);
        }
        RemoteImageView remoteImageView2 = (RemoteImageView) aUListenerS189S0100000_1.l0;
        if (remoteImageView2 != null) {
            remoteImageView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$188(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        simpleDraweeView.setScaleX(((Float) animatedValue).floatValue());
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        simpleDraweeView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$191(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<View> list = ((LandscapeTitleBarPresenter) aUListenerS189S0100000_1.l0).u;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$192(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ProgressBar) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((ProgressBar) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$193(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ProgressBar) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.width = (int) ((Float) animatedValue).floatValue();
        ((ProgressBar) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$194(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((LottieAnimationView) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams2 = ((LottieAnimationView) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        layoutParams2.width = (int) ((Float) animatedValue2).floatValue();
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$196(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() * 0.01f;
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$197(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() * 0.01f;
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C952603hB c952603hB = (C952603hB) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c952603hB.LIZLLL = ((Float) animatedValue).floatValue();
        C952603hB c952603hB2 = (C952603hB) aUListenerS189S0100000_1.l0;
        c952603hB2.LIZ.invoke(Float.valueOf(c952603hB2.LIZIZ), Float.valueOf(((C952603hB) aUListenerS189S0100000_1.l0).LIZJ), Float.valueOf(((C952603hB) aUListenerS189S0100000_1.l0).LIZLLL));
    }

    public static final void onAnimationUpdate$206(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = SmallWindowHelper.LIZ;
        if (iIntValue > SmallWindowHelper.LIZIZ) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$207(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        }
    }

    public static final void onAnimationUpdate$217(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$218(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) fFloatValue;
        }
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$219(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$22(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) fFloatValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void onAnimationUpdate$223(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((FrameLayout) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$224(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = (FrameLayout) aUListenerS189S0100000_1.l0;
        Intrinsics.checkNotNull(frameLayout);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    public static final void onAnimationUpdate$225(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((FrameLayout) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$226(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = (FrameLayout) aUListenerS189S0100000_1.l0;
        Intrinsics.checkNotNull(frameLayout);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    public static final void onAnimationUpdate$227(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxImageView duxImageView = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJFF;
        if (duxImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxImageView.setAlpha(((Float) animatedValue).floatValue());
        }
        View view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(1 - ((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$228(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            if (!Float.isNaN(fFloatValue) && (view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI) != null) {
                view.setScaleY(fFloatValue);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ut.SearchAiOriginalScaleAnimHelper$getHeightAnimator$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
    }

    public static final void onAnimationUpdate$229(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            if (!Float.isNaN(fFloatValue) && (duxImageView = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJFF) != null) {
                duxImageView.setScaleY(fFloatValue);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ut.SearchAiOriginalScaleAnimHelper$getHeightAnimator$2", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$230(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        final float fLIZ = ViewUtilsKt.LIZ(((Float) animatedValue).floatValue());
        Drawable drawable = new Drawable(fLIZ) { // from class: X.0Wpv
            public final float LIZ;
            public final Paint LIZIZ;
            public final RectF LIZJ;
            public final Rect LIZLLL;
            public ColorStateList LJ;
            public PorterDuffColorFilter LJFF;
            public ColorStateList LJI;
            public PorterDuff.Mode LJII = PorterDuff.Mode.SRC_IN;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            static {
                Math.cos(Math.toRadians(45.0d));
            }

            @Override // android.graphics.drawable.Drawable
            public final boolean isStateful() {
                ColorStateList colorStateList = this.LJI;
                if (colorStateList == null) {
                    return false;
                }
                if (!colorStateList.isStateful()) {
                    ColorStateList colorStateList2 = this.LJ;
                    if (colorStateList2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                        colorStateList2 = null;
                    }
                    if (!colorStateList2.isStateful() && !super.isStateful()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
                this.LIZIZ.setAlpha(i);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LIZIZ.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public final void getOutline(Outline outline) {
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(this.LIZLLL, this.LIZ);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setTintList(ColorStateList colorStateList) {
                this.LJI = colorStateList;
                this.LJFF = LIZ(colorStateList, this.LJII);
                invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable
            public final void setTintMode(PorterDuff.Mode mode) {
                this.LJII = mode;
                this.LJFF = LIZ(this.LJI, mode);
                invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable
            public final void onBoundsChange(Rect bounds) {
                Intrinsics.checkNotNullParameter(bounds, "bounds");
                super.onBoundsChange(bounds);
                this.LIZJ.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                this.LIZLLL.set(bounds);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                boolean z;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Paint paint = this.LIZIZ;
                if (this.LJFF != null && paint.getColorFilter() == null) {
                    paint.setColorFilter(this.LJFF);
                    z = true;
                } else {
                    z = false;
                }
                RectF rectF = this.LIZJ;
                float f = this.LIZ;
                canvas.drawRoundRect(rectF, f, f, paint);
                if (z) {
                    paint.setColorFilter(null);
                }
            }

            {
                this.LIZ = fLIZ;
                Paint paint = new Paint(5);
                this.LIZIZ = paint;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
                Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
                this.LJ = colorStateListValueOf;
                ColorStateList colorStateList = null;
                int[] state = getState();
                ColorStateList colorStateList2 = this.LJ;
                if (colorStateList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                } else {
                    colorStateList = colorStateList2;
                }
                paint.setColor(colorStateListValueOf.getColorForState(state, colorStateList.getDefaultColor()));
                this.LIZJ = new RectF();
                this.LIZLLL = new Rect();
            }

            @Override // android.graphics.drawable.Drawable
            public final boolean onStateChange(int[] stateSet) {
                boolean z;
                PorterDuff.Mode mode;
                Intrinsics.checkNotNullParameter(stateSet, "stateSet");
                ColorStateList colorStateList = this.LJ;
                ColorStateList colorStateList2 = null;
                if (colorStateList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                    colorStateList = null;
                }
                ColorStateList colorStateList3 = this.LJ;
                if (colorStateList3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                } else {
                    colorStateList2 = colorStateList3;
                }
                int colorForState = colorStateList.getColorForState(stateSet, colorStateList2.getDefaultColor());
                if (colorForState != this.LIZIZ.getColor()) {
                    z = true;
                    this.LIZIZ.setColor(colorForState);
                } else {
                    z = false;
                }
                ColorStateList colorStateList4 = this.LJI;
                if (colorStateList4 != null && (mode = this.LJII) != null) {
                    this.LJFF = LIZ(colorStateList4, mode);
                    return true;
                }
                return z;
            }

            public final PorterDuffColorFilter LIZ(ColorStateList colorStateList, PorterDuff.Mode mode) {
                if (colorStateList != null && mode != null) {
                    return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
                }
                return null;
            }
        };
        View view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI;
        if (view != null) {
            view.setBackground(drawable);
            view.setClipToOutline(true);
            view.setElevation(0.0f);
        }
    }

    public static final void onAnimationUpdate$231(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            if (!Float.isNaN(fFloatValue) && (view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI) != null) {
                view.setScaleX(fFloatValue);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ut.SearchAiOriginalScaleAnimHelper$getWidthAnimator$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
    }

    public static final void onAnimationUpdate$232(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            if (!Float.isNaN(fFloatValue) && (duxImageView = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJFF) != null) {
                duxImageView.setScaleX(fFloatValue);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ut.SearchAiOriginalScaleAnimHelper$getWidthAnimator$2", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
    }

    public static final void onAnimationUpdate$233(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxImageView duxImageView = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJFF;
        if (duxImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxImageView.setTranslationX(((Float) animatedValue).floatValue());
        }
        View view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationX(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$234(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxImageView duxImageView = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJFF;
        if (duxImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxImageView.setTranslationY(((Float) animatedValue).floatValue());
        }
        View view = ((SearchAiOriginalScaleAnimHelper) aUListenerS189S0100000_1.l0).LJI;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$236(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setScaleX(((Float) animatedValue).floatValue());
        ImageView imageView2 = (ImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$24(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator arg0) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        Object animatedValue = arg0.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aUListenerS189S0100000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$244(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int i = ((ViewGroup) aUListenerS189S0100000_1.l0).getLayoutParams().height;
        Object animatedValue = animation.getAnimatedValue();
        if (!(animatedValue instanceof Integer) || i != ((Number) animatedValue).intValue()) {
            ViewGroup.LayoutParams layoutParams = ((ViewGroup) aUListenerS189S0100000_1.l0).getLayoutParams();
            Object animatedValue2 = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue2).intValue();
            ((ViewGroup) aUListenerS189S0100000_1.l0).requestLayout();
        }
    }

    public static final void onAnimationUpdate$248(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$249(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LineToRectView lineToRectView = (LineToRectView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lineToRectView.b = ((Float) animatedValue).floatValue();
        ((LineToRectView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$25(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            TitleMarqueeTextView.FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = ((TitleMarqueeTextView) aUListenerS189S0100000_1.l0).scrollView;
            if (fadingEdgeHorizontalScrollView != null) {
                fadingEdgeHorizontalScrollView.scrollTo(iIntValue, 0);
            }
        }
    }

    public static final void onAnimationUpdate$260(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aUListenerS189S0100000_1.l0;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) aUListenerS189S0100000_1.l0;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$265(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$266(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ShimmerView shimmerView = (ShimmerView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        shimmerView.b = ((Float) animatedValue).floatValue();
        ((ShimmerView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$268(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aUListenerS189S0100000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$275(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$276(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$28(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C294510BZm) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        if (fFloatValue == 0.0f) {
            ViewParent parent = ((C294510BZm) aUListenerS189S0100000_1.l0).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (C294510BZm) aUListenerS189S0100000_1.l0);
            }
        }
    }

    public static final void onAnimationUpdate$281(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$282(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$284(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$285(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$287(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$288(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((C294510BZm) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams2.bottomMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((C294510BZm) aUListenerS189S0100000_1.l0, layoutParams2);
    }

    public static final void onAnimationUpdate$291(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$293(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$294(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS189S0100000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$30(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((C294510BZm) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams2.rightMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((C294510BZm) aUListenerS189S0100000_1.l0, layoutParams2);
    }

    public static final void onAnimationUpdate$301(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$302(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$305(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$306(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$311(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$312(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = (TextView) aUListenerS189S0100000_1.l0;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = (TextView) aUListenerS189S0100000_1.l0;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$32(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$320(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        TextView expandSubTitleView;
        TextView expandTitleView;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
        if (coinPendantView != null && (expandTitleView = coinPendantView.getExpandTitleView()) != null) {
            expandTitleView.setAlpha(fFloatValue);
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
        if (coinPendantView2 != null && (expandSubTitleView = coinPendantView2.getExpandSubTitleView()) != null) {
            expandSubTitleView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$321(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        ImageView expandTimerMask$coin_release;
        TextView expandTimerTextView$coin_release;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
        if (coinPendantView != null && (expandTimerTextView$coin_release = coinPendantView.getExpandTimerTextView$coin_release()) != null) {
            expandTimerTextView$coin_release.setAlpha(fFloatValue);
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
        if (coinPendantView2 != null && (expandTimerMask$coin_release = coinPendantView2.getExpandTimerMask$coin_release()) != null) {
            expandTimerMask$coin_release.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$322(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            CoinPendantManager coinPendantManager = (CoinPendantManager) aUListenerS189S0100000_1.l0;
            float fFloatValue = f.floatValue();
            C04CP c04cp = coinPendantManager.U;
            if (c04cp != null) {
                c04cp.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$323(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            CoinPendantView coinPendantView = (CoinPendantView) aUListenerS189S0100000_1.l0;
            float fFloatValue = f.floatValue();
            View edgeBackground = coinPendantView.getEdgeBackground();
            if (edgeBackground != null) {
                edgeBackground.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$324(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            CoinPendantView coinPendantView = (CoinPendantView) aUListenerS189S0100000_1.l0;
            float fFloatValue = f.floatValue();
            View edgeBackground = coinPendantView.getEdgeBackground();
            if (edgeBackground != null) {
                edgeBackground.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$327(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$329(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$331(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        if (fFloatValue == 0.0f) {
            ((View) aUListenerS189S0100000_1.l0).setVisibility(8);
        }
    }

    public static final void onAnimationUpdate$333(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = ((ViewGroup) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        ((ViewGroup) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$34(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AlphaMaskView alphaMaskView = (AlphaMaskView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        alphaMaskView.b = ((Float) animatedValue).floatValue();
        ((AlphaMaskView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$340(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$342(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(animation.getAnimatedFraction()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.du.pa.ani2.AnimController$getContainerEnterAnim$2", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$343(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Result.m1866constructorimpl((Unit) ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(animation.getAnimatedFraction())));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.du.pa.ani2.AnimController$getContainerExitAnim$2", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$346(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$347(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$349(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ViewGroup) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
        ((ViewGroup) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$350(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gradientView: ");
        sb.append(valueAnimator.getAnimatedValue());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS189S0100000_1.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$351(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liftDialogPanel: ");
        sb.append(valueAnimator.getAnimatedValue());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMExtKt.setHeight((View) aUListenerS189S0100000_1.l0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$352(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$358(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        View view = (View) aUListenerS189S0100000_1.l0;
        Intrinsics.checkNotNullParameter(view, "$view");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$359(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$360(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$363(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$366(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = 1.0f - ((Float) animatedValue).floatValue();
        ((ImageView) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((ImageView) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
        ((ImageView) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$367(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
        }
    }

    public static final void onAnimationUpdate$369(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((View) aUListenerS189S0100000_1.l0).getLayoutParams().height = Integer.parseInt(animation.getAnimatedValue().toString());
        ((View) aUListenerS189S0100000_1.l0).getLayoutParams().width = Integer.parseInt(animation.getAnimatedValue().toString()) + UtilityKotlinExtentionsKt.LIZJ(20);
    }

    public static final void onAnimationUpdate$374(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue > 0) {
            View view = (View) aUListenerS189S0100000_1.l0;
            view.setPadding(view.getPaddingLeft(), ((View) aUListenerS189S0100000_1.l0).getPaddingTop(), ((View) aUListenerS189S0100000_1.l0).getPaddingRight(), iIntValue);
        }
    }

    public static final void onAnimationUpdate$375(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            ((C2209891BUi) aUListenerS189S0100000_1.l0).LIZIZ(((Float) animatedValue).floatValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.FeedProductCardDislikeAnimateView$run$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("FeedProductCardDislikeAnimateView update: ", e.getMessage()));
        }
    }

    public static final void onAnimationUpdate$376(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            ((C2209901BUj) aUListenerS189S0100000_1.l0).LIZIZ(((Float) animatedValue).floatValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.FeedProductEnterMallAnimateView$run$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("FeedProductEnterMallAnimateView update animate, ", e.getMessage()));
        }
    }

    public static final void onAnimationUpdate$379(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$381(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((LottieAnimationView) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$382(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (!Intrinsics.areEqual(((View) aUListenerS189S0100000_1.l0).getTag(), Boolean.TRUE)) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$383(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (!Intrinsics.areEqual(((View) aUListenerS189S0100000_1.l0).getTag(), Boolean.TRUE)) {
            ((View) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$385(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$387(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$389(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$390(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it1) {
        Intrinsics.checkNotNullParameter(it1, "it1");
        Object animatedValue = it1.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it = ((ArrayList) aUListenerS189S0100000_1.l0).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$391(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it1) {
        Intrinsics.checkNotNullParameter(it1, "it1");
        Object animatedValue = it1.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it = ((ArrayList) aUListenerS189S0100000_1.l0).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                view.setAlpha(1 - fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$41(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            MarqueeTextView.FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = ((MarqueeTextView) aUListenerS189S0100000_1.l0).scrollView;
            if (fadingEdgeHorizontalScrollView != null) {
                fadingEdgeHorizontalScrollView.scrollTo(iIntValue, 0);
            }
        }
    }

    public static final void onAnimationUpdate$42(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            MatchTitleTextView realTextView = ((MatchMarqueeTextView) aUListenerS189S0100000_1.l0).getRealTextView();
            if (realTextView != null) {
                realTextView.scrollTo(iIntValue, 0);
            }
        }
    }

    public static final void onAnimationUpdate$48(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((List) aUListenerS189S0100000_1.l0).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$49(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((List) aUListenerS189S0100000_1.l0).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$53(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ViewGroup.LayoutParams layoutParams = ((CommentExpandableTextView) aUListenerS189S0100000_1.l0).getLayoutParams();
            layoutParams.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((CommentExpandableTextView) aUListenerS189S0100000_1.l0, layoutParams);
        }
    }

    public static final void onAnimationUpdate$59(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((RecyclerView.ViewHolder) aUListenerS189S0100000_1.l0).itemView.setAlpha(((Float) animatedValue).floatValue());
        ((RecyclerView.ViewHolder) aUListenerS189S0100000_1.l0).itemView.postInvalidate();
    }

    public static final void onAnimationUpdate$62(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C597220NNt) aUListenerS189S0100000_1.l0).itemView.getLayoutParams().height = ((Integer) animatedValue).intValue();
        ((C597220NNt) aUListenerS189S0100000_1.l0).itemView.requestLayout();
    }

    public static final void onAnimationUpdate$7(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((C1135110fXG) aUListenerS189S0100000_1.l0).setExtendWidth(iIntValue);
        Iterator<InterfaceC1133320fUN> it = ((C1135110fXG) aUListenerS189S0100000_1.l0).q.iterator();
        while (it.hasNext()) {
            it.next().LJFF(iIntValue);
        }
    }

    public static final void onAnimationUpdate$70(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(animation.getAnimatedFraction()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.po.ui.AnimController$getContainerEnterAnim$2", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$71(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Result.m1866constructorimpl((Unit) ((Function1) aUListenerS189S0100000_1.l0).invoke(Float.valueOf(animation.getAnimatedFraction())));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.po.ui.AnimController$getContainerExitAnim$2$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$72(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$73(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue).intValue();
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue2).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    public static final void onAnimationUpdate$74(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        for (View view : (List) aUListenerS189S0100000_1.l0) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$76(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((List) aUListenerS189S0100000_1.l0).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$77(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$78(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((List) aUListenerS189S0100000_1.l0).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$79(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$8(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((C1135110fXG) aUListenerS189S0100000_1.l0).setExtendWidth(iIntValue);
        Iterator<InterfaceC1133320fUN> it = ((C1135110fXG) aUListenerS189S0100000_1.l0).p.iterator();
        while (it.hasNext()) {
            it.next().LJFF(iIntValue);
        }
    }

    public static final void onAnimationUpdate$80(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it2 = ((List) aUListenerS189S0100000_1.l0).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$81(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        ((RelativeLayout) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$82(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = (SmartImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartImageView.setScaleX(((Float) animatedValue).floatValue());
        SmartImageView smartImageView2 = (SmartImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        smartImageView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$83(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$84(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((FrameLayout) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$85(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.bytedance.locallife.pdp.view.ShimmerView shimmerView = (com.bytedance.locallife.pdp.view.ShimmerView) aUListenerS189S0100000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        shimmerView.b = ((Float) animatedValue).floatValue();
        ((com.bytedance.locallife.pdp.view.ShimmerView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$86(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Float fValueOf = Float.valueOf(Float.parseFloat(it.getAnimatedValue().toString()));
            if (fValueOf != null) {
                fValueOf.floatValue();
                View view = (View) aUListenerS189S0100000_1.l0;
                if (view != null) {
                    view.setAlpha(fValueOf.floatValue());
                }
            }
        } catch (NumberFormatException unused) {
        }
    }

    public static final void onAnimationUpdate$87(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        Drawable background = ((View) aUListenerS189S0100000_1.l0).getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(iIntValue);
        }
    }

    public static final void onAnimationUpdate$88(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$89(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        Drawable background = ((View) aUListenerS189S0100000_1.l0).getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(iIntValue);
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((ImageView) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((ImageView) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$90(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((View) aUListenerS189S0100000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$91(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$92(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, marginLayoutParams);
    }

    public static final void onAnimationUpdate$94(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aUListenerS189S0100000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$95(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                layoutParams.height = (int) ((Float) animatedValue).floatValue();
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aUListenerS189S0100000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        View view3 = (View) aUListenerS189S0100000_1.l0;
        if (view3 != null) {
            view3.requestLayout();
        }
    }

    public static final void onAnimationUpdate$98(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        layoutParams.height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$99(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams);
    }

    public AUListenerS189S0100000_1(TextView textView, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case 40:
            case 107:
            case 216:
            case 279:
            case 280:
            case 281:
            case 282:
            case 299:
            case 300:
            case 301:
            case 302:
            case 309:
            case 310:
            case 311:
            case 312:
                this.l0 = textView;
                break;
            default:
                this.l0 = textView;
                break;
        }
    }

    public static final void onAnimationUpdate$113(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.SearchGridCommodityFragment$addCartSuccessAnim$1$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
            float f = (fFloatValue * 0.04f) + 0.96f;
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleX(f);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleY(f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.pro14.pre.ut.ECProductCardFunctionUtils$getAppearAnimator$alphaAnimtor$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$173(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Float f;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
            int iFloatValue = (int) (31 * f.floatValue());
            float fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f) * f.floatValue();
            ShadowLinearLayout shadowLinearLayout = (ShadowLinearLayout) aUListenerS189S0100000_1.l0;
            if (shadowLinearLayout != null) {
                shadowLinearLayout.f = fDip2Px;
                shadowLinearLayout.k = iFloatValue;
                shadowLinearLayout.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$174(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS189S0100000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                layoutParams.width = (int) (((Float) animatedValue).floatValue() * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = (View) aUListenerS189S0100000_1.l0;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$183(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RemoteImageView remoteImageView = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView.setScaleX(((Float) animatedValue).floatValue());
        RemoteImageView remoteImageView2 = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView2.setScaleY(((Float) animatedValue2).floatValue());
        RemoteImageView remoteImageView3 = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView3.setAlpha(((Float) animatedValue3).floatValue());
    }

    public static final void onAnimationUpdate$184(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RemoteImageView remoteImageView = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView.setScaleX(((Float) animatedValue).floatValue());
        RemoteImageView remoteImageView2 = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView2.setScaleY(((Float) animatedValue2).floatValue());
        RemoteImageView remoteImageView3 = (RemoteImageView) aUListenerS189S0100000_1.l0;
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        remoteImageView3.setAlpha(((Float) animatedValue3).floatValue());
    }

    public static final void onAnimationUpdate$237(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.rib.ECSearchShoppingCartPresenter$addCartSuccessAnim$1$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public static final void onAnimationUpdate$239(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView != null) {
            textView.setAlpha(1.0f - fFloatValue);
        }
        TextView textView2 = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView2 != null) {
            textView2.setTranslationY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue);
        }
    }

    public static final void onAnimationUpdate$241(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
        TextView textView2 = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView2 != null) {
            float f = 16;
            textView2.setTranslationY((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public static final void onAnimationUpdate$243(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Float fValueOf;
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
        TextView textView2 = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView2 != null) {
            if (fFloatValue < 0.7f) {
                f = (fFloatValue * 85.7f) - 50.0f;
            } else {
                f = 10.0f - ((fFloatValue - 0.7f) * 33.3f);
            }
            textView2.setTranslationX(f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiSugTextView animation, alpha=");
        TextView textView3 = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        Float fValueOf2 = null;
        if (textView3 != null) {
            fValueOf = Float.valueOf(textView3.getAlpha());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append(" translationX=");
        TextView textView4 = ((ECAISearchEditView) aUListenerS189S0100000_1.l0).G;
        if (textView4 != null) {
            fValueOf2 = Float.valueOf(textView4.getTranslationX());
        }
        sb.append(fValueOf2);
        StringBuilderCache.release(sb);
    }

    public static final void onAnimationUpdate$264(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceCloneRecordBtnView voiceCloneRecordBtnView = (VoiceCloneRecordBtnView) aUListenerS189S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        voiceCloneRecordBtnView.d = 1.0f - ((Float) animatedValue).floatValue();
        Paint paint = ((VoiceCloneRecordBtnView) aUListenerS189S0100000_1.l0).c;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        paint.setAlpha(((int) (1 - ((Float) animatedValue2).floatValue())) * 255);
        ((VoiceCloneRecordBtnView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$31(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C294510BZm) aUListenerS189S0100000_1.l0).setAlpha(fFloatValue);
        ((C294510BZm) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((C294510BZm) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
        if (fFloatValue == 0.0f) {
            ViewParent parent = ((C294510BZm) aUListenerS189S0100000_1.l0).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (C294510BZm) aUListenerS189S0100000_1.l0);
            }
        }
    }

    public static final void onAnimationUpdate$325(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            ImageView imageView = ((CoinPendantView) aUListenerS189S0100000_1.l0).M;
            if (imageView != null) {
                Object animatedValue = value.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                imageView.setAlpha(((Float) animatedValue).floatValue());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.pen1.CoinPendantView$setLottieInner$1$1$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("CoinPendantView", "placeHolderRedView alpha wrong " + th);
        }
    }

    public static final void onAnimationUpdate$339(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator v) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS189S0100000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS189S0100000_1.l0).setScaleY(fFloatValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update, view.visibility=");
        sb.append(((View) aUListenerS189S0100000_1.l0).getVisibility());
        sb.append(", alpha=");
        sb.append(((View) aUListenerS189S0100000_1.l0).getAlpha());
        sb.append(", layer_loading=");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aUListenerS189S0100000_1.l0, R.id.n_n);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public static final void onAnimationUpdate$370(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((View) aUListenerS189S0100000_1.l0).getLayoutParams() instanceof FrameLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            try {
                layoutParams2.width = Integer.parseInt(animation.getAnimatedValue().toString());
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.ut.PlaybackItemCardAnimatorPresenter$shrinkProductCardView$2", "onAnimationUpdate", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$371(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((View) aUListenerS189S0100000_1.l0).getLayoutParams() instanceof FrameLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = ((View) aUListenerS189S0100000_1.l0).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            try {
                layoutParams2.height = Integer.parseInt(animation.getAnimatedValue().toString());
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.ut.PlaybackItemCardAnimatorPresenter$shrinkProductCardView$3", "onAnimationUpdate", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS189S0100000_1.l0, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$45(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        float f;
        float f2;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        double d = animatedFraction;
        if (d <= 0.1d) {
            f = -animatedFraction;
            f2 = 1.1f;
        } else if (d <= 0.3333d) {
            f = animatedFraction * 0.4286f;
            f2 = 0.9571f;
        } else if (d <= 0.4333d) {
            f = -animatedFraction;
            f2 = 1.4333f;
        } else if (d <= 0.6667d) {
            f = animatedFraction * 0.4286f;
            f2 = 0.8143f;
        } else if (d <= 0.7667d) {
            f = -animatedFraction;
            f2 = 1.76667f;
        } else {
            f = animatedFraction * 0.4286f;
            f2 = 0.6714f;
        }
        float f3 = f + f2;
        ((SpecialCombView) aUListenerS189S0100000_1.l0).setScaleX(f3);
        ((SpecialCombView) aUListenerS189S0100000_1.l0).setScaleY(f3);
        ((SpecialCombView) aUListenerS189S0100000_1.l0).invalidate();
    }

    public static final void onAnimationUpdate$54(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.BottomButtonComponent$doScaleAnimationV1$1$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$55(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot28.CartAnimationManager$doAddCartThrowAnimationOld$1$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$56(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((View) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((View) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((View) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.PdpAddCartAnimationV1$startAnimationImpl$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((View) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$60(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.NewAddCartMotionHelper$newAddCartMotion$expandAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$61(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleX(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setScaleY(pointF.x);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setAlpha(pointF.y);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.NewAddCartMotionHelper$newAddCartMotion$scaleAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS189S0100000_1.l0).setVisibility(4);
        }
    }

    public AUListenerS189S0100000_1(ImageView imageView, int i) {
        this.$t = i;
        switch (i) {
            case 9:
            case 115:
            case 117:
            case 119:
            case 151:
            case 179:
            case 180:
            case 236:
            case 334:
            case 335:
            case 366:
                this.l0 = imageView;
                break;
            default:
                this.l0 = imageView;
                break;
        }
    }

    public static final void onAnimationUpdate$319(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        TextView expandSubTitleView;
        TextView expandTitleView;
        TextView expandSubTitleView2;
        TextView expandTitleView2;
        TextView expandSubTitleView3;
        TextView expandTitleView3;
        Intrinsics.checkNotNullParameter(animation, "animation");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (coinPendantView != null && (expandTitleView3 = coinPendantView.getExpandTitleView()) != null) {
            layoutParams = expandTitleView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
            if (coinPendantView2 != null && (expandSubTitleView3 = coinPendantView2.getExpandSubTitleView()) != null) {
                layoutParams2 = expandSubTitleView3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                CoinPendantView coinPendantView3 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                if (coinPendantView3 != null && (expandTitleView2 = coinPendantView3.getExpandTitleView()) != null) {
                    layoutParams3 = expandTitleView2.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                CoinPendantView coinPendantView4 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                if (coinPendantView4 != null && (expandSubTitleView2 = coinPendantView4.getExpandSubTitleView()) != null) {
                    layoutParams4 = expandSubTitleView2.getLayoutParams();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                CoinPendantView coinPendantView5 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                if (coinPendantView5 != null && coinPendantView5.getCurrentFloatingState() == 1) {
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(iIntValue);
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(iIntValue);
                    }
                } else {
                    CoinPendantView coinPendantView6 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                    if (coinPendantView6 != null && coinPendantView6.getCurrentFloatingState() == 2) {
                        if (marginLayoutParams != null) {
                            marginLayoutParams.setMarginEnd(iIntValue);
                        }
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.setMarginEnd(iIntValue);
                        }
                    }
                }
                CoinPendantView coinPendantView7 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                if (coinPendantView7 != null && (expandTitleView = coinPendantView7.getExpandTitleView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandTitleView, marginLayoutParams);
                }
                CoinPendantView coinPendantView8 = ((CoinAnimatorHelper) aUListenerS189S0100000_1.l0).r;
                if (coinPendantView8 != null && (expandSubTitleView = coinPendantView8.getExpandSubTitleView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandSubTitleView, marginLayoutParams2);
                }
            }
        }
    }

    public static final void onAnimationUpdate$46(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        double d;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        double d2 = 0.8f;
        if (fFloatValue >= 0.5f) {
            d = fFloatValue;
        } else {
            d = 1.0f - fFloatValue;
        }
        float f = (float) (d2 + (d * 0.2d));
        ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).f.setScaleX(f);
        ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).f.setScaleY(f);
        ChannelRingView channelRingView = ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).g;
        channelRingView.c = fFloatValue;
        channelRingView.d.setStrokeWidth(channelRingView.a * fFloatValue);
        channelRingView.invalidate();
        float f2 = (float) (((1.0f - fFloatValue) * 0.3d) + 0.9d);
        ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).g.setScaleX(f2);
        ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).g.setScaleY(f2);
        ((ChannelMemberListItemViewBinder.ItemViewHolder) aUListenerS189S0100000_1.l0).g.setAlpha((float) (fFloatValue * 0.5d));
    }

    public static final void onAnimationUpdate$47(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator it) {
        double d;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        double d2 = 0.8f;
        if (fFloatValue >= 0.5f) {
            d = fFloatValue;
        } else {
            d = 1.0f - fFloatValue;
        }
        float f = (float) (d2 + (d * 0.2d));
        ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).i.setScaleX(f);
        ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).i.setScaleY(f);
        ChannelRingView channelRingView = ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).j;
        channelRingView.c = fFloatValue;
        channelRingView.d.setStrokeWidth(channelRingView.a * fFloatValue);
        channelRingView.invalidate();
        float f2 = (float) (((1.0f - fFloatValue) * 0.3d) + 0.9d);
        ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).j.setScaleX(f2);
        ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).j.setScaleY(f2);
        ((ChannelLinkerSeatListView) aUListenerS189S0100000_1.l0).j.setAlpha((float) (fFloatValue * 0.5d));
    }

    public static final void onAnimationUpdate$6(AUListenerS189S0100000_1 aUListenerS189S0100000_1, ValueAnimator animation) {
        LiveCircleView liveCircleView;
        AvatarLiveCircleView avatarLiveCircleView;
        AvatarLiveCircleView avatarLiveCircleView2;
        AvatarLiveCircleView avatarLiveCircleView3;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (((C1FIV) aUListenerS189S0100000_1.l0).LIZLLL instanceof AvatarLiveCircleView) {
            float animatedFraction = animation.getAnimatedFraction();
            if (animatedFraction <= 0.5f) {
                View view = ((C1FIV) aUListenerS189S0100000_1.l0).LIZLLL;
                if ((view instanceof AvatarLiveCircleView) && (avatarLiveCircleView3 = (AvatarLiveCircleView) view) != null) {
                    avatarLiveCircleView3.setAlphaFraction((animatedFraction / 0.5f) * 0.7f);
                }
            } else {
                View view2 = ((C1FIV) aUListenerS189S0100000_1.l0).LIZLLL;
                if ((view2 instanceof AvatarLiveCircleView) && (avatarLiveCircleView = (AvatarLiveCircleView) view2) != null) {
                    avatarLiveCircleView.setAlphaFraction(0.7f - (((animatedFraction - 0.5f) / 0.5f) * 0.7f));
                }
            }
            if (iIntValue >= 0 && iIntValue < 801) {
                float f = (iIntValue * 1.0f) / 800;
                View view3 = ((C1FIV) aUListenerS189S0100000_1.l0).LIZLLL;
                if ((view3 instanceof AvatarLiveCircleView) && (avatarLiveCircleView2 = (AvatarLiveCircleView) view3) != null) {
                    avatarLiveCircleView2.setFraction(f);
                }
            }
        }
        View view4 = ((C1FIV) aUListenerS189S0100000_1.l0).LIZLLL;
        if ((view4 instanceof LiveCircleView) && iIntValue >= 0 && iIntValue < 641) {
            float f2 = (iIntValue * 1.0f) / 640;
            if ((view4 instanceof LiveCircleView) && (liveCircleView = (LiveCircleView) view4) != null) {
                liveCircleView.setFraction(f2);
            }
        }
    }

    public AUListenerS189S0100000_1(View view, int i) {
        this.$t = i;
        switch (i) {
            case 11:
            case 12:
            case 13:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 24:
            case 32:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case 50:
            case 56:
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 72:
            case 73:
            case 75:
            case 77:
            case 79:
            case 83:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 94:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 104:
            case 105:
            case 106:
            case 110:
            case 118:
            case 120:
            case BuildConfig.VERSION_CODE /* 121 */:
            case 122:
            case 123:
            case 124:
            case 126:
            case 130:
            case 131:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 148:
            case 152:
            case 153:
            case 156:
            case 157:
            case 158:
            case 159:
            case BalanceExecutionNormalLow.ID /* 160 */:
            case 161:
            case 162:
            case 163:
            case 171:
            case 172:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 181:
            case 182:
            case 185:
            case 186:
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
            case 195:
            case 196:
            case 197:
            case 198:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 217:
            case 218:
            case 219:
            case 221:
            case 235:
            case 245:
            case 246:
            case 248:
            case 255:
            case 259:
            case 265:
            case 268:
            case 269:
            case 270:
            case 271:
            case 272:
            case 274:
            case 275:
            case 276:
            case 277:
            case 289:
            case 296:
            case 297:
            case 304:
            case 305:
            case 306:
            case 307:
            case 313:
            case 318:
            case 326:
            case 327:
            case 328:
            case 329:
            case 330:
            case 331:
            case 332:
            case 336:
            case 337:
            case 338:
            case 339:
            case 340:
            case 341:
            case 346:
            case 347:
            case 348:
            case 351:
            case 352:
            case 359:
            case 360:
            case 363:
            case 364:
            case 367:
            case 368:
            case 369:
            case 370:
            case 371:
            case 374:
            case 377:
            case 382:
            case 383:
            case 384:
            case 385:
            case 386:
            case 387:
            case 388:
            case 389:
            case 392:
            case 393:
            case 396:
            case 397:
                this.l0 = view;
                break;
            default:
                this.l0 = view;
                break;
        }
    }
}
