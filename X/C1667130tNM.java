package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionMobManager;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionRootLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionnaireType;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667130tNM implements InterfaceC1667190tNS {
    public static final Map<String, Boolean> LJJIIJ = new LinkedHashMap();
    public final MonitorScrollFrameLayout LIZ;
    public final FrameLayout LIZIZ;
    public final VideoItemParams LIZJ;
    public final QuestionnaireStruct LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Context LJI;
    public final C1666310tM2 LJII;
    public final AbstractC1666290tM0 LJIIIIZZ;
    public final QuestionMobManager LJIIIZ;
    public final QuestionRootLayout LJIIJ;
    public final VideoPinchViewContainer LJIIJJI;
    public final VideoSurfaceHolderImpl LJIIL;
    public final BulletContainerView LJIILIIL;
    public final C1666330tM4 LJIILJJIL;
    public final C1666330tM4 LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public float LJIJJ;
    public final String LJIJJLI;
    public long LJIL;
    public final C1667180tNR LJJ;
    public final String LJJI;
    public IKitViewService LJJIFFI;
    public int LJJII;
    public float LJJIII;

    @Override // X.InterfaceC1667190tNS
    public final void LJIJJ() {
    }

    public final boolean LIZIZ() {
        if ((this.LJIILLIIL & 256) == 256) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1667190tNS
    public final void LJIJI() {
        if (this.LJIIIIZZ.LIZLLL()) {
            LIZJ();
        }
    }

    public final void LJ() {
        if ((this.LJIILLIIL & 4) == 0 || this.LIZJ.mFeedContext.feedViewPagerContext().a.getViewPager().getScrollState() != 0) {
            return;
        }
        this.LIZJ.mFeedContext.feedViewPagerContext().moveViewPagerToNext(true);
    }

    @Override // X.InterfaceC1667190tNS
    public final void LJJIJIIJI() {
        if (this.LJIIIIZZ.LIZLLL()) {
            EventMapBuilder eventMapBuilderLIZ = LIZ();
            eventMapBuilderLIZ.appendParam("quit_method", "slide");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_quit", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "onScrollDown", "()V", "0");
        }
    }

    public final EventMapBuilder LIZ() {
        Integer numValueOf;
        String aid;
        QuestionMobManager questionMobManager = this.LJIIIZ;
        questionMobManager.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("question_version", questionMobManager.LIZ.version);
        eventMapBuilderNewBuilder.appendParam("task_id", questionMobManager.LIZ.taskId);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) questionMobManager.LIZJ.getValue());
        Aweme aweme = questionMobManager.LIZIZ.getAweme();
        String aid2 = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from", questionMobManager.LIZIZ.getEventType());
        Aweme aweme2 = questionMobManager.LIZIZ.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = questionMobManager.LIZIZ.getAweme();
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("request_id", aid2);
        return eventMapBuilderNewBuilder;
    }

    public final void LIZJ() {
        int i;
        String str;
        if (LIZIZ()) {
            i = 0;
        } else if (this.LJIIZILJ) {
            i = -3;
        } else {
            int i2 = this.LJIILLIIL;
            if ((i2 & 2) == 0) {
                i = -1;
            } else if ((i2 & 1) == 0) {
                i = -2;
            } else if ((i2 & 1024) == 1024) {
                i = -4;
            } else {
                QuestionnaireStruct questionnaireStruct = this.LIZLLL;
                if (questionnaireStruct.popUpMinProgress >= questionnaireStruct.popUpMaxProgress) {
                    i = -6;
                } else if ((i2 & 8) == 0) {
                    i = -5;
                } else {
                    i = -10000;
                }
            }
        }
        if (LIZIZ()) {
            str = "";
        } else if (this.LJIIZILJ) {
            str = this.LJIJ;
        } else {
            int i3 = this.LJIILLIIL;
            if ((i3 & 2) == 0) {
                str = "NOT SET TOP";
            } else if ((i3 & 1) == 0) {
                str = "NOT LOAD";
            } else if ((i3 & 1024) == 1024) {
                str = "UNLOAD";
            } else if (i != -5 && i != -6) {
                str = "UNKOWN:state=" + this.LJIILLIIL + ",showTime=" + (System.currentTimeMillis() - this.LJIL) + ",rate=" + this.LJIJJ;
            } else {
                str = "NOT IN PROGRESS[" + this.LIZLLL.popUpMinProgress + ',' + this.LIZLLL.popUpMaxProgress + "],rate={" + this.LJIJJ + '}';
            }
        }
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        eventMapBuilderLIZ.appendParam("rate", Float.valueOf(this.LJIJJ));
        eventMapBuilderLIZ.appendParam("error_code", i);
        eventMapBuilderLIZ.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_try_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "mobSurveyTryShow", "()V", "0");
    }

    public final void LJI() {
        Surface surface;
        Aweme aweme;
        if (this.LIZJ.getAweme() == null) {
            return;
        }
        Map<String, Boolean> map = LJJIIJ;
        String str = this.LJIJJLI;
        if (str == null) {
            str = "";
        }
        map.put(str, Boolean.TRUE);
        if (this.LIZJ.getAweme().getAwemeType() == 68) {
            AbstractC1666290tM0 abstractC1666290tM0 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(abstractC1666290tM0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionSlidesHandler");
            C1666110tLi c1666110tLi = (C1666110tLi) abstractC1666290tM0;
            CommonHorizonView commonHorizonView = c1666110tLi.LJIJI;
            if (commonHorizonView != null) {
                commonHorizonView.setCurrentPosition(c1666110tLi.LJIJJLI, false, 0L);
            }
        } else {
            this.LJIIJ.setVisibility(0);
        }
        if (LIZIZ()) {
            surface = this.LJIIL.getSurface();
        } else {
            surface = this.LIZJ.mBaseFeedPlayerView.getSurface();
        }
        if (surface != null && surface.isValid()) {
            IFeedViewHolder currentViewHolderP = this.LIZJ.mFeedContext.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                aweme = currentViewHolderP.getAweme();
            } else {
                aweme = null;
            }
            if (Intrinsics.areEqual(aweme, this.LIZJ.getAweme())) {
                this.LIZJ.mFeedContext.feedPlayerContext().LJIIJ().LJIIJ(surface);
                if (Intrinsics.areEqual(surface, this.LJIIL.getSurface())) {
                    this.LJIILL.b = true;
                    if (this.LIZJ.getAweme().getAwemeType() == 68) {
                        this.LJIIJ.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.LJIILJJIL.b = true;
                if (!(this.LIZJ.mBaseFeedPlayerView.getVideoView() instanceof TextureView)) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "QuestionPanel_swapSurface");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0tM5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIILJJIL.onSurfaceTextureUpdated(null);
                        }
                    }, 33L);
                }
                if (this.LIZJ.getAweme().getAwemeType() != 68) {
                    return;
                }
                this.LJIIJ.setVisibility(8);
            }
        }
    }

    public final void LJII(int i) {
        if (this.LJIILLIIL == i) {
            return;
        }
        this.LJIILLIIL = i;
        boolean z = false;
        if ((i & 1024) == 1024) {
            this.LJJ.LJIIJ = 0;
        } else if ((i & 256) == 256) {
            this.LJJ.LJIIJ = 6;
        } else if ((i & 15) == 15) {
            this.LJJ.LJIIJ = 1;
        } else {
            this.LJJ.LJIIJ = 0;
        }
        MonitorScrollFrameLayout monitorScrollFrameLayout = this.LIZ;
        if ((i & OpenOptimizeTakePhotoMaxH.OPTION_H) == 256) {
            z = true;
        }
        monitorScrollFrameLayout.setDisablePinch(z);
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        float f;
        if (z) {
            this.LIZJ.mFeedContext.feedDataContext().getCurrentPosition();
            LJII(this.LJIILLIIL | 4);
            if (LIZIZ()) {
                TimonTransmit.android_view_View_post(this.LIZIZ, new RunnableC1666350tM6(this));
            }
            this.LJIL = System.currentTimeMillis();
            return;
        }
        int i = this.LJIILLIIL;
        if ((i & 512) == 512) {
            LJII(i | 1024);
        }
        if (this.LIZJ.mFeedContext.feedDataContext().getCurrentPosition() > -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LIZIZ()) {
            LJFF("cellDisappear");
            EventMapBuilder eventMapBuilderLIZ = LIZ();
            String str = this.LJIJI;
            if (!StringUtilsKt.isNonNullOrEmpty(str) || str == null) {
                if (z2) {
                    str = "slide";
                } else {
                    str = "refresh";
                }
            }
            eventMapBuilderLIZ.appendParam("quit_method", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_quit", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "onPageSelectedChanged", "(Z)V", "0");
            if (this.LJ) {
                HashMap<QuestionnaireType, HashSet<QuestionnaireType>> map = C1667170tNQ.LIZ;
                QuestionnaireType type = QuestionnaireType.TYPE_31;
                Intrinsics.checkNotNullParameter(type, "type");
                C1667170tNQ.LIZIZ.add(type);
            }
        }
        if (z2 && !LIZIZ()) {
            LIZJ();
        }
        LJII(this.LJIILLIIL & (-261));
        QuestionRootLayout questionRootLayout = this.LJIIJ;
        if (LIZIZ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        questionRootLayout.setAlpha(f);
        this.LJIIJ.setActive(LIZIZ());
    }

    public final void LJFF(String event) {
        String sessionId;
        String str;
        Long adId;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", event);
        JSONObject jSONObject2 = new JSONObject();
        IKitViewService iKitViewService = this.LJJIFFI;
        Long creativeId = null;
        if (iKitViewService != null) {
            sessionId = iKitViewService.getSessionId();
        } else {
            sessionId = null;
        }
        jSONObject2.put("targetReactId", sessionId);
        jSONObject2.put("item_id", this.LIZJ.getAweme().getAid());
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.LIZJ.mFeedContext.feedPlayerContext().currentPosition(this.LIZJ.getAweme()) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        jSONObject2.put("duration", str2);
        int i = this.LJJII;
        float f = this.LJJIII;
        if (i > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f / 100)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        jSONObject2.put("play_percent", str);
        if (this.LJ && this.LIZJ.getAweme().isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZJ.getAweme());
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            jSONObject2.put("ad_id", adId);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZJ.getAweme());
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            }
            jSONObject2.put("creative_id", creativeId);
        }
        jSONObject.put("data", jSONObject2);
        IKitViewService iKitViewService2 = this.LJJIFFI;
        if (iKitViewService2 != null) {
            C1321180kNN.LIZ(iKitViewService2, jSONObject);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        float f;
        float f2;
        Integer num;
        double dDoubleValue;
        Aweme aweme = this.LIZJ.getAweme();
        if (aweme == null || c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        String strOptString = jSONObject.optString("eventName");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("group_id");
        ALog.i(this.LJFF, "onJsBroadCastEvent:" + jSONObject);
        if (TextUtils.equals(strOptString2, aweme.getAid()) && strOptString != null) {
            String str = "";
            boolean z = true;
            switch (strOptString.hashCode()) {
                case -1566704280:
                    if (strOptString.equals("surveyLoadDataFail")) {
                        this.LJIIZILJ = true;
                        this.LJIJ = jSONObjectOptJSONObject.optString(PushMessageHelper.ERROR_MESSAGE);
                        LJII(this.LJIILLIIL & (-2));
                        EventMapBuilder eventMapBuilderLIZ = LIZ();
                        eventMapBuilderLIZ.appendParam("schema", this.LJJI);
                        eventMapBuilderLIZ.appendParam("error_code", -2);
                        eventMapBuilderLIZ.appendParam("error_msg", jSONObjectOptJSONObject);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lynx_holder_load_result", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "onJsBroadCastEvent", "(Lcom/ss/android/ugc/aweme/fe/method/JsBroadCastEvent;)V", "0");
                        break;
                    }
                    break;
                case -1059855947:
                    if (strOptString.equals("surveyScrollToNext")) {
                        LJ();
                        break;
                    }
                    break;
                case -1058079367:
                    if (strOptString.equals("surveyLoadDataSuccess")) {
                        LJII(this.LJIILLIIL | 1);
                        EventMapBuilder eventMapBuilderLIZ2 = LIZ();
                        eventMapBuilderLIZ2.appendParam("schema", this.LJJI);
                        eventMapBuilderLIZ2.appendParam("error_code", 0);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lynx_holder_load_result", eventMapBuilderLIZ2.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "onJsBroadCastEvent", "(Lcom/ss/android/ugc/aweme/fe/method/JsBroadCastEvent;)V", "0");
                        QuestionCardFrequencyControl questionCardFrequencyControl = QuestionCardFrequencyControl.LIZ;
                        QuestionnaireStruct questionnaireStruct = this.LIZLLL;
                        questionCardFrequencyControl.getClass();
                        QuestionCardFrequencyControl.LJIILIIL(questionnaireStruct);
                        IGrootFeedService.LIZ.getClass();
                        C1671130tTo.LIZIZ.LIZIZ(null);
                        ICommonHorizonView iCommonHorizonView = C1656590t6M.LIZ;
                        if (iCommonHorizonView != null) {
                            iCommonHorizonView.addProgressCallback(new IProgressCallback() { // from class: X.0mOZ
                                @Override // com.bytedance.android.horizon.progress.IProgressCallback
                                public final void onPlayCompleted(int i) {
                                }

                                @Override // com.bytedance.android.horizon.progress.IProgressCallback
                                public final void onProgressChanged(int i, float f3, float f4, long j, boolean z2, long j2) {
                                    this.a.LJIIIIZZ.LIZIZ(Integer.valueOf(i), 0, Float.valueOf(0.0f));
                                }
                            });
                            break;
                        }
                    }
                    break;
                case -608653833:
                    if (strOptString.equals("surveyNotUnderstand")) {
                        String strOptString3 = jSONObjectOptJSONObject.optString("quit_method");
                        if (!StringUtilsKt.isNonNullOrEmpty(strOptString3) || strOptString3 == null) {
                            strOptString3 = "report";
                        }
                        this.LJIJI = strOptString3;
                        LJII(this.LJIILLIIL | 1024);
                        Set<String> set = C1666140tLl.LIZ;
                        Set<String> set2 = C1666140tLl.LIZ;
                        String aid = aweme.getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        set2.add(str);
                        LJ();
                        break;
                    }
                    break;
                case -270623019:
                    if (strOptString.equals("surveyUpdateVideoFrame")) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("top", 0);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("video_width", 0);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("video_height", 0);
                        if (iOptInt >= 0 && iOptInt2 >= 0 && iOptInt3 >= 0) {
                            int iDip2Px = (int) UIUtils.dip2Px(this.LJI, iOptInt);
                            float fDip2Px = UIUtils.dip2Px(this.LJI, iOptInt2);
                            float fDip2Px2 = UIUtils.dip2Px(this.LJI, iOptInt3);
                            if (!LIZIZ()) {
                                AbstractC1666290tM0 abstractC1666290tM0 = this.LJIIIIZZ;
                                abstractC1666290tM0.LJIIL = iDip2Px;
                                abstractC1666290tM0.LJIILLIIL = fDip2Px;
                                abstractC1666290tM0.LJIIZILJ = fDip2Px2;
                                break;
                            } else {
                                AbstractC1666290tM0 abstractC1666290tM02 = this.LJIIIIZZ;
                                if (fDip2Px != abstractC1666290tM02.LJIILLIIL || fDip2Px2 != abstractC1666290tM02.LJIIZILJ) {
                                    UIUtils.updateLayout(this.LJIIJJI, (int) fDip2Px, (int) fDip2Px2);
                                    AbstractC1666290tM0 abstractC1666290tM03 = this.LJIIIIZZ;
                                    abstractC1666290tM03.LJIILLIIL = fDip2Px;
                                    abstractC1666290tM03.LJIIZILJ = fDip2Px2;
                                    if (iDip2Px == abstractC1666290tM03.LJIIL) {
                                        this.LJIIJJI.setTranslationY(iDip2Px - ((this.LIZIZ.getHeight() / 2) - (this.LJIIIIZZ.LJIIZILJ / 2)));
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJIIJJI, 0);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (int) this.LJIIIIZZ.LJ().getFirst().floatValue(), (int) this.LJIIIIZZ.LJ().getSecond().floatValue());
                                    }
                                }
                                if (iDip2Px != this.LJIIIIZZ.LJIIL) {
                                    this.LJIIJJI.setTranslationY(iDip2Px - ((this.LIZIZ.getHeight() / 2) - (this.LJIIIIZZ.LJIIZILJ / 2)));
                                    this.LJIIIIZZ.LJIIL = iDip2Px;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 847013906:
                    if (strOptString.equals("surveySubmit")) {
                        String strOptString4 = jSONObjectOptJSONObject.optString("quit_method");
                        if (!StringUtilsKt.isNonNullOrEmpty(strOptString4) || strOptString4 == null) {
                            strOptString4 = "submit";
                        }
                        this.LJIJI = strOptString4;
                        LJII(this.LJIILLIIL | 512);
                        AbstractC1666290tM0 abstractC1666290tM04 = this.LJIIIIZZ;
                        VideoPinchViewContainer videoLayout = this.LJIIJJI;
                        abstractC1666290tM04.getClass();
                        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(videoLayout, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(abstractC1666290tM04.LJIIJJI.LJIIJ);
                        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lHx
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }
                        });
                        objectAnimatorOfFloat.start();
                        Set<String> set3 = C1666140tLl.LIZ;
                        Set<String> set4 = C1666140tLl.LIZ;
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str = aid2;
                        }
                        set4.add(str);
                        break;
                    }
                    break;
                case 954883615:
                    if (strOptString.equals("surveyHideVideo")) {
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("should_hide", false);
                        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("animated", false);
                        Double dValueOf = Double.valueOf(jSONObjectOptJSONObject.optDouble("animated", 0.0d));
                        if (dValueOf.doubleValue() > 0.0d) {
                            dDoubleValue = dValueOf.doubleValue();
                        } else {
                            dDoubleValue = 0.3d;
                        }
                        if (zOptBoolean) {
                            if (zOptBoolean2) {
                                this.LJIIJJI.animate().alpha(0.0f).setDuration((long) (dDoubleValue * 1000)).start();
                                break;
                            } else {
                                this.LJIIJJI.setAlpha(0.0f);
                                break;
                            }
                        } else if (zOptBoolean2) {
                            this.LJIIJJI.animate().alpha(1.0f).setDuration((long) (dDoubleValue * 1000)).start();
                            break;
                        } else {
                            this.LJIIJJI.setAlpha(1.0f);
                            break;
                        }
                    }
                    break;
                case 1051789946:
                    if (strOptString.equals("surveySetVideoFrame")) {
                        Aweme aweme2 = this.LIZJ.getAweme();
                        if (aweme2 == null || (num = aweme2.horizontalType) == null || num.intValue() != 1) {
                            z = false;
                        }
                        int iOptInt4 = jSONObjectOptJSONObject.optInt("top", 0);
                        int iOptInt5 = jSONObjectOptJSONObject.optInt("video_width", 0);
                        int iOptInt6 = jSONObjectOptJSONObject.optInt("video_height", 0);
                        if (iOptInt4 >= 0 && iOptInt5 >= 0 && iOptInt6 >= 0) {
                            this.LJIIIIZZ.LJIIL = (int) UIUtils.dip2Px(this.LJI, iOptInt4);
                            this.LJIIIIZZ.LJIILLIIL = UIUtils.dip2Px(this.LJI, iOptInt5);
                            this.LJIIIIZZ.LJIIZILJ = UIUtils.dip2Px(this.LJI, iOptInt6);
                        } else {
                            AbstractC1666290tM0 abstractC1666290tM05 = this.LJIIIIZZ;
                            C1666310tM2 c1666310tM2 = this.LJII;
                            abstractC1666290tM05.LJIIL = c1666310tM2.LJIIIZ;
                            if (z) {
                                f = c1666310tM2.LJIIIIZZ;
                            } else {
                                f = c1666310tM2.LJI;
                            }
                            abstractC1666290tM05.LJIILLIIL = f;
                            if (z) {
                                f2 = c1666310tM2.LJII;
                            } else {
                                f2 = c1666310tM2.LJFF;
                            }
                            abstractC1666290tM05.LJIIZILJ = f2;
                        }
                        LJII(this.LJIILLIIL | 2);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0396 A[PHI: r7
      0x0396: PHI (r7v6 java.lang.String) = (r7v5 java.lang.String), (r7v26 java.lang.String) binds: [B:102:0x0392, B:80:0x028d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1667130tNM(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout r36, final android.widget.FrameLayout r37, final com.ss.android.ugc.aweme.feed.model.VideoItemParams r38, final com.ss.ugc.aweme.QuestionnaireStruct r39, boolean r40, boolean r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1667130tNM.<init>(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout, android.widget.FrameLayout, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.QuestionnaireStruct, boolean, boolean):void");
    }
}
