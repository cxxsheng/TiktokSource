package Y;

import X.C0O6E;
import X.C0O6F;
import X.C13DU;
import X.C145L;
import X.C145M;
import X.C146A;
import X.C14CK;
import X.C14H4;
import X.C20213313wG;
import X.C20234413zf;
import X.C20234613zh;
import X.C202500145f;
import X.C202506145l;
import X.C20288214Jx;
import X.C2184851AWa;
import X.C788780Uq9;
import X.InterfaceC1659530tB6;
import X.InterfaceC202502145h;
import X.InterpolatorC1218690hi4;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.insertionad.AdVideoPlayerState;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.NativeButtonTags;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.questionnaire.QuestionHandler;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent;
import com.ss.android.ugc.aweme.homepage.tablandback.TabLandBackCloseReason;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsCardPresenter;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.incentive_social.sendgold.refactor.SendGoldPresenterV2;
import com.ss.ugc.aweme.BtnTriggerStrategy;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AObserverS270S0100000_40 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$7(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        C20234613zh.LLLZLZ((C20234613zh) aObserverS270S0100000_40.l0, (Boolean) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
        }
    }

    public AObserverS270S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$6(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
        feedBottomBtnTemplatePresenter.s = zBooleanValue;
        feedBottomBtnTemplatePresenter.LJJJLIIL(zBooleanValue);
    }

    public static final void onChanged$9(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        C20234413zf c20234413zf = (C20234413zf) aObserverS270S0100000_40.l0;
        int i = C20234413zf.Z;
        c20234413zf.j = (String) obj;
        c20234413zf.nf(false);
    }

    public static final void onChanged$11(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        ((Number) obj).intValue();
        View viewLLII = ((MPFTabLandBackComponent) aObserverS270S0100000_40.l0).LLII();
        if (viewLLII != null) {
            ((MPFTabLandBackComponent) aObserverS270S0100000_40.l0).LLI(viewLLII, TabLandBackCloseReason.INVISIBLE);
        }
    }

    public static final void onChanged$12(AObserverS270S0100000_40 aObserverS270S0100000_40, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((C202500145f) aObserverS270S0100000_40.l0).LLLILZ();
        ((C202500145f) aObserverS270S0100000_40.l0).LLLILZJ();
    }

    public static final void onChanged$15(AObserverS270S0100000_40 aObserverS270S0100000_40, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).V();
        ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).W();
    }

    public static final void onChanged$21(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        C202506145l c202506145l;
        C146A c146a;
        if (((Boolean) obj).booleanValue() && (c202506145l = ((C14CK) aObserverS270S0100000_40.l0).LIZ) != null && (c146a = c202506145l.LJI) != null) {
            c146a.onClick();
        }
    }

    public static final void onChanged$8(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C14H4 c14h4 = (C14H4) aObserverS270S0100000_40.l0;
        c14h4.f4148J = zBooleanValue;
        c14h4.LJJLIIIJ(true);
    }

    public static final void onChanged$0(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aObserverS270S0100000_40.l0).getClass();
        HangoutUtilsKt.LIZ().storeInt("guide_show_times", 0);
        ((BackHotGuidePresenter) aObserverS270S0100000_40.l0).getClass();
        HangoutUtilsKt.LIZ().storeLong("guide_last_time", 0L);
    }

    public static final void onChanged$14(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C202500145f c202500145f = (C202500145f) aObserverS270S0100000_40.l0;
            if (!c202500145f.E && c202500145f.D) {
                ALog.i("LandscapeMLVideoMidAdsCardPresenter", "showCard");
                c202500145f.E = true;
                c202500145f.LLLIILIL(new ALambdaS871S0100000_40(c202500145f, 185), null, true);
                return;
            }
            return;
        }
        ((C202500145f) aObserverS270S0100000_40.l0).LLLIL();
    }

    public static final void onChanged$20(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (C2184851AWa.LIZ(((SendGoldPresenterV2) aObserverS270S0100000_40.l0).LJJIZ())) {
                ((SendGoldPresenterV2) aObserverS270S0100000_40.l0).q.showBtn(AFLambdaS398S0000000_40.get$arr$(136));
            } else {
                ((SendGoldPresenterV2) aObserverS270S0100000_40.l0).q.LIZIZ();
            }
        }
    }

    public static final void onChanged$1(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        Aweme awemeLJJIJLIJ;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        List<Integer> list;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
            if (!feedBottomBtnTemplatePresenter.f9806t && (awemeLJJIJLIJ = feedBottomBtnTemplatePresenter.LJJIJLIJ()) != null && (commonBtnBasicInfoStructLIZ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).q.LIZ(awemeLJJIJLIJ)) != null) {
                FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter2 = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
                BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
                if (btnTriggerStrategy != null && (list = btnTriggerStrategy.triggerActions) != null && list.contains(Integer.valueOf(TriggerStrategy.DIGG.getValue()))) {
                    feedBottomBtnTemplatePresenter2.LJJJZ(TriggerStrategy.DIGG);
                }
            }
        }
    }

    public static final void onChanged$17(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        if (((Boolean) obj).booleanValue()) {
            FeedMLVideoMidAdsCardPresenter feedMLVideoMidAdsCardPresenter = (FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0;
            VideoItemParams videoItemParams = feedMLVideoMidAdsCardPresenter.b;
            if (videoItemParams != null && videoItemParams.getAweme() != null) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = feedMLVideoMidAdsCardPresenter.videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext2.observerForever(feedMLVideoMidAdsCardPresenter);
                }
                feedMLVideoMidAdsCardPresenter.V();
                feedMLVideoMidAdsCardPresenter.W();
                return;
            }
            return;
        }
        FeedMLVideoMidAdsCardPresenter feedMLVideoMidAdsCardPresenter2 = (FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0;
        VideoItemParams videoItemParams2 = feedMLVideoMidAdsCardPresenter2.b;
        if (videoItemParams2 == null || videoItemParams2.getAweme() == null) {
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = feedMLVideoMidAdsCardPresenter2.videoItemParams.mFeedContext;
        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(feedMLVideoMidAdsCardPresenter2);
        }
        feedMLVideoMidAdsCardPresenter2.q = false;
    }

    public static final void onChanged$2(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        Aweme awemeLJJIJLIJ;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        List<Integer> list;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.getSecond()).booleanValue()) {
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
            if (!feedBottomBtnTemplatePresenter.f9806t && (awemeLJJIJLIJ = feedBottomBtnTemplatePresenter.LJJIJLIJ()) != null && (commonBtnBasicInfoStructLIZ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).q.LIZ(awemeLJJIJLIJ)) != null) {
                FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter2 = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
                BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
                if (btnTriggerStrategy != null && (list = btnTriggerStrategy.triggerActions) != null && list.contains(Integer.valueOf(TriggerStrategy.COLLECT.getValue()))) {
                    feedBottomBtnTemplatePresenter2.LJJJZ(TriggerStrategy.COLLECT);
                }
            }
        }
    }

    public static final void onChanged$22(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        C20288214Jx it = (C20288214Jx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringsKt__StringsJVMKt.equals("NativeButton", it.LIZ, true)) {
            C20213313wG c20213313wG = (C20213313wG) aObserverS270S0100000_40.l0;
            c20213313wG.LJJLIIIJJIZ(c20213313wG.A);
            final C20213313wG c20213313wG2 = (C20213313wG) aObserverS270S0100000_40.l0;
            List<NativeButtonTags> list = c20213313wG2.E;
            if (list != null && !list.isEmpty() && (viewGroup = c20213313wG2.B) != null && (layoutParams = viewGroup.getLayoutParams()) != null && layoutParams.width > 0) {
                TagFlowLayout tagFlowLayout = c20213313wG2.C;
                if (tagFlowLayout != null) {
                    final List<NativeButtonTags> list2 = c20213313wG2.E;
                    tagFlowLayout.setAdapter(new C0O6E<NativeButtonTags>(list2) { // from class: X.0YW5
                        @Override // X.C0O6E
                        public final View LIZ(FlowLayout parent, int i, NativeButtonTags nativeButtonTags) throws Throwable {
                            NativeButtonTags tag = nativeButtonTags;
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c20213313wG2.a.getContext()), R.layout.__res_0x7f0d05eb, parent, false);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyw);
                            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyv);
                            if (textView != null) {
                                textView.setText(tag.getPhrase());
                            }
                            if (imageView != null) {
                                if (StringExtKt.isNotNullOrEmpty(tag.getIcon())) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) tag.getIcon());
                                    lightenImageRequestBuilderLoad.with(imageView.getContext());
                                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                                    lightenImageRequestBuilderLoad.callerId("ad_native_button_tag");
                                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08c0
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                            imageView.setVisibility(8);
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                                                imageView.setVisibility(0);
                                                imageView.setImageBitmap(bitmap);
                                            } else {
                                                imageView.setVisibility(8);
                                            }
                                        }
                                    });
                                } else {
                                    imageView.setVisibility(8);
                                }
                            }
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }
                    });
                }
                TagFlowLayout tagFlowLayout2 = c20213313wG2.C;
                if (tagFlowLayout2 != null) {
                    tagFlowLayout2.setOnSelectListener(new C0O6F() { // from class: X.146C
                        @Override // X.C0O6F
                        public final void LIZ(Set<Integer> set) {
                            int i;
                            User author;
                            IAdLogService iAdLogServiceLJI;
                            C19818112Zc c19818112ZcOnAdEventWithRefer;
                            String str;
                            String strOptString;
                            String strOptString2;
                            String strOptString3;
                            C20213313wG c20213313wG3 = c20213313wG2;
                            Aweme aweme = c20213313wG3.a.getAweme();
                            if (aweme != null) {
                                String str2 = "";
                                if (CommonAdDataBaseUtils.LJJIZ(aweme) && (iAdLogServiceLJI = AdLogService.LJI()) != null && (c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("feed_ad", "otherclick", AwemeRawAdExtensions.LIZIZ(aweme), MiPushMessage.KEY_TITLE)) != null) {
                                    if (C193I.LJIIIIZZ(aweme)) {
                                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                                        JSONObject logExtraJSONObject = null;
                                        if (awemeRawAdLIZIZ != null) {
                                            logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
                                        }
                                        Pair[] pairArr = new Pair[4];
                                        if (AwemeAdRankUtilsKt.LIZ(aweme)) {
                                            str = "0";
                                        } else {
                                            str = ProfileManager.VERSION;
                                        }
                                        pairArr[0] = TuplesKt.to("is_soft_ad", str);
                                        if (logExtraJSONObject == null || (strOptString = logExtraJSONObject.optString("playlet_id")) == null) {
                                            strOptString = "";
                                        }
                                        pairArr[1] = TuplesKt.to("series_id", strOptString);
                                        if (logExtraJSONObject == null || (strOptString2 = logExtraJSONObject.optString("author_ies_user_id")) == null) {
                                            strOptString2 = "";
                                        }
                                        pairArr[2] = TuplesKt.to("author_ies_user_id", strOptString2);
                                        if (logExtraJSONObject == null || (strOptString3 = logExtraJSONObject.optString("compilation_id")) == null) {
                                            strOptString3 = "";
                                        }
                                        pairArr[3] = TuplesKt.to("mix_id", strOptString3);
                                        c19818112ZcOnAdEventWithRefer.LIZ(MapsKt__MapsKt.mapOf(pairArr));
                                    }
                                    c19818112ZcOnAdEventWithRefer.LJIIIZ();
                                }
                                InterfaceC1564960qiZ interfaceC1564960qiZLJ = c20213313wG3.a.LJ();
                                C21615119bm c21615119bmLIZLLL = c20213313wG3.a.LIZLLL();
                                String eventType = c20213313wG3.a.getEventType();
                                if (eventType != null) {
                                    str2 = eventType;
                                }
                                if (interfaceC1564960qiZLJ != null && c21615119bmLIZLLL != null) {
                                    if (CommonAdDataBaseUtils.LJJJJJL(str2)) {
                                        i = 34;
                                    } else {
                                        i = 1;
                                    }
                                    if (aweme.isAd() && (author = aweme.getAuthor()) != null && author.isLive()) {
                                        AdOpenUtilsService.LIZ().LJIJJ(aweme, "live_project_detail_show_pid_feed_title");
                                        AdOpenUtilsService.LIZ().LJIIIIZZ(aweme, str2);
                                    }
                                    IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                                    Context context = c20213313wG3.a.getContext();
                                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                                    PageFinder pageFinderVia = PageFinder.via((View) c20213313wG3.C);
                                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                    iAdOpenUtilsServiceLIZ.LJJ(context, aweme, c21615119bmLIZLLL, i, btmSDK.createJumpSourceBtmToken("c70244.d190889", pageFinderVia, null), interfaceC1564960qiZLJ);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public static final void onChanged$3(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        List<Integer> list;
        Pair progress = (Pair) obj;
        Intrinsics.checkNotNullParameter(progress, "progress");
        Aweme awemeLJJIJLIJ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && Intrinsics.areEqual(progress.getSecond(), awemeLJJIJLIJ.getAid())) {
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
            if (!feedBottomBtnTemplatePresenter.f9806t && (commonBtnBasicInfoStructLIZ = feedBottomBtnTemplatePresenter.q.LIZ(awemeLJJIJLIJ)) != null) {
                BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
                Integer numValueOf = null;
                if (btnTriggerStrategy != null) {
                    list = btnTriggerStrategy.triggerActions;
                    numValueOf = Integer.valueOf(btnTriggerStrategy.playProgress);
                } else {
                    list = null;
                }
                FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter2 = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
                if (list != null && numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    TriggerStrategy triggerStrategy = TriggerStrategy.PLAY_PROGRESS;
                    if (list.contains(Integer.valueOf(triggerStrategy.getValue())) && ((Number) progress.getFirst()).floatValue() >= iIntValue) {
                        feedBottomBtnTemplatePresenter2.LJJJZ(triggerStrategy);
                    }
                }
            }
        }
    }

    public static final void onChanged$4(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        String str;
        String str2;
        Aweme awemeLJJIJLIJ;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        List<Integer> list;
        ShareCompleteEvent event = (ShareCompleteEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).f9806t && (str = event.enterFrom) != null && str.length() != 0 && Intrinsics.areEqual(event.enterFrom, ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).h) && (str2 = event.aid) != null && str2.length() != 0 && (awemeLJJIJLIJ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).LJJIJLIJ()) != null && Intrinsics.areEqual(event.aid, awemeLJJIJLIJ.getAid()) && (commonBtnBasicInfoStructLIZ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).q.LIZ(awemeLJJIJLIJ)) != null) {
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
            BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
            if (btnTriggerStrategy != null && (list = btnTriggerStrategy.triggerActions) != null && list.contains(Integer.valueOf(TriggerStrategy.SHARE.getValue()))) {
                feedBottomBtnTemplatePresenter.LJJJZ(TriggerStrategy.SHARE);
            }
        }
    }

    public static final void onChanged$5(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        String followFromAid;
        Aweme awemeLJJIJLIJ;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        List<Integer> list;
        FollowStatus event = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).f9806t && event.isFollowSuccess() && (followFromAid = event.getFollowFromAid()) != null && followFromAid.length() != 0 && (awemeLJJIJLIJ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).LJJIJLIJ()) != null && Intrinsics.areEqual(event.getFollowFromAid(), awemeLJJIJLIJ.getAid())) {
            int followStatus = event.getFollowStatus();
            if ((followStatus != 1 && followStatus != 2 && followStatus != 4) || (commonBtnBasicInfoStructLIZ = ((FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0).q.LIZ(awemeLJJIJLIJ)) == null) {
                return;
            }
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aObserverS270S0100000_40.l0;
            BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
            if (btnTriggerStrategy == null || (list = btnTriggerStrategy.triggerActions) == null || !list.contains(Integer.valueOf(TriggerStrategy.FOLLOW.getValue()))) {
                return;
            }
            feedBottomBtnTemplatePresenter.LJJJZ(TriggerStrategy.FOLLOW);
        }
    }

    public static final void onChanged$10(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        Aweme awemeLJJLIIJ;
        Object objCreateFailure;
        JSONObject jSONObjectOptJSONObject;
        long jOptInt;
        QuestionCache questionnaire = (QuestionCache) obj;
        Intrinsics.checkNotNullParameter(questionnaire, "questionnaire");
        if (questionnaire.LJJLIIJ() != null && (awemeLJJLIIJ = questionnaire.LJJLIIJ()) != null) {
            C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent = (C2FeedQuestionnaireComponent) aObserverS270S0100000_40.l0;
            String strLJJLIIIJLLLLLLLZ = questionnaire.LJJLIIIJLLLLLLLZ();
            long jLongValue = -1;
            if (strLJJLIIIJLLLLLLLZ != null) {
                try {
                    jSONObjectOptJSONObject = new JSONObject(strLJJLIIIJLLLLLLLZ).optJSONObject("0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gro1.mo.que3", "gsta9tithr1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.optInt("SceneCondition") == 10) {
                        jOptInt = jSONObjectOptJSONObject.optInt("TargetThreshold", -1) * 1000;
                    } else {
                        jOptInt = -1;
                    }
                    objCreateFailure = Long.valueOf(jOptInt);
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Long l = (Long) objCreateFailure;
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                }
            }
            c2FeedQuestionnaireComponent.d = jLongValue;
            C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent2 = (C2FeedQuestionnaireComponent) aObserverS270S0100000_40.l0;
            if (c2FeedQuestionnaireComponent2.d >= 0) {
                if (c2FeedQuestionnaireComponent2.c != 0 && System.currentTimeMillis() - c2FeedQuestionnaireComponent2.c >= c2FeedQuestionnaireComponent2.d) {
                    ((C2FeedQuestionnaireComponent) aObserverS270S0100000_40.l0).LJJIIJZLJL(awemeLJJLIIJ);
                    return;
                }
                ((C2FeedQuestionnaireComponent) aObserverS270S0100000_40.l0).LJJIIZI(awemeLJJLIIJ);
                C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent3 = (C2FeedQuestionnaireComponent) aObserverS270S0100000_40.l0;
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c2FeedQuestionnaireComponent3.d - (System.currentTimeMillis() - c2FeedQuestionnaireComponent3.c), 0L);
                Lazy lazy = QuestionHandler.LIZ;
                ((Handler) QuestionHandler.LIZ.getValue()).postDelayed(new C13DU(c2FeedQuestionnaireComponent3), jCoerceAtLeast);
            }
        }
    }

    public static final void onChanged$13(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        AdPlayState value = (AdPlayState) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adPlayStateChange, state: ");
        sb.append(value.name());
        ALog.i("LandscapeMLVideoMidAdsCardPresenter", StringBuilderCache.release(sb));
        switch (C145L.LIZ[value.ordinal()]) {
            case 1:
                InterfaceC202502145h interfaceC202502145h = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h != null) {
                    interfaceC202502145h.LIZIZ(AdVideoPlayerState.PLAY);
                }
                ((C202500145f) aObserverS270S0100000_40.l0).LLLJ();
                return;
            case 2:
                InterfaceC202502145h interfaceC202502145h2 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h2 != null) {
                    interfaceC202502145h2.LIZIZ(AdVideoPlayerState.PLAY_PAUSE);
                }
                ((C202500145f) aObserverS270S0100000_40.l0).LLLJIL();
                return;
            case 3:
                InterfaceC202502145h interfaceC202502145h3 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h3 != null) {
                    interfaceC202502145h3.LIZIZ(AdVideoPlayerState.PLAY_OVER);
                }
                ((C202500145f) aObserverS270S0100000_40.l0).LLLJIL();
                ((C202500145f) aObserverS270S0100000_40.l0).LLLIZZ();
                return;
            case 4:
                InterfaceC202502145h interfaceC202502145h4 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h4 != null) {
                    interfaceC202502145h4.LIZIZ(AdVideoPlayerState.PLAY_FAILED);
                    return;
                }
                return;
            case 5:
                InterfaceC202502145h interfaceC202502145h5 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h5 != null) {
                    interfaceC202502145h5.LIZIZ(AdVideoPlayerState.PLAY_CONTINUE);
                }
                ((C202500145f) aObserverS270S0100000_40.l0).LLLJ();
                return;
            case 6:
                InterfaceC202502145h interfaceC202502145h6 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h6 != null) {
                    interfaceC202502145h6.LIZIZ(AdVideoPlayerState.PLAY_BREAK);
                }
                ((C202500145f) aObserverS270S0100000_40.l0).LLLJIL();
                ((C202500145f) aObserverS270S0100000_40.l0).LLLIZZ();
                return;
            case 7:
                InterfaceC202502145h interfaceC202502145h7 = ((C202500145f) aObserverS270S0100000_40.l0).C;
                if (interfaceC202502145h7 != null) {
                    interfaceC202502145h7.LIZIZ(AdVideoPlayerState.NOT_INIT);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void onChanged$16(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        AdPlayState value = (AdPlayState) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adPlayStateChange, state: ");
        sb.append(value.name());
        ALog.i("FeedMLVideoMidAdsCardPresenter", StringBuilderCache.release(sb));
        switch (C145M.LIZ[value.ordinal()]) {
            case 1:
                InterfaceC202502145h interfaceC202502145h = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h != null) {
                    interfaceC202502145h.LIZIZ(AdVideoPlayerState.PLAY);
                }
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).Y();
                return;
            case 2:
                InterfaceC202502145h interfaceC202502145h2 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h2 != null) {
                    interfaceC202502145h2.LIZIZ(AdVideoPlayerState.PLAY_PAUSE);
                }
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).Z();
                return;
            case 3:
                InterfaceC202502145h interfaceC202502145h3 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h3 != null) {
                    interfaceC202502145h3.LIZIZ(AdVideoPlayerState.PLAY_OVER);
                }
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).Z();
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).X();
                return;
            case 4:
                InterfaceC202502145h interfaceC202502145h4 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h4 != null) {
                    interfaceC202502145h4.LIZIZ(AdVideoPlayerState.PLAY_FAILED);
                    return;
                }
                return;
            case 5:
                InterfaceC202502145h interfaceC202502145h5 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h5 != null) {
                    interfaceC202502145h5.LIZIZ(AdVideoPlayerState.PLAY_CONTINUE);
                }
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).Y();
                return;
            case 6:
                InterfaceC202502145h interfaceC202502145h6 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h6 != null) {
                    interfaceC202502145h6.LIZIZ(AdVideoPlayerState.PLAY_BREAK);
                }
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).Z();
                ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).X();
                return;
            case 7:
                InterfaceC202502145h interfaceC202502145h7 = ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).g;
                if (interfaceC202502145h7 != null) {
                    interfaceC202502145h7.LIZIZ(AdVideoPlayerState.NOT_INIT);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void onChanged$18(AObserverS270S0100000_40 aObserverS270S0100000_40, Object obj) {
        ViewGroup viewGroup;
        Aweme aweme;
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        if (((Boolean) obj).booleanValue()) {
            FeedMLVideoMidAdsCardPresenter feedMLVideoMidAdsCardPresenter = (FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0;
            if (!feedMLVideoMidAdsCardPresenter.n && feedMLVideoMidAdsCardPresenter.h) {
                ALog.i("FeedMLVideoMidAdsCardPresenter", "showCard");
                feedMLVideoMidAdsCardPresenter.n = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(R.id.ih__res_0x7f0a3ad4));
                View view = feedMLVideoMidAdsCardPresenter.a;
                IFeedViewHolder currentViewHolderP = null;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    BarrageCleanModeManager barrageCleanModeManager = feedMLVideoMidAdsCardPresenter.o;
                    VideoItemParams videoItemParams = feedMLVideoMidAdsCardPresenter.b;
                    if (videoItemParams != null) {
                        aweme = videoItemParams.getAweme();
                    } else {
                        aweme = null;
                    }
                    VideoItemParams videoItemParams2 = feedMLVideoMidAdsCardPresenter.b;
                    if (videoItemParams2 != null) {
                        eventType = videoItemParams2.getEventType();
                    } else {
                        eventType = null;
                    }
                    VideoItemParams videoItemParams3 = feedMLVideoMidAdsCardPresenter.b;
                    if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null) {
                        currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                    }
                    barrageCleanModeManager.LIZJ(viewGroup, arrayList, aweme, eventType, currentViewHolderP);
                }
                InterfaceC202502145h interfaceC202502145h = feedMLVideoMidAdsCardPresenter.g;
                if (interfaceC202502145h != null) {
                    interfaceC202502145h.onShow();
                }
                View view2 = feedMLVideoMidAdsCardPresenter.e;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                feedMLVideoMidAdsCardPresenter.T(feedMLVideoMidAdsCardPresenter.e, 540L, new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
                return;
            }
            return;
        }
        ((FeedMLVideoMidAdsCardPresenter) aObserverS270S0100000_40.l0).U();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$19(Y.AObserverS270S0100000_40 r14, java.lang.Object r15) {
        /*
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r0 = r15.booleanValue()
            if (r0 == 0) goto L99
            X.14Gp r4 = X.C20279614Gp.LIZIZ
            java.lang.Object r0 = r14.l0
            X.14Gv r0 = (X.C20280214Gv) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
            r4.getClass()
            java.lang.String r3 = "-1"
            java.lang.String r2 = "group_id"
            if (r5 == 0) goto L54
            androidx.collection.RenamedLruCache<java.lang.String, X.14Gf> r0 = X.C20278814Gh.LIZ
            java.lang.String r1 = r5.getAid()
            r7 = 0
            if (r1 == 0) goto L103
            boolean r0 = com.ss.android.ugc.aweme.juggle.ab.JuggleCloudPileAb.LIZ()
            if (r0 == 0) goto Lf3
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
            X.14Gf r0 = X.C20279014Gj.LIZ(r1, r0)
            int r6 = r0.LIZLLL()
        L38:
            java.lang.String r1 = r5.getAid()
            if (r1 == 0) goto L50
            boolean r0 = com.ss.android.ugc.aweme.juggle.ab.JuggleCloudPileAb.LIZ()
            if (r0 == 0) goto Le3
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
            X.14Gf r0 = X.C20279014Gj.LIZ(r1, r0)
            int r7 = r0.LJ()
        L50:
            if (r6 > 0) goto L9a
            if (r7 > 0) goto L9a
        L54:
            X.14Go r1 = X.C20279514Go.LIZIZ
            java.lang.Object r0 = r14.l0
            X.14Gv r0 = (X.C20280214Gv) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
            java.util.Set r1 = r1.LIZ(r4)
            if (r1 == 0) goto L99
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L99
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            int r0 = kotlin.collections.CollectionsKt.sumOfInt(r1)
            java.lang.String r1 = "only_client_method"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.put(r1, r0)
            if (r4 == 0) goto L87
            java.lang.String r0 = r4.getAid()
            if (r0 == 0) goto L87
            r3 = r0
        L87:
            r5.put(r2, r3)
            java.lang.String r4 = "ocr_reduce_occlusion_method"
            java.lang.String r6 = "com.ss.android.ugc.aweme.pile.ClientOcrPileLog"
            java.lang.String r7 = "com.ss.android.ugc.aweme.pile.ClientOcrPileLog"
            java.lang.String r8 = "log"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
        L99:
            return
        L9a:
            java.util.Set r0 = r4.LIZ(r5)
            if (r0 != 0) goto La4
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
        La4:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            int r4 = kotlin.collections.CollectionsKt.sumOfInt(r0)
            java.lang.String r1 = "ocr_server_method"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r8.put(r1, r0)
            java.lang.String r1 = "ocr_client_method"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r8.put(r1, r0)
            java.lang.String r1 = "texture_server_method"
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r8.put(r1, r0)
            java.lang.String r0 = r5.getAid()
            if (r0 != 0) goto Lcf
            r0 = r3
        Lcf:
            r8.put(r2, r0)
            java.lang.String r7 = "ocr_reduce_occlusion_method"
            java.lang.String r9 = "com.ss.android.ugc.aweme.pile.CloudOcrPileLog"
            java.lang.String r10 = "com.ss.android.ugc.aweme.pile.CloudOcrPileLog"
            java.lang.String r11 = "log"
            java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            goto L54
        Le3:
            androidx.collection.RenamedLruCache<java.lang.String, X.14Gf> r0 = X.C20278814Gh.LIZ
            java.lang.Object r0 = r0.get(r1)
            X.14Gf r0 = (X.InterfaceC20278614Gf) r0
            if (r0 == 0) goto L50
            int r7 = r0.LJ()
            goto L50
        Lf3:
            androidx.collection.RenamedLruCache<java.lang.String, X.14Gf> r0 = X.C20278814Gh.LIZ
            java.lang.Object r0 = r0.get(r1)
            X.14Gf r0 = (X.InterfaceC20278614Gf) r0
            if (r0 == 0) goto L103
            int r6 = r0.LIZLLL()
            goto L38
        L103:
            r6 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS270S0100000_40.onChanged$19(Y.AObserverS270S0100000_40, java.lang.Object):void");
    }
}
