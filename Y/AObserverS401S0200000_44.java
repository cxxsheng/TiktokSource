package Y;

import X.AbstractC21647719h2;
import X.C10W6;
import X.C1350640l8t;
import X.C1355760lH9;
import X.C146D;
import X.C1556320qUd;
import X.C19VF;
import X.C19VI;
import X.C19WS;
import X.C19WU;
import X.C19WV;
import X.C19ZV;
import X.C1GPY;
import X.C21613019bR;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.general.VisualSpeechContainerPresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicPresenter;
import com.ss.ugc.aweme.AwemeLiteButtonStruct;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class AObserverS401S0200000_44 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$0(AObserverS401S0200000_44 aObserverS401S0200000_44, Object obj) {
        final C1556320qUd c1556320qUd = (C1556320qUd) obj;
        Handler handlerLJIIIIZZ = ((C146D) aObserverS401S0200000_44.l0).LJIIIIZZ(0, null);
        final LokiV1CardController lokiV1CardController = (LokiV1CardController) aObserverS401S0200000_44.l1;
        handlerLJIIIIZZ.post(new Runnable() { // from class: X.194p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C193B c193b;
                lokiV1CardController.H.LIZJ();
                C1556320qUd c1556320qUd2 = c1556320qUd;
                if (c1556320qUd2 != null && c1556320qUd2.LIZIZ && (c193b = lokiV1CardController.B) != null) {
                    c193b.LIZLLL();
                }
            }
        });
    }

    public static final void onChanged$1(AObserverS401S0200000_44 aObserverS401S0200000_44, Object obj) {
        C19VF c19vf;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        ((Boolean) obj).booleanValue();
        if (!Intrinsics.areEqual(((C19VI) aObserverS401S0200000_44.l0).f, "auto_open_detail_page") && (c19vf = ((VisualSpeechContainerPresenter) aObserverS401S0200000_44.l1).i) != null && (mutableLiveData = c19vf.a) != null) {
            mutableLiveData.setValue(TuplesKt.to("click_video", Boolean.TRUE));
        }
    }

    public static final void onChanged$2(AObserverS401S0200000_44 aObserverS401S0200000_44, Object obj) {
        boolean z;
        C19WV c19wv;
        C19WV c19wv2;
        C19WU c19wu;
        int iIntValue = ((Number) obj).intValue();
        ActivityResultCaller activityResultCallerDl1 = ((AbstractC21647719h2) aObserverS401S0200000_44.l0).dl1("page_profile");
        String strHc = null;
        if ((activityResultCallerDl1 instanceof C19WU) && (c19wu = (C19WU) activityResultCallerDl1) != null) {
            strHc = c19wu.hc();
        }
        if (iIntValue == ((AbstractC21647719h2) aObserverS401S0200000_44.l0).kl1("page_profile")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (((C19WS) aObserverS401S0200000_44.l1).LJFF > 0 && !Intrinsics.areEqual(strHc, "slide") && (c19wv2 = (C19WV) ((C19WS) aObserverS401S0200000_44.l1).LIZJ.getValue()) != null) {
                c19wv2.Lj(UploadReason.ENTER_PROFILE_NOT_BY_SLIDE);
            }
            if (Intrinsics.areEqual(strHc, "slide") && (c19wv = (C19WV) ((C19WS) aObserverS401S0200000_44.l1).LIZJ.getValue()) != null) {
                c19wv.Fb0("slide to profile successfully");
            }
        }
        ((C19WS) aObserverS401S0200000_44.l1).LJFF = 0;
    }

    public static final void onChanged$3(AObserverS401S0200000_44 aObserverS401S0200000_44, Object obj) {
        long j;
        QLiveData<String> qLiveData;
        if (((Boolean) obj).booleanValue()) {
            TakeMusicPresenter takeMusicPresenter = (TakeMusicPresenter) aObserverS401S0200000_44.l0;
            VideoItemParams videoItemParams = takeMusicPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-52735350(...)");
            if (takeMusicPresenter.shouldShow(videoItemParams)) {
                TakeMusicPresenter takeMusicPresenter2 = (TakeMusicPresenter) aObserverS401S0200000_44.l0;
                AwemeLiteButtonStruct awemeLiteButtonStruct = takeMusicPresenter2.d;
                if (awemeLiteButtonStruct != null) {
                    j = awemeLiteButtonStruct.playTime * 1000;
                    if (j > 0) {
                        ViewGroup viewGroup = takeMusicPresenter2.a;
                        if (viewGroup == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                            viewGroup = null;
                        }
                        TimonTransmit.android_view_View_postDelayed(viewGroup, ((TakeMusicPresenter) aObserverS401S0200000_44.l0).g, j);
                        return;
                    }
                } else {
                    j = 0;
                }
                if (((int) j) == 0) {
                    VideoItemParams videoItemParams2 = takeMusicPresenter2.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams2, "access$getVideoItemParams$p$s-52735350(...)");
                    takeMusicPresenter2.tryShowModule(videoItemParams2);
                    return;
                } else {
                    FeedItemFragmentVM feedItemFragmentVM = takeMusicPresenter2.b;
                    if (feedItemFragmentVM == null || (qLiveData = feedItemFragmentVM.O4) == null) {
                        return;
                    }
                    qLiveData.observe((Fragment) aObserverS401S0200000_44.l1, new AObserverS272S0100000_44(takeMusicPresenter2, 36));
                    return;
                }
            }
        }
        ((TakeMusicPresenter) aObserverS401S0200000_44.l0).dismiss();
    }

    public static final void onChanged$4(AObserverS401S0200000_44 aObserverS401S0200000_44, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C1350640l8t c1350640l8tLLJI;
        C1350640l8t c1350640l8tLLJI2;
        LottieAnimationView lottieAnimationViewShareGuideLottieView;
        C1350640l8t c1350640l8tLLJI3;
        C1355760lH9 c1355760lH9 = (C1355760lH9) obj;
        Intrinsics.checkNotNullParameter(c1355760lH9, "<destruct>");
        final String str = c1355760lH9.LIZ;
        final int i = c1355760lH9.LIZIZ;
        int i2 = c1355760lH9.LIZJ;
        final ViewStub viewStubShareGuideAnimStub = null;
        remoteImageViewImage = null;
        RemoteImageView remoteImageViewImage = null;
        viewStubShareGuideAnimStub = null;
        if (i2 != 0) {
            if (i2 != 2 && i2 != 3) {
                return;
            }
            C21613019bR c21613019bR = (C21613019bR) aObserverS401S0200000_44.l0;
            C19ZV c19zvLJJJIL = c21613019bR.LJJJIL(c21613019bR.g);
            if (c19zvLJJJIL == null || (c1350640l8tLLJI2 = c19zvLJJJIL.LLJI()) == null || (lottieAnimationViewShareGuideLottieView = c1350640l8tLLJI2.shareGuideLottieView()) == null || lottieAnimationViewShareGuideLottieView.getVisibility() != 0) {
                return;
            }
            C1GPY c1gpy = C1GPY.LIZIZ;
            C21613019bR c21613019bR2 = (C21613019bR) aObserverS401S0200000_44.l0;
            C19ZV c19zvLJJJIL2 = c21613019bR2.LJJJIL(c21613019bR2.g);
            if (c19zvLJJJIL2 != null && (c1350640l8tLLJI3 = c19zvLJJJIL2.LLJI()) != null) {
                remoteImageViewImage = c1350640l8tLLJI3.image();
            }
            c1gpy.cancelGuideAnim(remoteImageViewImage, lottieAnimationViewShareGuideLottieView);
            return;
        }
        if (i != 2 && i != 4) {
            return;
        }
        final C21613019bR c21613019bR3 = (C21613019bR) aObserverS401S0200000_44.l0;
        final Fragment fragment = (Fragment) aObserverS401S0200000_44.l1;
        if (str != null) {
            Aweme aweme = c21613019bR3.h;
            if (aweme == null || !Intrinsics.areEqual(str, aweme.getAid())) {
                return;
            }
            C19ZV c19zvLJJJIL3 = c21613019bR3.LJJJIL(c21613019bR3.g);
            boolean z5 = true;
            if (c19zvLJJJIL3 != null && c19zvLJJJIL3.LLLIL()) {
                z = true;
            } else {
                z = false;
            }
            C19ZV c19zvLJJJIL4 = c21613019bR3.LJJJIL(c21613019bR3.g);
            if (c19zvLJJJIL4 != null && c19zvLJJJIL4.LLIIII()) {
                z2 = true;
            } else {
                z2 = false;
            }
            C19ZV c19zvLJJJIL5 = c21613019bR3.LJJJIL(c21613019bR3.g);
            if (c19zvLJJJIL5 != null && c19zvLJJJIL5.LLJ()) {
                z3 = true;
            } else {
                z3 = false;
            }
            C19ZV c19zvLJJJIL6 = c21613019bR3.LJJJIL(c21613019bR3.g);
            if (c19zvLJJJIL6 != null && c19zvLJJJIL6.LLLLLIL()) {
                z4 = true;
            } else {
                z4 = false;
            }
            C19ZV c19zvLJJJIL7 = c21613019bR3.LJJJIL(c21613019bR3.g);
            if (c19zvLJJJIL7 == null || !c19zvLJJJIL7.LLLII()) {
                z5 = false;
            }
            if (!z && !z5 && !z3 && !z4 && !C10W6.LJIIIZ() && !z2) {
                C1GPY c1gpy2 = C1GPY.LIZIZ;
                if (c1gpy2.isTaskDoing(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryShowDyliteSocialCoinAnimation isTaskDoing ");
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    ALog.i("FeedShareCoinBizPresenter", strRelease);
                    c1gpy2.logRemindForTest(strRelease);
                    return;
                }
                C19ZV c19zvLJJJIL8 = c21613019bR3.LJJJIL(c21613019bR3.g);
                if (c19zvLJJJIL8 != null) {
                    c19zvLJJJIL8.LLJJIJI();
                }
                C19ZV c19zvLJJJIL9 = c21613019bR3.LJJJIL(c21613019bR3.g);
                if (c19zvLJJJIL9 != null && (c1350640l8tLLJI = c19zvLJJJIL9.LLJI()) != null) {
                    viewStubShareGuideAnimStub = c1350640l8tLLJI.shareGuideAnimStub();
                }
                TimonTransmit.android_view_View_post(c21613019bR3.getView(), new Runnable() { // from class: X.19bP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final RemoteImageView remoteImageViewImage2;
                        C1350640l8t c1350640l8tLLJI4;
                        ViewGroup viewGroupContainer;
                        C1350640l8t c1350640l8tLLJI5;
                        C1350640l8t c1350640l8tLLJI6;
                        C21613019bR c21613019bR4 = c21613019bR3;
                        C19ZV c19zvLJJJIL10 = c21613019bR4.LJJJIL(c21613019bR4.g);
                        if (c19zvLJJJIL10 != null) {
                            c19zvLJJJIL10.LLLZLZ();
                        }
                        try {
                            ViewStub viewStub = viewStubShareGuideAnimStub;
                            if (viewStub != null) {
                                viewStub.inflate();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.dec12.FeedSocialGoldBizPresenter$tryShowDyliteSocialCoinAnimation$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            ALog.i("FeedShareCoinBizPresenter", "inflate e");
                        }
                        C21613019bR c21613019bR5 = c21613019bR3;
                        C19ZV c19zvLJJJIL11 = c21613019bR5.LJJJIL(c21613019bR5.g);
                        final LottieAnimationView lottieAnimationViewShareGuideLottieView2 = null;
                        if (c19zvLJJJIL11 != null && (c1350640l8tLLJI6 = c19zvLJJJIL11.LLJI()) != null) {
                            remoteImageViewImage2 = c1350640l8tLLJI6.image();
                        } else {
                            remoteImageViewImage2 = null;
                        }
                        C21613019bR c21613019bR6 = c21613019bR3;
                        C19ZV c19zvLJJJIL12 = c21613019bR6.LJJJIL(c21613019bR6.g);
                        if (c19zvLJJJIL12 != null && (c1350640l8tLLJI5 = c19zvLJJJIL12.LLJI()) != null) {
                            lottieAnimationViewShareGuideLottieView2 = c1350640l8tLLJI5.shareGuideLottieView();
                        }
                        if (remoteImageViewImage2 != null && lottieAnimationViewShareGuideLottieView2 != null) {
                            C21613019bR c21613019bR7 = c21613019bR3;
                            C19ZV c19zvLJJJIL13 = c21613019bR7.LJJJIL(c21613019bR7.g);
                            if (c19zvLJJJIL13 != null && (c1350640l8tLLJI4 = c19zvLJJJIL13.LLJI()) != null && (viewGroupContainer = c1350640l8tLLJI4.container()) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("share_container");
                                sb2.append(str);
                                viewGroupContainer.setTag(StringBuilderCache.release(sb2));
                            }
                            C1GPY c1gpy3 = C1GPY.LIZIZ;
                            FragmentActivity activity = fragment.getActivity();
                            String str2 = str;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("分享得");
                            sb3.append(c1gpy3.getAnchorAwardCount());
                            sb3.append("金币");
                            boolean zTryShowFirstGuidePopover = c1gpy3.tryShowFirstGuidePopover(activity, str2, StringBuilderCache.release(sb3), 2500L);
                            if (zTryShowFirstGuidePopover) {
                                View view = c21613019bR3.getView();
                                final C21613019bR c21613019bR8 = c21613019bR3;
                                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.19bQ
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C21613019bR c21613019bR9 = c21613019bR8;
                                        RemoteImageView remoteImageView = remoteImageViewImage2;
                                        LottieAnimationView lottieAnimationView = lottieAnimationViewShareGuideLottieView2;
                                        c21613019bR9.getClass();
                                        C1GPY.LIZIZ.startGuideAnim(remoteImageView, lottieAnimationView, new ALambdaS875S0100000_44(lottieAnimationView, 551));
                                    }
                                }, 2500L);
                            } else {
                                c21613019bR3.getClass();
                                c1gpy3.startGuideAnim(remoteImageViewImage2, lottieAnimationViewShareGuideLottieView2, new ALambdaS875S0100000_44(lottieAnimationViewShareGuideLottieView2, 551));
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("aid:");
                            sb4.append(str);
                            sb4.append(" showSocialCoinAnimation showPopover:");
                            sb4.append(zTryShowFirstGuidePopover);
                            String strRelease2 = StringBuilderCache.release(sb4);
                            ALog.i("FeedShareCoinBizPresenter", strRelease2);
                            c1gpy3.logRemindForTest(strRelease2);
                            c1gpy3.actualShowCoin(str, i);
                            C21613019bR c21613019bR9 = c21613019bR3;
                            c21613019bR9.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("show_content", "coin_new");
                            if (!TextUtils.isEmpty(c21613019bR9.i)) {
                                eventMapBuilderNewBuilder.appendParam("enter_from", c21613019bR9.i);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_highlight_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.socialgold.decouple.FeedSocialGoldBizPresenter", "com.ss.android.ugc.incentive_social.socialgold.decouple.FeedSocialGoldBizPresenter", "eventShowCoinHighLight", "(Z)V", "0");
                        }
                    }
                });
                DowngradeNativeGoldTaskManagerImpl.LIZ().otherBusinessShareTaskStart(c21613019bR3.h);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aid:");
            sb2.append(str);
            sb2.append(" tryShowDyliteSocialCoinAnimation isShareGuideAnimationShow=");
            sb2.append(z5);
            sb2.append("isShowDouPop=");
            sb2.append(z);
            sb2.append("isDouPlusGuideAnimationShow=");
            sb2.append(z3);
            sb2.append(" mIsFlipShareAnimationShow=");
            sb2.append(z4);
            String strRelease2 = StringBuilderCache.release(sb2);
            IMLog.i("FeedSharePresenter", strRelease2);
            C1GPY.LIZIZ.logRemindForTest(strRelease2);
            return;
        }
        c21613019bR3.getClass();
    }

    public AObserverS401S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
