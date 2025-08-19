package com.bytedance.android.live.broadcast.widget;

import X.C0HI1;
import X.C0QJ1;
import X.C1443220nYD;
import X.C1447560nfD;
import X.C1447580nfF;
import X.C1454900nr3;
import X.C1463560o51;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2526109oO;
import X.C910530Zh2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1447470nf4;
import X.InterfaceC1461790o2A;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.PushBetterCdnApi;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.widget.BetterCdnDialogFragment;
import com.bytedance.android.live.broadcast.widget.TestStatus;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe;
import com.ss.avframework.transport.RTMPUploadBWProbe;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class BetterCdnDialogFragment extends LiveDialogFragment {
    public static final C1443220nYD Companion = new Object() { // from class: X.0nYD
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public ObjectAnimator mAnimator;
    public InterfaceC1447470nf4 mBroadcastLivecoreService;
    public final int mCdnBlackListLimit;
    public C1463560o51 mCurrentPreviewStreamInfo;
    public C2526109oO mCurrentSpeedTestInfo;
    public String mCurrentSpeedTestUrl;
    public TestStatus mCurrentStatus;
    public DataCenter mDataCenter;
    public Disposable mDisposable;
    public final C0QJ1 mDnsOptimizer;
    public StartLiveEventViewModel mEventModel;
    public boolean mForceStopTest;
    public Handler mHandler;
    public boolean mIsFirstTest;
    public final LiveCoreUploadBWProbe mLiveCoreUploadBWProbe;
    public LiveMode mLiveMode;
    public int mNullUrlNum;
    public final View.OnClickListener mOnClickListener;
    public String mResolutionKey;
    public Animation mRotateAnimation;
    public final List<C2526109oO> mSpeedTestInfoList;
    public List<C1447580nfF> mSpeedTestUiGroupList;
    public StartLiveViewModel mStartLiveViewModel;
    public int mTestGroupNum;
    public long mTestTotalNum;
    public int mUnreachableServerNum;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/widget/BetterCdnDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BetterCdnDialogFragment";
    }

    public final InterfaceC1447470nf4 getMBroadcastLivecoreService$livebroadcast_impl_release() {
        return this.mBroadcastLivecoreService;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final boolean isCdnUnTestable() {
        if (this.mNullUrlNum > 3 && this.mUnreachableServerNum <= 3) {
            return true;
        }
        return false;
    }

    public final void initAllView() {
        refreshLayoutVisibility(this.mCurrentStatus);
        refreshButtonUi(this.mCurrentStatus);
        HSImageView hSImageView = (HSImageView) _$_findCachedViewById(R.id.bv7);
        if (hSImageView != null) {
            OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView, "/anchor/preview/ttlive_better_cdn_center_image_start.png");
        }
    }

    public final void stopAll() {
        this.mForceStopTest = true;
        this.mLiveCoreUploadBWProbe.stopBWTest();
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void initAnimation() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01036e);
        this.mRotateAnimation = animationLoadAnimation;
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bwc);
        if (view_$_findCachedViewById != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view_$_findCachedViewById, PropertyValuesHolder.ofFloat("scaleX", 1.05f), PropertyValuesHolder.ofFloat("scaleY", 1.05f));
            objectAnimatorOfPropertyValuesHolder.setDuration(500L);
            objectAnimatorOfPropertyValuesHolder.setRepeatMode(2);
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(1);
            this.mAnimator = objectAnimatorOfPropertyValuesHolder;
        }
    }

    private final void initLoadingUiList() {
        C1447580nfF c1447580nfF = new C1447580nfF((ConstraintLayout) _$_findCachedViewById(R.id.bwj), (TextView) _$_findCachedViewById(R.id.bwg), (HSImageView) _$_findCachedViewById(R.id.bwh));
        C1447580nfF c1447580nfF2 = new C1447580nfF((ConstraintLayout) _$_findCachedViewById(R.id.bwp), (TextView) _$_findCachedViewById(R.id.bwn), (HSImageView) _$_findCachedViewById(R.id.bwo));
        C1447580nfF c1447580nfF3 = new C1447580nfF((ConstraintLayout) _$_findCachedViewById(R.id.bwm), (TextView) _$_findCachedViewById(R.id.bwk), (HSImageView) _$_findCachedViewById(R.id.bwl));
        this.mSpeedTestUiGroupList.add(c1447580nfF);
        this.mSpeedTestUiGroupList.add(c1447580nfF2);
        this.mSpeedTestUiGroupList.add(c1447580nfF3);
    }

    public final void getPrePushStreamTestUrl() {
        if (this.mForceStopTest) {
            return;
        }
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), this.mSpeedTestInfoList);
        json.toString();
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.mDisposable = ((PushBetterCdnApi) LiveClient.get().getService(PushBetterCdnApi.class)).getPushStreamSpeedTestResult(this.mResolutionKey, json, LiveMode.convertLiveModeToLong(this.mLiveMode), ProfileManager.VERSION).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 318), 171), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 319), 171));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        stopAll();
        this.mLiveCoreUploadBWProbe.release();
        C0QJ1 c0qj1 = this.mDnsOptimizer;
        if (c0qj1 != null) {
            c0qj1.stop();
        }
        int i = C1447560nfD.LIZ[this.mCurrentStatus.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            C910530Zh2.LIZLLL(2);
            return;
        }
        Map<String, String> mapLIZIZ = C910530Zh2.LIZIZ();
        mapLIZIZ.put("stop_type", String.valueOf(1));
        C2359291HGy.LIZLLL().sendLog("live_take_nettesting_board_stop", mapLIZIZ, new Object[0]);
    }

    public final void switchToTestLoadingUi() {
        refreshLayoutVisibility(TestStatus.LOADING);
        refreshButtonUi(this.mCurrentStatus);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.bv__res_0x7f0a1068);
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            OfflineImageUtils.INSTANCE.loadOfflineLottie(lottieAnimationView, "/anchor/preview/better_cdn_center_loading/data.json");
            lottieAnimationView.playAnimation();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bwj);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.bwp);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.bwm);
        if (view_$_findCachedViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById3);
        }
        C2359291HGy.LIZLLL().sendLog("live_take_nettesting_board_show", C910530Zh2.LIZIZ(), new Object[0]);
    }

    public BetterCdnDialogFragment() {
        C0HI1 c0hi1LIZ;
        setNoTitleAndCancelOutside(true);
        BroadcastService.Companion.getClass();
        setMBroadcastLivecoreService$livebroadcast_impl_release(((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJII.get());
        InterfaceC1447470nf4 interfaceC1447470nf4 = this.mBroadcastLivecoreService;
        if (interfaceC1447470nf4 != null) {
            c0hi1LIZ = interfaceC1447470nf4.LIZ();
        } else {
            c0hi1LIZ = null;
        }
        this.mDnsOptimizer = c0hi1LIZ;
        this.mLiveMode = LiveMode.VIDEO;
        this.mResolutionKey = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BetterCdnDialogFragment_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mIsFirstTest = true;
        this.mCurrentSpeedTestInfo = new C2526109oO();
        this.mCurrentSpeedTestUrl = "";
        this.mSpeedTestInfoList = new ArrayList();
        this.mCurrentStatus = TestStatus.START;
        this.mTestGroupNum = 1;
        this.mSpeedTestUiGroupList = new ArrayList();
        Integer value = new SSettingKey<Integer>() { // from class: X.04US
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.mCdnBlackListLimit = value.intValue();
        this.mUnreachableServerNum = 1;
        this.mNullUrlNum = 1;
        this.mOnClickListener = new ACListenerS67S0100000_30(this, 8);
        this.mLiveCoreUploadBWProbe = new LiveCoreUploadBWProbe(new RTMPUploadBWProbe.Listener() { // from class: X.0nfC
            /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[PHI: r10
              0x0014: PHI (r10v4 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:10:0x0012, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0018 A[PHI: r10
              0x0018: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:10:0x0012, B:12:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x001b A[PHI: r8 r10
              0x001b: PHI (r8v0 java.lang.String) = (r8v2 java.lang.String), (r8v3 java.lang.String) binds: [B:14:0x0019, B:12:0x0016] A[DONT_GENERATE, DONT_INLINE]
              0x001b: PHI (r10v1 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:14:0x0019, B:12:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.avframework.transport.RTMPUploadBWProbe.Listener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onMessage(final int r14, final int r15, long r16, java.lang.String r18) throws org.json.JSONException {
                /*
                    r13 = this;
                    r7 = r18
                    java.lang.String r9 = ""
                    if (r7 != 0) goto L7
                    r7 = r9
                L7:
                    com.bytedance.android.live.broadcast.widget.BetterCdnDialogFragment r1 = r13.LIZ
                    X.0o51 r0 = r1.mCurrentPreviewStreamInfo
                    if (r0 == 0) goto L11
                    java.lang.String r10 = r0.d
                    if (r10 != 0) goto L14
                L11:
                    r10 = r9
                    if (r0 == 0) goto L18
                L14:
                    java.lang.String r8 = r0.c
                    if (r8 != 0) goto L1b
                L18:
                    r8 = r9
                    if (r0 == 0) goto L20
                L1b:
                    java.lang.String r0 = r0.a
                    if (r0 == 0) goto L20
                    r9 = r0
                L20:
                    com.bytedance.android.livesdkapi.depend.model.live.LiveMode r6 = r1.mLiveMode
                    java.lang.String r5 = "liveCoreMsg"
                    java.lang.String r4 = "url"
                    java.lang.String r1 = "sdkParams"
                    java.lang.String r3 = "liveMode"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                    r0 = 2
                    if (r14 == r0) goto L9b
                    r12 = 3
                    if (r14 == r12) goto L98
                    r0 = 5
                    if (r14 == r0) goto L8e
                    r12 = 999(0x3e7, float:1.4E-42)
                    java.lang.String r11 = "unknown"
                L3a:
                    java.lang.String r2 = "ttlive_anchor_prefix_cdn_speed_test_result"
                    r0 = 0
                    X.0aa5 r2 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r2, r0, r0, r0)
                    r2.LJIILIIL(r12)
                    java.lang.String r0 = java.lang.String.valueOf(r15)
                    r2.LIZJ(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r14)
                    r2.LIZLLL(r0)
                    java.lang.String r0 = "status_msg"
                    r2.LJIIIIZZ(r11, r0)
                    java.lang.String r0 = "msg"
                    r2.LJIIIIZZ(r11, r0)
                    r2.LJIIIIZZ(r10, r4)
                    r2.LJIIIIZZ(r8, r1)
                    java.lang.String r0 = "prescheduleKey"
                    r2.LJIIIIZZ(r9, r0)
                    java.lang.String r1 = "fps"
                    java.lang.Long r0 = java.lang.Long.valueOf(r16)
                    r2.LJIIIIZZ(r0, r1)
                    r2.LJIIIIZZ(r7, r5)
                    java.lang.String r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.convertLiveModeToString(r6)
                    r2.LJIIIIZZ(r0, r3)
                    com.bytedance.android.live.core.monitor.LiveMonitor r0 = r2.LIZ()
                    r0.LIZ()
                L81:
                    com.bytedance.android.live.broadcast.widget.BetterCdnDialogFragment r2 = r13.LIZ
                    android.os.Handler r1 = r2.mHandler
                    X.0nfA r0 = new X.0nfA
                    r0.<init>()
                    r1.post(r0)
                    return
                L8e:
                    r12 = 1
                    if (r15 != r12) goto L95
                    r12 = 0
                    java.lang.String r11 = "成功，合格"
                    goto L3a
                L95:
                    java.lang.String r11 = "成功，不合格"
                    goto L3a
                L98:
                    java.lang.String r11 = "手动停止推流"
                    goto L3a
                L9b:
                    r0 = -4
                    if (r15 == r0) goto L81
                    r12 = -3
                    if (r15 == r12) goto Lab
                    r12 = -2
                    if (r15 == r12) goto La8
                    r12 = -5
                    java.lang.String r11 = "失败，原因未细分"
                    goto L3a
                La8:
                    java.lang.String r11 = "失败，url空"
                    goto L3a
                Lab:
                    java.lang.String r11 = "失败，RTM推流"
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1447550nfC.onMessage(int, int, long, java.lang.String):void");
            }
        });
    }

    public final void setMBroadcastLivecoreService$livebroadcast_impl_release(InterfaceC1447470nf4 interfaceC1447470nf4) {
        this.mBroadcastLivecoreService = interfaceC1447470nf4;
    }

    public final void startPushByPreviewStreamInfo(C1463560o51 c1463560o51) {
        if (this.mForceStopTest) {
            return;
        }
        refreshSpeedTestData(c1463560o51);
        this.mLiveCoreUploadBWProbe.startPrePushStream(this.mCurrentSpeedTestUrl);
    }

    public final void switchToResultUi(final TestStatus testStatus) {
        this.mHandler.postDelayed(new Runnable() { // from class: X.0nfB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String str2;
                String str3;
                BetterCdnDialogFragment betterCdnDialogFragment = this.a;
                TestStatus testStatus2 = testStatus;
                betterCdnDialogFragment.mCurrentStatus = testStatus2;
                betterCdnDialogFragment.refreshLayoutVisibility(testStatus2);
                BetterCdnDialogFragment betterCdnDialogFragment2 = this.a;
                betterCdnDialogFragment2.refreshButtonUi(betterCdnDialogFragment2.mCurrentStatus);
                BetterCdnDialogFragment betterCdnDialogFragment3 = this.a;
                if (betterCdnDialogFragment3.mCurrentStatus == TestStatus.SUCCESS) {
                    TextView textView = (TextView) betterCdnDialogFragment3._$_findCachedViewById(R.id.bwa);
                    if (textView != null) {
                        BetterCdnDialogFragment betterCdnDialogFragment4 = this.a;
                        UtilityKotlinExtentionsKt.LJIL(textView);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("当前开播选用：线路");
                        sb.append(betterCdnDialogFragment4.mTestGroupNum);
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    str2 = "/anchor/preview/ttlive_better_cdn_result_good.png";
                    str = "当前网络状态良好，适合开播";
                } else {
                    if (betterCdnDialogFragment3.isCdnUnTestable()) {
                        str = "功能暂不可用，过段时间再来吧";
                    } else {
                        str = "当前网络状态差，请检查网络";
                    }
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.bwa);
                    if (view_$_findCachedViewById != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
                    }
                    str2 = "/anchor/preview/ttlive_better_cdn_result_bad.png";
                }
                HSImageView hSImageView = (HSImageView) this.a._$_findCachedViewById(R.id.bwc);
                if (hSImageView != null) {
                    OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView, str2);
                }
                ObjectAnimator objectAnimator = this.a.mAnimator;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
                TextView textView2 = (TextView) this.a._$_findCachedViewById(R.id.bwb);
                if (textView2 != null) {
                    textView2.setText(str);
                }
                if (this.a.mCurrentStatus.ordinal() == 1) {
                    str3 = "开始直播页";
                } else {
                    str3 = "重新检测页";
                }
                Map<String, String> mapLIZIZ = C910530Zh2.LIZIZ();
                mapLIZIZ.put("type", str3);
                mapLIZIZ.put("net_quality", String.valueOf(C277790Anu.LIZIZ().LIZ()));
                C2359291HGy.LIZLLL().sendLog("live_take_nettest_result_show", mapLIZIZ, new Object[0]);
            }
        }, 500L);
    }

    private final void refreshSpeedTestData(C1463560o51 c1463560o51) {
        String str;
        String str2;
        this.mCurrentPreviewStreamInfo = c1463560o51;
        C2526109oO c2526109oO = new C2526109oO();
        C1463560o51 c1463560o512 = this.mCurrentPreviewStreamInfo;
        String str3 = "";
        if (c1463560o512 == null || (str = c1463560o512.e) == null) {
            str = "";
        }
        c2526109oO.a = str;
        this.mCurrentSpeedTestInfo = c2526109oO;
        if (c1463560o512 != null && (str2 = c1463560o512.d) != null) {
            str3 = str2;
        }
        this.mCurrentSpeedTestUrl = str3;
    }

    private final String getTestImage(TestStatus testStatus) {
        int i = C1447560nfD.LIZ[testStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return "/anchor/preview/ttlive_better_cdn_test_loading.png";
                }
                return "/anchor/preview/ttlive_better_cdn_test_bad.png";
            }
            return "/anchor/preview/ttlive_better_cdn_test_good.png";
        }
        return "/anchor/preview/ttlive_better_cdn_test_loading.png";
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        int i;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (isVertical()) {
                i = 80;
            } else {
                i = 8388613;
            }
            window.setGravity(i);
            window.setSoftInputMode(32);
            window.setLayout(-1, -1);
        }
    }

    public final void refreshLayoutVisibility(TestStatus testStatus) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bwe);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.bwf);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.bwd);
        if (view_$_findCachedViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById3);
        }
        int i = C1447560nfD.LIZ[testStatus.ordinal()];
        if (i != 1) {
            if (i != 4) {
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.bwd);
                if (view_$_findCachedViewById4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
                    return;
                }
                return;
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.bwe);
            if (view_$_findCachedViewById5 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById5);
            return;
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.bwf);
        if (view_$_findCachedViewById6 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById6);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zIsPortrait;
        int i;
        LiveMode value;
        String value2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtOl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.onCreate(bundle);
        DataCenter dataCenter = this.mDataCenter;
        DnsOptimizer dnsOptimizerLIZ = null;
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        } else {
            zIsPortrait = true;
        }
        setVertical(zIsPortrait);
        if (isVertical()) {
            i = R.style.__res_0x7f120ba3;
        } else {
            i = R.style.__res_0x7f120ba4;
        }
        setStyle(1, i);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nfG
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        StartLiveViewModel startLiveViewModel = this.mStartLiveViewModel;
        if (startLiveViewModel == null || (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) == null || (value = interfaceC1162204ZtVl1.getValue()) == null) {
            value = LiveMode.VIDEO;
        }
        this.mLiveMode = value;
        StartLiveViewModel startLiveViewModel2 = this.mStartLiveViewModel;
        if (startLiveViewModel2 == null || (interfaceC1162204ZtOl1 = startLiveViewModel2.Ol1()) == null || (value2 = interfaceC1162204ZtOl1.getValue()) == null) {
            String strLIZ = LivePluginProperties.LIVE_QUICK_START_LIVE_RESOLUTION_KEY.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
            value2 = strLIZ;
        }
        this.mResolutionKey = value2;
        this.mCurrentStatus = TestStatus.START;
        refreshSpeedTestData(null);
        LiveCoreUploadBWProbe liveCoreUploadBWProbe = this.mLiveCoreUploadBWProbe;
        C0QJ1 c0qj1 = this.mDnsOptimizer;
        if (c0qj1 != null) {
            c0qj1.start();
        }
        C0QJ1 c0qj12 = this.mDnsOptimizer;
        if (c0qj12 != null) {
            dnsOptimizerLIZ = c0qj12.LIZ();
        }
        liveCoreUploadBWProbe.setDns(dnsOptimizerLIZ);
        this.mTestTotalNum = 0L;
    }

    public final void refreshButtonUi(TestStatus testStatus) {
        String string;
        Drawable drawableLJIIJJI;
        int i = C1447560nfD.LIZ[testStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        string = getString(R.string.__res_0x7f11911b);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860d1);
                        Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (isCdnUnTestable()) {
                        string = getString(R.string.__res_0x7f119119);
                        Intrinsics.checkNotNull(string);
                    } else {
                        string = getString(R.string.__res_0x7f11911a);
                        Intrinsics.checkNotNull(string);
                    }
                    drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860d1);
                    Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
                }
            } else {
                string = getString(R.string.__res_0x7f11911c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860d1);
                Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            }
        } else {
            string = getString(R.string.__res_0x7f11911d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860d2);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.bv9);
        if (textView != null) {
            textView.setText(string);
            textView.setBackground(drawableLJIIJJI);
        }
    }

    public final void addWithLimit(List<C2526109oO> list, C2526109oO c2526109oO) {
        String str = c2526109oO.a;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (list.size() > this.mCdnBlackListLimit) {
                list.remove(0);
            }
            list.add(c2526109oO);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bv9);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this.mOnClickListener);
        }
        initAnimation();
        initLoadingUiList();
        initAllView();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        C2359291HGy.LIZLLL().sendLog("live_take_nettest_board_show", C910530Zh2.LIZIZ(), new Object[0]);
    }

    private final String getTestContent(int i, TestStatus testStatus) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("线路");
        sb.append(i);
        int i2 = C1447560nfD.LIZ[testStatus.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "测试中...";
                } else {
                    str = "测试完毕，质量差";
                }
            } else {
                str = "测试完毕，质量良好，满足开播需求";
            }
        } else {
            str = "测试中...";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3835, viewGroup, false);
    }

    public final void refreshItemUiByStatus(List<C1447580nfF> list, int i, TestStatus testStatus) {
        Animation animation;
        C1447580nfF c1447580nfF = (C1447580nfF) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
        if (c1447580nfF != null) {
            ConstraintLayout constraintLayout = c1447580nfF.LIZ;
            if (constraintLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout);
            }
            TextView textView = c1447580nfF.LIZIZ;
            if (textView != null) {
                textView.setText(getTestContent(i, testStatus));
            }
            HSImageView hSImageView = c1447580nfF.LIZJ;
            if (hSImageView != null) {
                OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView, getTestImage(testStatus));
            }
            int i2 = C1447560nfD.LIZ[testStatus.ordinal()];
            if (i2 != 1 && i2 != 4) {
                HSImageView hSImageView2 = c1447580nfF.LIZJ;
                if (hSImageView2 != null) {
                    hSImageView2.clearAnimation();
                    return;
                }
                return;
            }
            HSImageView hSImageView3 = c1447580nfF.LIZJ;
            if (hSImageView3 != null) {
                Animation animation2 = this.mRotateAnimation;
                if (animation2 != null) {
                    animation2.reset();
                } else {
                    animation2 = null;
                }
                hSImageView3.setAnimation(animation2);
            }
            HSImageView hSImageView4 = c1447580nfF.LIZJ;
            if (hSImageView4 == null || (animation = hSImageView4.getAnimation()) == null) {
                return;
            }
            animation.start();
        }
    }
}
