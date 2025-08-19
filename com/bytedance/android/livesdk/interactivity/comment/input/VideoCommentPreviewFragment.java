package com.bytedance.android.livesdk.interactivity.comment.input;

import X.AbstractC1582200rAN;
import X.AbstractC1584510rE6;
import X.C0C4M;
import X.C0C4V;
import X.C0C7H;
import X.C1584810rEa;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C312220C5p;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import Y.AConsumerS119S0100000_32;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.interactivity.api.comment.CommentApi;
import com.bytedance.android.livesdk.interactivity.api.comment.data.VideoCommentShareResponse;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.engine.AudioDeviceModule;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VideoCommentPreviewFragment extends AbsLiveInputSecondaryFragment {
    public static final C1584810rEa Companion = new Object() { // from class: X.0rEa
    };
    public AudioDeviceModule.AudioRenderSink audioRenderSink;
    public AbstractC1584510rE6 bridges;
    public C0C4M callback;
    public int channels;
    public AbstractC1582200rAN inputBridge;
    public InterfaceC1698806eF<Integer> linkPlayerStateObserver;
    public FrameLayout mAwemeVideoPlayer;
    public boolean mIsAnchor;
    public ViewGroup mLivePlayError;
    public ViewGroup mLivePlayLoading;
    public Button mLivePlayRetryBtn;
    public LiveDoubleColorBallAnimationView mLoadingProgress;
    public View mPreviewBackBtn;
    public boolean mVideoNeedPinTop;
    public ViewGroup mVideoPinCheck;
    public ImageView mVideoPinSelectIcon;
    public ViewGroup mVideoPinSend;
    public int samples;
    public C0C4V videoInfo;
    public boolean videoPlaying;
    public boolean newInputDialog = true;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public final int DEFAULT_PREVEW_DIALOG_HEIGHT = 1400;

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/comment/input/VideoCommentPreviewFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoCommentPreviewFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public String getTAG() {
        return "VideoCommentPreviewFragment";
    }

    private final void logVideoCommentPreviewShow() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_preview", logCommonData(), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public int getPageHeight() {
        AbstractC1582200rAN abstractC1582200rAN;
        if (this.newInputDialog && (abstractC1582200rAN = this.inputBridge) != null && abstractC1582200rAN.LJJJJ() > 0) {
            AbstractC1582200rAN abstractC1582200rAN2 = this.inputBridge;
            if (abstractC1582200rAN2 != null) {
                return abstractC1582200rAN2.LJJJJ();
            }
            return this.DEFAULT_PREVEW_DIALOG_HEIGHT;
        }
        return this.DEFAULT_PREVEW_DIALOG_HEIGHT;
    }

    public final void logVideoCommentPreviewClick() {
        String str;
        Map<String, String> mapLogCommonData = logCommonData();
        if (this.videoPlaying) {
            str = "play";
        } else {
            str = "pause";
        }
        mapLogCommonData.put("action_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_preview_click", mapLogCommonData, new Object[0]);
    }

    public final void logVideoCommentPreviewSend() {
        String str;
        Map<String, String> mapLogCommonData = logCommonData();
        if (this.mVideoNeedPinTop) {
            str = "on";
        } else {
            str = "off";
        }
        mapLogCommonData.put("pin_status", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_send", mapLogCommonData, new Object[0]);
    }

    public final void logVideoCommentPreviewSendSuccess() {
        String str;
        Map<String, String> mapLogCommonData = logCommonData();
        if (this.mVideoNeedPinTop) {
            str = "on";
        } else {
            str = "off";
        }
        mapLogCommonData.put("pin_status", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_send_success", mapLogCommonData, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.dispose();
        if (!this.mIsAnchor) {
            C0C7H.LJIIJ().LJIIIZ(this.linkPlayerStateObserver);
        }
    }

    public final void refreshPinCheckStatus() {
        if (this.mVideoNeedPinTop) {
            ImageView imageView = this.mVideoPinSelectIcon;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f087267);
                return;
            }
            return;
        }
        ImageView imageView2 = this.mVideoPinSelectIcon;
        if (imageView2 == null) {
            return;
        }
        imageView2.setBackgroundResource(R.drawable.__res_0x7f087268);
    }

    public VideoCommentPreviewFragment() {
        Boolean boolLIZ = InterfaceC1584170rDY.LJIJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.mVideoNeedPinTop = boolLIZ.booleanValue();
        this.mIsAnchor = true;
        this.linkPlayerStateObserver = new InterfaceC1698806eF() { // from class: X.0rEd
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                C0C4M c0c4m;
                Integer num = (Integer) obj;
                if ((num == null || num.intValue() != 2) && (c0c4m = this.a.callback) != null) {
                    c0c4m.closeDialog();
                }
            }
        };
        this.videoPlaying = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long getPlayerWrapperPointer() {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            java.lang.String r0 = "requireService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r1 = (com.bytedance.android.live.liveinteract.api.IInteractService) r1
            boolean r0 = r7.mIsAnchor
            r3 = 0
            if (r0 == 0) goto Lae
            X.0C3F r0 = r1.getVideoTalkService()
            if (r0 == 0) goto Lab
            X.0C3F r0 = r1.getVideoTalkService()
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Lab
            X.0C3F r0 = r1.getVideoTalkService()
            X.0Ovs r5 = r0.getLiveStream()
        L2a:
            X.0C3I r0 = r1.getAudioTalkService()
            if (r0 == 0) goto L42
            X.0C3I r0 = r1.getAudioTalkService()
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto L42
            X.0C3I r0 = r1.getAudioTalkService()
            X.0Ovs r5 = r0.getLiveStream()
        L42:
            r1 = 0
            if (r5 == 0) goto Lec
            com.ss.avframework.engine.AudioDeviceModule$AudioRenderSink r0 = r7.audioRenderSink
            if (r0 != 0) goto L86
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r5.getLiveCore()
            com.ss.avframework.engine.AudioDeviceModule r6 = r0.getADM()
            if (r6 == 0) goto La6
            com.ss.avframework.utils.TEBundle r4 = r6.getParameter()
            if (r4 == 0) goto La7
            java.lang.String r0 = "adm_audio_player_sample"
            int r0 = r4.getInt(r0)
        L60:
            r7.samples = r0
            if (r4 == 0) goto La4
            java.lang.String r0 = "adm_audio_player_channel"
            int r0 = r4.getInt(r0)
        L6a:
            r7.channels = r0
            if (r6 == 0) goto L75
            r6.startPlayer()
            com.ss.avframework.engine.AudioDeviceModule$AudioRenderSink r3 = r6.createRenderSink()
        L75:
            r7.audioRenderSink = r3
            if (r3 == 0) goto L7c
            r3.setQuirks(r1)
        L7c:
            com.ss.avframework.engine.AudioDeviceModule$AudioRenderSink r3 = r7.audioRenderSink
            if (r3 == 0) goto L86
            r0 = 1053609165(0x3ecccccd, float:0.4)
            r3.setVolume(r0)
        L86:
            com.ss.avframework.engine.AudioDeviceModule$AudioRenderSink r4 = r7.audioRenderSink
            if (r4 == 0) goto Lec
            int r3 = r7.samples
            int r2 = r7.channels
            com.bytedance.android.livesdk.config.LIVE_ACQUAINTANCE_ENABLE_LIVE_CORE_STATUS_REPORT r0 = com.bytedance.android.livesdk.config.LIVE_ACQUAINTANCE_ENABLE_LIVE_CORE_STATUS_REPORT.INSTANCE
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            long r0 = r5.v(r4, r3, r2, r0)
            return r0
        La4:
            r0 = 2
            goto L6a
        La6:
            r4 = r3
        La7:
            r0 = 44100(0xac44, float:6.1797E-41)
            goto L60
        Lab:
            r5 = r3
            goto L2a
        Lae:
            X.0C3F r0 = r1.getVideoTalkService()
            if (r0 == 0) goto Lea
            X.0C3F r0 = r1.getVideoTalkService()
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Lea
            X.0C3F r0 = r1.getVideoTalkService()
            X.0Ovs r5 = r0.getLiveStream()
        Lc6:
            X.0C3I r0 = r1.getAudioTalkService()
            if (r0 == 0) goto Lde
            X.0C3I r0 = r1.getAudioTalkService()
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Lde
            X.0C3I r0 = r1.getAudioTalkService()
            X.0Ovs r5 = r0.getLiveStream()
        Lde:
            X.0Ovs r0 = r1.getGuestRtcLiveStream()
            if (r0 == 0) goto L42
            X.0Ovs r5 = r1.getGuestRtcLiveStream()
            goto L42
        Lea:
            r5 = r3
            goto Lc6
        Lec:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment.getPlayerWrapperPointer():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> logCommonData() {
        /*
            r9 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r0 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r0
            r5 = 3
            r2 = 0
            r7 = 0
            if (r0 == 0) goto Lde
            X.0rPs r6 = r0.getRoomDataContext(r7, r2)
        L12:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            if (r6 == 0) goto Ld9
            X.04Zt r0 = r6.getRoom()
            if (r0 == 0) goto Ld9
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Ld9
            java.lang.String r8 = r0.getOwnerUserIdString()
        L2b:
            X.04Zt r0 = r6.getRoom()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L41
            long r0 = r0.getRoomId()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L41:
            if (r6 == 0) goto Ld5
            java.lang.Boolean r1 = r6.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld5
            java.lang.String r6 = "anchor"
        L51:
            X.0C4V r0 = r9.videoInfo
            if (r0 == 0) goto Ld2
            java.lang.Integer r0 = r0.LJFF
            if (r0 == 0) goto Ld2
            int r1 = r0.intValue()
            r0 = 1
            if (r1 == r0) goto Lcf
            r0 = 2
            if (r1 == r0) goto Lcc
            if (r1 != r5) goto Ld2
            java.lang.String r5 = "create"
        L67:
            X.0C4V r0 = r9.videoInfo
            if (r0 == 0) goto L73
            java.lang.Long r0 = r0.LIZ
            if (r0 == 0) goto L73
            long r2 = r0.longValue()
        L73:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getLiveTypeForLog()
            java.lang.String r0 = "live_type"
            r4.put(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "room_id"
            r4.put(r0, r1)
            java.lang.String r0 = "user_type"
            r4.put(r0, r6)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getFunctionTypeForLog()
            java.lang.String r0 = "function_type"
            r4.put(r0, r1)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getFunctionTypeForLog()
            java.lang.String r0 = "function_type2"
            r4.put(r0, r1)
            java.lang.String r0 = "tab_send"
            r4.put(r0, r5)
            java.lang.String r1 = "video_id"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r4.put(r1, r0)
            return r4
        Lcc:
            java.lang.String r5 = "favorite"
            goto L67
        Lcf:
            java.lang.String r5 = "like"
            goto L67
        Ld2:
            java.lang.String r5 = "watched"
            goto L67
        Ld5:
            java.lang.String r6 = "guest"
            goto L51
        Ld9:
            r8 = r7
            if (r6 == 0) goto L41
            goto L2b
        Lde:
            r6 = r7
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment.logCommonData():java.util.Map");
    }

    public final void shareAwemeVideo() {
        long id;
        long jLongValue;
        int iIntValue;
        Observable<C941030aUE<VideoCommentShareResponse>> observableVideoPinShare;
        Disposable disposableSubscribe;
        Integer num;
        Long l;
        Long l2;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        long jLongValue2 = 0;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        C0C4V c0c4v = this.videoInfo;
        if (c0c4v != null && (l2 = c0c4v.LIZ) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        C0C4V c0c4v2 = this.videoInfo;
        if (c0c4v2 != null && (l = c0c4v2.LIZIZ) != null) {
            jLongValue2 = l.longValue();
        }
        C0C4V c0c4v3 = this.videoInfo;
        if (c0c4v3 != null && (num = c0c4v3.LJFF) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        CommentApi commentApi = (CommentApi) LiveClient.get().getService(CommentApi.class);
        if (commentApi != null && (observableVideoPinShare = commentApi.videoPinShare(id, jLongValue, jLongValue2, iIntValue)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableVideoPinShare.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(id, this, 28), 304), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 680), 304))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            }
        }
    }

    public final void startQueryAwemeVideoInfo(long j) {
        if (j <= 0) {
            ToastUtil.centerToast(R.string.__res_0x7f1190cd);
            if (this.bridges != null) {
                InputDialogFragmentSwitchType switchType = InputDialogFragmentSwitchType.SLIDE_RIGHT;
                Intrinsics.checkNotNullParameter(switchType, "switchType");
            }
            AbstractC1582200rAN abstractC1582200rAN = this.inputBridge;
            if (abstractC1582200rAN != null) {
                abstractC1582200rAN.LJJI(InputDialogFragmentSwitchType.SLIDE_RIGHT, this);
                return;
            }
            return;
        }
        showLoadingOrError(true, false);
        Disposable disposableQueryAweme = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).queryAweme(j, new IMiddlewareHostBusiness.AwemeQueryCallBack() { // from class: X.0rEf
            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onBatchSuccess(HashMap<Long, Object> map) {
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onSuccess(Object obj, long j2) {
                if (obj != null) {
                    this.LIZ.loadLiveAwemeVideoPlayerWidget(obj);
                    this.LIZ.showLoadingOrError(false, false);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1190cd);
                    this.LIZ.showLoadingOrError(false, true);
                }
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onFailure(String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    ToastUtil.centerToast(str2);
                } else if (!TextUtils.isEmpty(str3)) {
                    ToastUtil.centerToast(str3);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1190cd);
                }
                this.LIZ.showLoadingOrError(false, true);
            }
        });
        if (disposableQueryAweme != null) {
            RxUtilKt.LIZIZ(disposableQueryAweme, this.compositeDisposable);
        }
    }

    public final void loadLiveAwemeVideoPlayerWidget(Object obj) {
        this.videoPlaying = true;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentV2 livePureVideoPlayFragmentV2 = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getLivePureVideoPlayFragmentV2(obj, getPageHeight() - C1621630sBy.LIZJ(100.0f), getContext(), getPlayerWrapperPointer());
        if (livePureVideoPlayFragmentV2 != null) {
            livePureVideoPlayFragmentV2.setCallback(new IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback() { // from class: X.0rEg
                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onDismiss() {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlayCompletedFirstTime(String str) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlayFailed(String str, String str2) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlaying(String str) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onRenderFirstFrame(String str) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onShow() {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onResumePlay(String str, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZ.videoPlaying = true;
                    if ("click".equals(source)) {
                        this.LIZ.logVideoCommentPreviewClick();
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPausePlay(String str, long j, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZ.videoPlaying = false;
                    if ("click".equals(source)) {
                        this.LIZ.logVideoCommentPreviewClick();
                    }
                }
            });
            Fragment fragmentAsFragment = livePureVideoPlayFragmentV2.asFragment();
            if (fragmentAsFragment != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.o91, fragmentAsFragment, "VideoCommentPreviewFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    public final void showLoadingOrError(boolean z, boolean z2) {
        if (z) {
            ViewGroup viewGroup = this.mLivePlayLoading;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.mLoadingProgress;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.startAnimate();
            }
        } else {
            ViewGroup viewGroup2 = this.mLivePlayLoading;
            if (viewGroup2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.mLoadingProgress;
            if (liveDoubleColorBallAnimationView2 != null) {
                liveDoubleColorBallAnimationView2.stopAnimate();
            }
        }
        if (z2) {
            ViewGroup viewGroup3 = this.mLivePlayError;
            if (viewGroup3 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup3);
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.mLivePlayError;
        if (viewGroup4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0C4V c0c4v = this.videoInfo;
        if (c0c4v != null && (l = c0c4v.LIZ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        startQueryAwemeVideoInfo(jLongValue);
        logVideoCommentPreviewShow();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C312220C5p.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 679), 304)), this.compositeDisposable);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0146  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
