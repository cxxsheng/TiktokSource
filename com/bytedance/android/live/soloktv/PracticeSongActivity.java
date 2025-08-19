package com.bytedance.android.live.soloktv;

import O.O;
import X.C071K;
import X.C071L;
import X.C0WOM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1446110ncs;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C313670CBe;
import X.C647340PKn;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653490PdQ;
import X.C653550PdW;
import X.C653580PdZ;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C654920Pfj;
import X.C656230Phq;
import X.C658210Pl2;
import X.C662830PsU;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1591810rPs;
import X.InterfaceC20519615Ax;
import X.InterfaceC653090Pcm;
import X.InterfaceC653610Pdc;
import Y.AConsumerS102S0100000_15;
import Y.AOSubscribeS364S0200000_15;
import Y.AObjectS153S0100000_15;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.soloktv.PracticeSongActivity;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.model.WiredHeadsetConnectState;
import com.bytedance.android.livesdk.chatroom.model.WirelessHeadsetState;
import com.bytedance.android.livesdk.event.RoomEnterEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PracticeSongActivity extends BaseSoloKtvActivity implements InterfaceC653090Pcm {
    public PracticeSongFragment c;
    public Bitmap d;
    public final C656230Phq e = new InterfaceC20519615Ax() { // from class: X.0Phq
        @Override // X.InterfaceC20519615Ax
        public final void LIZ() {
        }

        @Override // X.InterfaceC20519615Ax
        public final void LIZJ() {
        }

        @Override // X.InterfaceC20519615Ax
        public final void onCallEnd() {
        }

        @Override // X.InterfaceC20519615Ax
        public final void LIZIZ() {
            this.LIZ.finish();
        }
    };
    public final ActivityResultLauncher<Intent> f;
    public final ActivityResultLauncher<Intent> g;
    public final ActivityResultLauncher<Intent> h;
    public final C0WOM i;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        PracticeSongFragment practiceSongFragment = this.c;
        if (practiceSongFragment != null) {
            practiceSongFragment.BV();
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, this.i);
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C652710PcA.LJJJJIZL("back");
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIILIIL();
        }
        SoloKtvRecordManager soloKtvRecordManager2 = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager2 != null) {
            soloKtvRecordManager2.LJIILL();
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C653580PdZ.G.getClass();
        DownloadServiceImpl downloadServiceImpl = C652510Pbq.LIZ().s;
        if (downloadServiceImpl != null) {
            downloadServiceImpl.LIZJ();
            downloadServiceImpl.LIZ = null;
            Disposable disposable = downloadServiceImpl.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            downloadServiceImpl.LIZJ = null;
            downloadServiceImpl.LIZLLL = null;
            downloadServiceImpl.LJ = null;
            downloadServiceImpl.LJFF = null;
            downloadServiceImpl.LJI = null;
            downloadServiceImpl.LJII = null;
            downloadServiceImpl.LJIIIIZZ = null;
        }
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            iMiddlewareHostBusiness.unregisterCallStatusListener(this.e);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJFF = soloKtvRecordManager.LIZLLL.getValue();
            soloKtvRecordManager.LJIILJJIL();
            soloKtvRecordManager.LJ = true;
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sol.pra8", "com_bytedance_android_live_soloktv_PracticeSongActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.sol.pra8", "com_bytedance_android_live_soloktv_PracticeSongActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Phq] */
    public PracticeSongActivity() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(WiredHeadsetConnectState.class).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(94), 140), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(95), 140)), this.a);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(WirelessHeadsetState.class).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(96), 140), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(97), 140)), this.a);
        ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult = new ActivityResultContracts$StartActivityForResult();
        ActivityResultCallback activityResultCallback = new ActivityResultCallback() { // from class: X.0PhZ
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(activityResult);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(ActivityResult activityResult) {
                PracticeSongFragment practiceSongFragment;
                PracticeSongFragment practiceSongFragment2 = this.LIZ.c;
                if (practiceSongFragment2 != null) {
                    practiceSongFragment2.KV("preview", "");
                }
                C653580PdZ.G.getClass();
                C652510Pbq.LIZ().fl1("record");
                if (activityResult.getResultCode() == 1 && (practiceSongFragment = this.LIZ.c) != null) {
                    PracticeSongViewModel practiceSongViewModel = practiceSongFragment.g;
                    if (practiceSongViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        practiceSongViewModel = null;
                    }
                    practiceSongViewModel.getClass();
                    practiceSongViewModel.gl1(new C653100Pcn((Object) null));
                }
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(activityResultContracts$StartActivityForResult, activityResultCallback);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.f = activityResultLauncherRegisterForActivityResult;
        ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult2 = new ActivityResultContracts$StartActivityForResult();
        ActivityResultCallback activityResultCallback2 = new ActivityResultCallback() { // from class: X.0Pha
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    PracticeSongFragment practiceSongFragment = this.LIZ.c;
                    if (practiceSongFragment != null) {
                        practiceSongFragment.KV("preview", "");
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback2);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(activityResultContracts$StartActivityForResult2, activityResultCallback2);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.g = activityResultLauncherRegisterForActivityResult2;
        ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult3 = new ActivityResultContracts$StartActivityForResult();
        ActivityResultCallback activityResultCallback3 = new ActivityResultCallback() { // from class: X.0Phb
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(activityResult);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(ActivityResult activityResult) {
                Intent data;
                SegmentSelectResult segmentSelectResult;
                C653900Pe5 c653900Pe5;
                C653890Pe4 c653890Pe4LIZIZ;
                C653580PdZ.G.getClass();
                C652510Pbq.LIZ().fl1("record");
                if (activityResult.getResultCode() == 2 && (data = activityResult.getData()) != null && (segmentSelectResult = (SegmentSelectResult) data.getParcelableExtra("SELECT_SEGMENT_RESULT")) != null) {
                    PracticeSongActivity practiceSongActivity = this.LIZ;
                    C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
                    if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
                        c653890Pe4LIZIZ.LJIJI(segmentSelectResult);
                    }
                    PracticeSongFragment practiceSongFragment = practiceSongActivity.c;
                    if (practiceSongFragment != null) {
                        practiceSongFragment.NV(segmentSelectResult);
                    }
                }
                PracticeSongFragment practiceSongFragment2 = this.LIZ.c;
                if (practiceSongFragment2 != null) {
                    practiceSongFragment2.KV("clip", "recording");
                }
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback3);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(activityResultContracts$StartActivityForResult3, activityResultCallback3);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult3, "registerForActivityResult(...)");
        this.h = activityResultLauncherRegisterForActivityResult3;
        this.i = new C0WOM();
    }

    public final void Y3() {
        List<Object> lyrics;
        C653900Pe5 c653900Pe5;
        String strLJ;
        C653900Pe5 c653900Pe52;
        C653550PdW c653550PdWLIZLLL;
        PracticeSongFragment practiceSongFragment = this.c;
        if (practiceSongFragment != null) {
            InterfaceC653610Pdc interfaceC653610PdcFV = practiceSongFragment.FV();
            if (interfaceC653610PdcFV != null) {
                lyrics = interfaceC653610PdcFV.getLyrics();
            } else {
                lyrics = null;
            }
            if ((lyrics instanceof List) && lyrics != null) {
                C653580PdZ.G.getClass();
                C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
                if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(lyrics);
                    c653900Pe5.LJ = arrayList;
                    C653890Pe4 c653890Pe4LIZIZ = c653900Pe5.LIZIZ();
                    if (c653890Pe4LIZIZ != null) {
                        c653890Pe4LIZIZ.LJIILL(null);
                    }
                    C653890Pe4 c653890Pe4LIZIZ2 = c653900Pe5.LIZIZ();
                    if (c653890Pe4LIZIZ2 != null) {
                        c653890Pe4LIZIZ2.LJIILIIL("recommend");
                    }
                    C653890Pe4 c653890Pe4LIZIZ3 = c653900Pe5.LIZIZ();
                    if (c653890Pe4LIZIZ3 != null) {
                        C653490PdQ c653490PdQ2 = C652510Pbq.LIZ().j;
                        if (c653490PdQ2 == null || (c653900Pe52 = c653490PdQ2.LIZ) == null || (c653550PdWLIZLLL = c653900Pe52.LIZLLL()) == null || (strLJ = c653550PdWLIZLLL.LJ()) == null) {
                            strLJ = "";
                        }
                        c653890Pe4LIZIZ3.LJIILJJIL(strLJ);
                    }
                }
            }
        }
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 319);
        LiveDialog.Builder builder = new LiveDialog.Builder(this, 2);
        builder.LIZ.LJIIJ = false;
        LiveDialog liveDialogLIZ = builder.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0PcB
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Bitmap> it) {
                C653900Pe5 c653900Pe53;
                Intrinsics.checkNotNullParameter(it, "it");
                C653580PdZ.G.getClass();
                C653490PdQ c653490PdQ3 = C652510Pbq.LIZ().j;
                if (c653490PdQ3 != null) {
                    c653900Pe53 = c653490PdQ3.LIZ;
                } else {
                    c653900Pe53 = null;
                }
                C653560PdX.LIZ.getClass();
                Bitmap bitmapLIZJ = C653560PdX.LIZJ(c653900Pe53);
                if (bitmapLIZJ != null) {
                    it.onNext(bitmapLIZJ);
                } else {
                    it.onError(new Throwable());
                }
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(this, (PracticeSongActivity) liveDialogLIZ, (LiveDialog) aLambdaS899S0100000_15, (Function1<? super Bitmap, Unit>) 9), 140), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, liveDialogLIZ, 48), 140)), this.a);
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() throws Exception {
        ILivePlayerClient currentClient;
        Boolean boolIsAnchor;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C652510Pbq c652510Pbq = C653580PdZ.G;
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        boolean zBooleanValue = false;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJ = false;
            Boolean bool = soloKtvRecordManager.LJFF;
            if (bool != null) {
                soloKtvRecordManager.LJIIIZ(bool.booleanValue());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.i, intentFilter);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.pra8", "com_bytedance_android_live_soloktv_PracticeSongActivity__onResume$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ALogger.e("PracticeSongActivity", O.C("registerReceiver ", e.getMessage()));
        }
        C647340PKn.LJI();
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (boolIsAnchor = interfaceC1591810rPsLJ.isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        }
        boolean zLIZ = C658210Pl2.LIZ();
        if (!zBooleanValue && !zLIZ && (currentClient = C662830PsU.a.getCurrentClient()) != null) {
            currentClient.mute("PracticeSongActivity.onResume");
        }
    }

    public final void X3(Function1<? super Bitmap, Unit> function1) {
        LiveDialog.Builder builder = new LiveDialog.Builder(this, 2);
        builder.LIZ.LJIIJ = false;
        LiveDialog liveDialogLIZ = builder.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
        View viewFindViewById = findViewById(R.id.qc);
        if (viewFindViewById != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS364S0200000_15(this, viewFindViewById, 2));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(this, (PracticeSongActivity) liveDialogLIZ, (LiveDialog) function1, (Function1<? super Bitmap, Unit>) 8), 140), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, liveDialogLIZ, 47), 140));
            if (disposableSubscribe != null) {
                this.a.add(disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC653090Pcm
    public final void LLZLLIL(int i) {
        Unit unit;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C653580PdZ.G.getClass();
                    if (C652510Pbq.LIZ().C == null) {
                        PracticeSongFragment practiceSongFragment = this.c;
                        PracticeSongViewModel practiceSongViewModel = null;
                        if (practiceSongFragment != null) {
                            PracticeSongViewModel practiceSongViewModel2 = practiceSongFragment.g;
                            if (practiceSongViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                practiceSongViewModel2 = null;
                            }
                            MutableLiveData<Boolean> mutableLiveData = practiceSongViewModel2.y;
                            if (mutableLiveData != null) {
                                if (Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                                    mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 53));
                                    unit = Unit.INSTANCE;
                                } else {
                                    PracticeSongFragment practiceSongFragment2 = this.c;
                                    if (practiceSongFragment2 != null) {
                                        PracticeSongViewModel practiceSongViewModel3 = practiceSongFragment2.g;
                                        if (practiceSongViewModel3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                            practiceSongViewModel3 = null;
                                        }
                                        MutableLiveData<Boolean> mutableLiveDataEl1 = practiceSongViewModel3.el1();
                                        if (mutableLiveDataEl1 != null) {
                                            mutableLiveDataEl1.observe(this, new AObjectS153S0100000_15(this, 54));
                                            unit = Unit.INSTANCE;
                                        }
                                    }
                                }
                                if (unit != null) {
                                    return;
                                }
                            }
                        }
                        PracticeSongFragment practiceSongFragment3 = this.c;
                        if (practiceSongFragment3 != null) {
                            PracticeSongViewModel practiceSongViewModel4 = practiceSongFragment3.g;
                            if (practiceSongViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                practiceSongViewModel = practiceSongViewModel4;
                            }
                            MutableLiveData<Boolean> mutableLiveDataEl12 = practiceSongViewModel.el1();
                            if (mutableLiveDataEl12 != null) {
                                mutableLiveDataEl12.observe(this, new AObjectS153S0100000_15(this, 55));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Y3();
                    return;
                }
                return;
            }
            X3(new ALambdaS899S0100000_15(this, 318));
            return;
        }
        X3(new ALambdaS899S0100000_15(this, 317));
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name = PracticeSongActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (((Boolean) C668970Q5s.LJJIIZI.getValue(null, C668970Q5s.LIZ[30])).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        }
        super.onCreate(bundle);
        if (C1606010rmm.LIZIZ != null && bundle == null) {
            MiddlewareLiveLogger.inst().addSendLogFilter("SoloParamLogInjectorId", C654920Pfj.a);
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
            }
            Window window3 = getWindow();
            if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
                C071L c071l = C071K.LIZJ;
                c071l.LIZ();
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setStatusBarColor(0);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d29e7);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            PracticeSongFragment practiceSongFragment = new PracticeSongFragment();
            this.c = practiceSongFragment;
            fragmentTransactionBeginTransaction.replace(R.id.qc, practiceSongFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1446110ncs.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 315), 140));
            if (disposableSubscribe != null) {
                this.a.add(disposableSubscribe);
            }
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(RoomEnterEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 316), 140));
            if (disposableSubscribe2 != null) {
                this.a.add(disposableSubscribe2);
            }
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                iMiddlewareHostBusiness.registerCallStatusListener(this.e);
                return;
            }
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PracticeSongActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
