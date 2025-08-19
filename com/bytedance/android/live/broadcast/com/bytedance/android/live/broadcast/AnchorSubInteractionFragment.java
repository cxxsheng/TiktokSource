package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast;

import X.C061U;
import X.C0BVO;
import X.C0QK2;
import X.C1429605bv;
import X.C1454440nqJ;
import X.C1454450nqK;
import X.C1454470nqM;
import X.C1454500nqP;
import X.C1638406Mx;
import X.C1713006gX;
import X.C2359291HGy;
import X.C672360QIt;
import X.C916080Zpz;
import X.C944660aa5;
import X.InterfaceC1129004Mz;
import X.InterfaceC1450170njQ;
import X.InterfaceC1453800npH;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AObserverS260S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveMultiCameraRtcManager;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.api.CommonMultiCameraApi;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorSubInteractionFragment extends MiddleAbsInteractionFragment implements InterfaceC1453800npH, Parcelable, InterfaceC1129004Mz {
    public final String TAG;
    public DataCenter dataCenter;
    public ViewGroup mContainer;
    public C0QK2 mIBroadcastFunctionBridge;
    public ViewTreeObserver.OnGlobalLayoutListener mLayoutListener;
    public View mRootView;
    public InterfaceC316240CLb mVideoClientFactory;
    public C1429605bv playStatusView;
    public C1454440nqJ presenter;
    public LinearLayout reverseCameraButton;
    public Long roomId;
    public View rootView;
    public RTCInfo rtcInfo;
    public C0BVO rtcManager;
    public ConstraintLayout topBarContainer;
    public Long viewId;
    public C1454450nqK viewModel;
    public C1454470nqM volumeStatusView;

    /* renamed from: com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment_-474161384_com_bytedance_android_live_pushstream_ILiveStream_resume, reason: not valid java name */
    public static void m291xe57c4bb(InterfaceC639450Ovs interfaceC639450Ovs, String str) {
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-474161384);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.resume(str);
    }

    public static void com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment_1874102064_com_bytedance_android_live_pushstream_ILiveStream_stop(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200003, interfaceC639450Ovs)) {
            interfaceC639450Ovs.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200003, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1874102064);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200003, "com/bytedance/android/live/pushstream/ILiveStream", "stop", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.stop();
    }

    public static void com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment_1874102064_com_bytedance_android_live_pushstream_ILiveStream_stopVideoCapture(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1874102064);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.stopVideoCapture();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public MiddlewareRoomWidget getKtvControlWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public MiddlewareBaseLayerContext getLiveLayerContext() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public MiddlewareRoomContext getMiddlewareDataContext() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/com/bytedance/android/live/broadcast/AnchorSubInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorSubInteractionFragment";
    }

    @Override // X.InterfaceC1453800npH
    public void notifyStreamReady() {
    }

    @Override // X.InterfaceC1453800npH
    public void onSurfaceRenderReady() {
    }

    @Override // X.InterfaceC1453800npH
    public Fragment self() {
        return this;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public void setKtvControlWidget(MiddlewareRoomWidget middlewareRoomWidget) {
    }

    @Override // X.InterfaceC1453800npH
    public void setLiveBroadcastFragment(C061U c061u) {
    }

    @Override // X.InterfaceC1453800npH
    public void stopLive() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public void updatePublicScreenWidth(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public AnchorSubInteractionFragment() {
        this.TAG = "AnchorSubInteractionFragment";
    }

    @Override // X.InterfaceC1129004Mz
    public boolean onBackPressed() {
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_sub_broadcast_room_close_page", Boolean.TRUE);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC639450Ovs liveStream = getLiveStream();
        if (liveStream != null) {
            m291xe57c4bb(liveStream, "push stream resume");
        }
    }

    private final void adaptStatusBar() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
    }

    private final void initViewModelObserver() {
        MutableLiveData<Integer> mutableLiveData;
        C1454450nqK c1454450nqK = this.viewModel;
        if (c1454450nqK != null && (mutableLiveData = c1454450nqK.e) != null) {
            mutableLiveData.observe(this, new C1638406Mx(new ALambdaS914S0100000_30(this, 123)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.mLayoutListener != null) {
            View view = this.mRootView;
            Intrinsics.checkNotNull(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this.mLayoutListener);
        }
        closeLive();
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, X.C0PWF
    public DataCenter getDataCenter() {
        DataCenter dataCenter;
        InterfaceC1450170njQ interfaceC1450170njQFe;
        try {
            if (this.dataCenter == null) {
                C0QK2 c0qk2 = this.mIBroadcastFunctionBridge;
                if (c0qk2 != null && (interfaceC1450170njQFe = c0qk2.Fe()) != null) {
                    dataCenter = interfaceC1450170njQFe.getDataCenter();
                } else {
                    dataCenter = null;
                }
                this.dataCenter = dataCenter;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.c.b.a.l.bro.anc124", "gdce", "java/lang/Exception", ProfileManager.VERSION);
        }
        return this.dataCenter;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC639450Ovs liveStream = getLiveStream();
        if (liveStream != null) {
            liveStream.pause("push stream pause");
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM, null, null, null);
        c944660aa5LIZJ.LIZJ("viewDisappear_pause");
        c944660aa5LIZJ.LJIIIIZZ("pause", "status_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    private final void startRtcPush() {
        RTCInfo rTCInfo;
        String rtcExtraInfo;
        String userId;
        RTCInfo rTCInfo2 = this.rtcInfo;
        String userId2 = null;
        if (rTCInfo2 != null && rTCInfo2.getRtcExtraInfo() != null && (rTCInfo = this.rtcInfo) != null && rTCInfo.getUserId() != null && getLiveStream() != null) {
            C1454440nqJ c1454440nqJ = this.presenter;
            if (c1454440nqJ != null) {
                C0BVO c0bvo = this.rtcManager;
                RTCInfo rTCInfo3 = this.rtcInfo;
                if (rTCInfo3 != null) {
                    rtcExtraInfo = rTCInfo3.getRtcExtraInfo();
                } else {
                    rtcExtraInfo = null;
                }
                Intrinsics.checkNotNull(rtcExtraInfo);
                RTCInfo rTCInfo4 = this.rtcInfo;
                if (rTCInfo4 != null) {
                    userId = rTCInfo4.getUserId();
                } else {
                    userId = null;
                }
                Intrinsics.checkNotNull(userId);
                c1454440nqJ.LIZIZ(c0bvo, rtcExtraInfo, userId, this.viewId, getDataCenter());
            }
            C1454440nqJ c1454440nqJ2 = this.presenter;
            if (c1454440nqJ2 != null) {
                c1454440nqJ2.LIZ("摄像头连接成功");
            }
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_JOIN, String.valueOf(this.roomId), null, "subBroadcast");
            c944660aa5LIZJ.LJIIIIZZ("subDevice", "device_type");
            RTCInfo rTCInfo5 = this.rtcInfo;
            if (rTCInfo5 != null) {
                userId2 = rTCInfo5.getUserId();
            }
            c944660aa5LIZJ.LJIIIIZZ(userId2, "rtcUid");
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }

    public final void closeLive() {
        InterfaceC639450Ovs liveStream;
        C0BVO c0bvo;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value;
        C1454450nqK c1454450nqK = this.viewModel;
        if (c1454450nqK != null && (mutableLiveData2 = c1454450nqK.b) != null && (value = mutableLiveData2.getValue()) != null && value.booleanValue()) {
            return;
        }
        C1454440nqJ c1454440nqJ = this.presenter;
        if (c1454440nqJ != null) {
            c1454440nqJ.LIZ("连接已断开");
        }
        C1454450nqK c1454450nqK2 = this.viewModel;
        if (c1454450nqK2 != null && (mutableLiveData = c1454450nqK2.b) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C1713006gX.LIZLLL().getClass();
        Disposable disposableSubscribe = ((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).deleteView(this.roomId, C916080Zpz.LIZIZ(new Long[]{this.viewId}), 3, null).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, BuildConfig.VERSION_CODE), 79), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 122), 79));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, this);
        C0BVO c0bvo2 = this.rtcManager;
        if (c0bvo2 != null && c0bvo2.isEngineOn() && (c0bvo = this.rtcManager) != null) {
            c0bvo.LIZIZ();
        }
        InterfaceC639450Ovs liveStream2 = getLiveStream();
        if (liveStream2 != null) {
            com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment_1874102064_com_bytedance_android_live_pushstream_ILiveStream_stop(liveStream2);
        }
        if (C672360QIt.LIZ.getValue().booleanValue() && (liveStream = getLiveStream()) != null) {
            com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment_1874102064_com_bytedance_android_live_pushstream_ILiveStream_stopVideoCapture(liveStream);
        }
        InterfaceC639450Ovs liveStream3 = getLiveStream();
        if (liveStream3 != null) {
            liveStream3.release();
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_CLOSE, String.valueOf(this.roomId), null, "subBroadcast");
        c944660aa5LIZJ.LJIIIIZZ("subDevice", "device_type");
        c944660aa5LIZJ.LIZ().LIZ();
        GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0BVa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.requireActivity().finish();
            }
        }, 500L);
    }

    @Override // X.InterfaceC1453800npH
    public void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.mLiveStream = interfaceC639450Ovs;
    }

    @Override // X.InterfaceC1453800npH
    public void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
        this.mVideoClientFactory = interfaceC316240CLb;
    }

    public final void mobConfirmPopClick(String str) {
        C2359291HGy.LIZLLL().sendLog("subdevice_disconnect_confirm_pop_click", MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(this.roomId)), TuplesKt.to("click_name", str)), new Object[0]);
    }

    public final void initViews(View view) {
        LinearLayout linearLayout;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        this.mRootView = view;
        this.mContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32);
        this.reverseCameraButton = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7b);
        this.topBarContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.amj);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1454470nqM c1454470nqM = new C1454470nqM(context, this.viewModel, this.rtcManager);
        this.volumeStatusView = c1454470nqM;
        ConstraintLayout constraintLayout = this.topBarContainer;
        if (constraintLayout != null) {
            constraintLayout.addView(c1454470nqM);
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.playStatusView = new C1429605bv(context2, this.viewModel, getDataCenter());
        ConstraintLayout constraintLayout2 = this.topBarContainer;
        if (constraintLayout2 != null) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.bottomToBottom = 0;
            layoutParams.topToTop = 0;
            layoutParams.endToEnd = 0;
            constraintLayout2.addView(this.playStatusView, layoutParams);
        }
        InterfaceC639450Ovs liveStream = getLiveStream();
        if (liveStream != null) {
            C1454470nqM c1454470nqM2 = this.volumeStatusView;
            if (c1454470nqM2 != null) {
                if (liveStream.audioMute()) {
                    i = 5;
                } else {
                    i = 8;
                }
                c1454470nqM2.f = new C1454500nqP(0, i);
                C0BVO c0bvo = c1454470nqM2.b;
                if (c0bvo != null) {
                    c0bvo.LJIIIIZZ(c1454470nqM2.i);
                }
            }
            C1454470nqM c1454470nqM3 = this.volumeStatusView;
            if (c1454470nqM3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1454470nqM3, new ACListenerS67S0100000_30(this, 5));
            }
        }
        if (getLiveStream() != null && (linearLayout = this.reverseCameraButton) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS41S0100000_3(this, 17));
        }
        adaptStatusBar();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1454450nqK c1454450nqK = (C1454450nqK) ViewModelProviders.of(this).get(C1454450nqK.class);
        this.viewModel = c1454450nqK;
        if (c1454450nqK != null) {
            c1454450nqK.a = this.roomId;
        }
        this.rootView = view;
        this.mWidgetManager = RecyclableWidgetManager.GV(this, view);
        LiveMultiCameraRtcManager liveMultiCameraRtcManager = new LiveMultiCameraRtcManager(getLiveStream());
        this.rtcManager = liveMultiCameraRtcManager;
        this.presenter = new C1454440nqJ(this, this.viewModel, liveMultiCameraRtcManager, getLiveStream());
        initViews(view);
        initViewModelObserver();
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("data_sub_broadcast_room_close_page", new AObserverS260S0100000_30(this, 0));
        }
        startRtcPush();
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_MULTICAMERA_SUBBROADCAST_ONCREATE, String.valueOf(this.roomId), null, "subBroadcast");
        c944660aa5LIZJ.LJIIIIZZ("subDevice", "device_type");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bb2, viewGroup, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorSubInteractionFragment(C0QK2 shellFragment, RTCInfo rTCInfo, Long l, Long l2) {
        this();
        Intrinsics.checkNotNullParameter(shellFragment, "shellFragment");
        this.mIBroadcastFunctionBridge = shellFragment;
        this.viewId = l;
        this.rtcInfo = rTCInfo;
        this.roomId = l2;
    }
}
