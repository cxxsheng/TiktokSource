package com.bytedance.android.livesdk.interactivity.comment.input;

import X.AbstractC1582200rAN;
import X.AbstractC1584510rE6;
import X.C0C4M;
import X.C0C7H;
import X.C1303204wd;
import X.C1584820rEb;
import X.C1584910rEk;
import X.C1584950rEo;
import X.C1584960rEp;
import X.C1584970rEq;
import X.C1584980rEr;
import X.C1584990rEs;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C288080BAt;
import X.C632902Se;
import X.C849740XEz;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC286940B6j;
import Y.AConsumerS119S0100000_32;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.interactivity.api.comment.video.VideoApi;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.app.LiveCommonConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class VideoCommentSearchFragment extends AbsLiveInputSecondaryFragment implements InterfaceC286940B6j {
    public static final C1584820rEb Companion = new Object() { // from class: X.0rEb
    };
    public static final String EMPTY_IMAGE_URL;
    public static final String ERROR_IMAGE_URL;
    public C849740XEz adapter;
    public AudioDeviceModule.AudioRenderSink audioRenderSink;
    public AbstractC1584510rE6 bridges;
    public C0C4M callback;
    public int channels;
    public AbstractC1582200rAN inputBridge;
    public C288080BAt loadMoreScrollListener;
    public long mCursor;
    public boolean mRequesting;
    public boolean mScrolling;
    public ViewGroup mSearchActionBtn;
    public long mSearchActionId;
    public ViewGroup mSearchBackBtn;
    public ViewGroup mSearchClearBtn;
    public ImageView mSearchClearIcon;
    public EditText mSearchEditView;
    public HSImageView mSearchEmptyIcon;
    public ViewGroup mSearchEmptyPanel;
    public ViewGroup mSearchLoadingPanel;
    public LiveDoubleColorBallAnimationView mSearchLoadingView;
    public Button mSearchReloadBtn;
    public HSImageView mSearchReloadIcon;
    public ViewGroup mSearchReloadPanel;
    public boolean mShouldShowPinButton;
    public RecyclerView recyclerView;
    public int samples;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public boolean mIsAnchor = true;
    public boolean mHasMore = true;
    public String mSearchWord = "";
    public final HashSet<Long> mCurrentSendVideoId = new HashSet<>();
    public final HashSet<Long> mQueryAwemeQueue = new HashSet<>();
    public InterfaceC1698806eF<Integer> linkPlayerStateObserver = new InterfaceC1698806eF() { // from class: X.0rEe
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            C0C4M c0c4m;
            Integer num = (Integer) obj;
            if (num != null && num.intValue() != 2 && (c0c4m = this.a.callback) != null) {
                c0c4m.closeDialog();
            }
        }
    };
    public int mFirstVisiableItemPosition = -1;
    public int mLastVisiableItemPosition = -1;
    public int mCurrentPlayItemPosition = -1;
    public int mOnPauseVideoPosition = -1;
    public int mCustomStartPlayPosition = -1;
    public int mCustomPausePlayPosition = -1;
    public int mReportVideoItemShowIndex = -1;

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/comment/input/VideoCommentSearchFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoCommentSearchFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public String getTAG() {
        return "VideoCommentSearchFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public int getPageHeight() {
        return C1621630sBy.LIZJ(590.0f);
    }

    public final void handleLoadMore() {
        doSearchAction(this.mSearchWord);
    }

    @Override // X.InterfaceC286940B6j
    public long videoPlayerPointer() {
        return getPlayerWrapperPointer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        int i = this.mCurrentPlayItemPosition;
        if (i >= 0) {
            pauseVideoPlayByPosition(i);
            this.mOnPauseVideoPosition = this.mCurrentPlayItemPosition;
        }
    }

    private final void bindVideoPlayCallback() {
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView = C1584970rEq.LIZ().LIZ;
        if (awemeCustomPureVideoPlayerView != null) {
            awemeCustomPureVideoPlayerView.setCallback(new IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback() { // from class: X.0rEi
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
                    if ("click".equals(source)) {
                        VideoCommentSearchFragment videoCommentSearchFragment = this.LIZ;
                        if (str == null) {
                            str = "0L";
                        }
                        videoCommentSearchFragment.logVideoPlayAction(str, "play");
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPausePlay(String str, long j, String source) throws NumberFormatException {
                    String str2;
                    Intrinsics.checkNotNullParameter(source, "source");
                    if ("click".equals(source)) {
                        if (str == null) {
                            str2 = "0L";
                        } else {
                            str2 = str;
                        }
                        long j2 = Long.parseLong(str2);
                        if (j2 > 0) {
                            this.LIZ.clickPauseVideoPlay(j2);
                        }
                        VideoCommentSearchFragment videoCommentSearchFragment = this.LIZ;
                        if (str == null) {
                            str = "0L";
                        }
                        videoCommentSearchFragment.logVideoPlayAction(str, "pause");
                    }
                }
            });
        }
    }

    private final void logSearchClick() {
        Map<String, String> mapLogCommonData = logCommonData();
        mapLogCommonData.put("search_content", this.mSearchWord);
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_search_click", mapLogCommonData, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        int i = this.mOnPauseVideoPosition;
        if (i >= 0) {
            resumeVideoPlayByPosition(i);
            this.mCurrentPlayItemPosition = this.mOnPauseVideoPosition;
            this.mOnPauseVideoPosition = -1;
        }
    }

    public final void showSearchEmptyResult() {
        ViewGroup viewGroup = this.mSearchReloadPanel;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        ViewGroup viewGroup2 = this.mSearchLoadingPanel;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
        }
        ViewGroup viewGroup3 = this.mSearchEmptyPanel;
        if (viewGroup3 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0rEb] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveCommonConstants liveCommonConstants = LiveCommonConstants.INSTANCE;
        sb.append(liveCommonConstants.getObjectTosPath());
        sb.append("/obj/live-android/ttlive_video_search_empty.png");
        EMPTY_IMAGE_URL = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(liveCommonConstants.getObjectTosPath());
        sb2.append("/obj/live-android/ttlive_video_search_error.png");
        ERROR_IMAGE_URL = StringBuilderCache.release(sb2);
    }

    public final void checkRecyclerViewItemVisible() {
        if (this.mCustomStartPlayPosition >= 0) {
            return;
        }
        int i = this.mLastVisiableItemPosition + 1;
        int i2 = this.mFirstVisiableItemPosition;
        int i3 = -1;
        while (true) {
            if (i2 < i) {
                if (i3 >= 0) {
                    break;
                }
                if (this.mCustomPausePlayPosition != i2 && checkSingleRecyclerViewItemVisibleByPosition(i2)) {
                    i3 = i2;
                }
                i2++;
            } else if (i3 < 0) {
                int i4 = this.mCurrentPlayItemPosition;
                if (i4 >= 0) {
                    pauseVideoPlayByPosition(i4);
                    IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView = C1584970rEq.LIZ().LIZ;
                    if (awemeCustomPureVideoPlayerView != null) {
                        awemeCustomPureVideoPlayerView.pauseVideoPlayer();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        this.mCurrentPlayItemPosition = i3;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (!this.mIsAnchor) {
            C0C7H.LJIIJ().LJIIIZ(this.linkPlayerStateObserver);
        }
        C1584980rEr c1584980rErLIZ = C1584970rEq.LIZ();
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView = c1584980rErLIZ.LIZ;
        if (awemeCustomPureVideoPlayerView != null) {
            awemeCustomPureVideoPlayerView.stopVideoPlayer();
        }
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView2 = c1584980rErLIZ.LIZ;
        if (awemeCustomPureVideoPlayerView2 != null) {
            awemeCustomPureVideoPlayerView2.releaseVideoPlayer();
        }
        c1584980rErLIZ.LIZ = null;
        this.compositeDisposable.clear();
        this.mQueryAwemeQueue.clear();
        this.mCurrentSendVideoId.clear();
    }

    public final void performSearchAction() {
        String string;
        Editable text;
        EditText editText = this.mSearchEditView;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            showInitResult(100L);
            this.mSearchWord = "";
        } else {
            C1303204wd.LIZ(getContext(), this.mSearchEditView);
            doSearchAction(string);
        }
    }

    public final void tryLogVideoItemShow() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i = this.mLastVisiableItemPosition + 1;
        int i2 = this.mFirstVisiableItemPosition;
        int i3 = -1;
        while (true) {
            if (i2 < i) {
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk)) {
                    if (i3 >= 0) {
                        break;
                    } else if (isCompletelyVisible(((C1584910rEk) viewHolderFindViewHolderForAdapterPosition).f3462m)) {
                        i3 = i2;
                    }
                }
                i2++;
            } else if (i3 < 0) {
                return;
            }
        }
        logVideoItemShow(i3);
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment.getPlayerWrapperPointer():long");
    }

    private final Map<String, String> logCommonData() {
        InterfaceC1591810rPs roomDataContext;
        String ownerUserIdString;
        String str;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Long lValueOf = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        } else {
            roomDataContext = null;
        }
        linkedHashMap.put("live_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveTypeForLog());
        if (roomDataContext != null && (room2 = roomDataContext.getRoom()) != null && (value2 = room2.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
        if (roomDataContext != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (roomDataContext != null && Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        linkedHashMap.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        return linkedHashMap;
    }

    @Override // X.InterfaceC286940B6j
    public boolean checkRealDetachFromWindow(long j) {
        if (findAwemeItemPositionInVisibleRange(j) >= 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC286940B6j
    public boolean checkViewHolderVideoPlaying(long j) {
        if (findAwemeItemPositionInVisibleRange(j) == this.mCurrentPlayItemPosition) {
            return true;
        }
        return false;
    }

    public final void clickPauseVideoPlay(long j) {
        int iFindAwemeItemPositionInVisibleRange = findAwemeItemPositionInVisibleRange(j);
        int i = this.mFirstVisiableItemPosition;
        if (iFindAwemeItemPositionInVisibleRange <= this.mLastVisiableItemPosition && i <= iFindAwemeItemPositionInVisibleRange) {
            this.mCustomPausePlayPosition = iFindAwemeItemPositionInVisibleRange;
        }
    }

    public final void showKeyboard(long j) {
        EditText editText = this.mSearchEditView;
        if (editText != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0rEj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isAdded() && this.a.getContext() != null) {
                        EditText editText2 = this.a.mSearchEditView;
                        if (editText2 != null) {
                            editText2.setFocusableInTouchMode(true);
                        }
                        EditText editText3 = this.a.mSearchEditView;
                        if (editText3 != null && editText3.requestFocusFromTouch()) {
                            C1303204wd.LIZIZ(this.a.getContext(), this.a.mSearchEditView);
                        }
                    }
                }
            }, j);
        }
    }

    private final boolean isCompletelyVisible(View view) {
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect) && rect.bottom - rect.top >= view.getHeight()) {
            return true;
        }
        return false;
    }

    private final void pauseVideoPlayByPosition(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk) && (awemeCustomPureVideoPlayerView = ((C1584910rEk) viewHolderFindViewHolderForAdapterPosition).r) != null) {
            awemeCustomPureVideoPlayerView.pauseVideoPlayer();
        }
    }

    private final void resumeVideoPlayByPosition(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk) {
            int i2 = C1584910rEk.s;
            ((C1584910rEk) viewHolderFindViewHolderForAdapterPosition).h2(false);
        }
    }

    public final void logSearchSuccess(int i) {
        Map<String, String> mapLogCommonData = logCommonData();
        mapLogCommonData.put("video_num", String.valueOf(i));
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_search_result_page_show", mapLogCommonData, new Object[0]);
    }

    public final void showInitResult(long j) {
        ViewGroup viewGroup = this.mSearchLoadingPanel;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.mSearchLoadingView;
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.stopAnimate();
        }
        ViewGroup viewGroup2 = this.mSearchReloadPanel;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
        }
        ViewGroup viewGroup3 = this.mSearchEmptyPanel;
        if (viewGroup3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup3);
        }
        showKeyboard(j);
    }

    private final int findAwemeVideoItemInfoByItemId(Long l) {
        List<?> list;
        Object obj;
        Long lLJ;
        C1584950rEo c1584950rEo;
        C1584960rEp c1584960rEp;
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null) {
            list = c849740XEz.a;
        } else {
            list = null;
        }
        if (TypeIntrinsics.isMutableList(list)) {
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (list != null) {
                        obj = list.get(i);
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof C1584950rEo) && (c1584950rEo = (C1584950rEo) obj) != null && (c1584960rEp = c1584950rEo.LIZ) != null) {
                        lLJ = c1584960rEp.LJ();
                    } else {
                        lLJ = null;
                    }
                    if (Intrinsics.areEqual(lLJ, l)) {
                        return i;
                    }
                }
            }
        }
        return -1;
    }

    public final boolean checkSingleRecyclerViewItemVisibleByPosition(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk)) {
            C1584910rEk c1584910rEk = (C1584910rEk) viewHolderFindViewHolderForAdapterPosition;
            if (isCompletelyVisible(c1584910rEk.f3462m)) {
                c1584910rEk.h2(true);
                return true;
            }
            pauseVideoPlayByPosition(i);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC286940B6j
    public boolean clickStartVideoPlay(long j) {
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iFindAwemeItemPositionInVisibleRange = findAwemeItemPositionInVisibleRange(j);
        int i = this.mFirstVisiableItemPosition;
        if (iFindAwemeItemPositionInVisibleRange > this.mLastVisiableItemPosition || i > iFindAwemeItemPositionInVisibleRange || (recyclerView = this.recyclerView) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindAwemeItemPositionInVisibleRange)) == null || !(viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk)) {
            return false;
        }
        int i2 = C1584910rEk.s;
        ((C1584910rEk) viewHolderFindViewHolderForAdapterPosition).h2(false);
        this.mCustomStartPlayPosition = iFindAwemeItemPositionInVisibleRange;
        logVideoPlayAction(String.valueOf(j), "play");
        return true;
    }

    public final void tryRemoveLoadingMoreFooterWidget(boolean z) {
        List<?> list;
        C849740XEz c849740XEz;
        C849740XEz c849740XEz2 = this.adapter;
        if (c849740XEz2 != null) {
            list = c849740XEz2.a;
        } else {
            list = null;
        }
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
        List listAsMutableList = TypeIntrinsics.asMutableList(list);
        if (listAsMutableList != null && listAsMutableList.size() > 0) {
            int size = listAsMutableList.size() - 1;
            if (listAsMutableList.get(size) instanceof C1584990rEs) {
                listAsMutableList.remove(size);
                if (z && (c849740XEz = this.adapter) != null) {
                    c849740XEz.notifyItemRemoved(size);
                }
            }
        }
    }

    private final int findAwemeItemPositionInVisibleRange(long j) {
        Long lLJ;
        C849740XEz c849740XEz = this.adapter;
        List<?> listEmptyList = null;
        if (c849740XEz != null) {
            listEmptyList = c849740XEz.a;
        }
        if (!TypeIntrinsics.isMutableList(listEmptyList) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = this.mFirstVisiableItemPosition - 1;
        if (i < 0) {
            i = 0;
        }
        int size = this.mLastVisiableItemPosition + 1;
        if (size > listEmptyList.size()) {
            size = listEmptyList.size();
        }
        while (i < size) {
            if (listEmptyList.get(i) instanceof C1584950rEo) {
                Object obj = listEmptyList.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.AwemeVideoItemInfo");
                C1584960rEp c1584960rEp = ((C1584950rEo) obj).LIZ;
                if (c1584960rEp != null && (lLJ = c1584960rEp.LJ()) != null && lLJ.longValue() == j) {
                    return i;
                }
            }
            i++;
        }
        return -1;
    }

    public final void logVideoItemShow(int i) {
        List<?> list;
        C1584950rEo c1584950rEo;
        long jLongValue;
        Long lLJ;
        if (this.mReportVideoItemShowIndex == i) {
            return;
        }
        this.mReportVideoItemShowIndex = i;
        C849740XEz c849740XEz = this.adapter;
        Object obj = null;
        if (c849740XEz != null) {
            list = c849740XEz.a;
        } else {
            list = null;
        }
        if (TypeIntrinsics.isMutableList(list) && list != null) {
            obj = list.get(i);
        }
        if ((obj instanceof C1584950rEo) && (c1584950rEo = (C1584950rEo) obj) != null) {
            Map<String, String> mapLogCommonData = logCommonData();
            C1584960rEp c1584960rEp = c1584950rEo.LIZ;
            if (c1584960rEp != null && (lLJ = c1584960rEp.LJ()) != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            mapLogCommonData.put("video_id", String.valueOf(jLongValue));
            mapLogCommonData.put("video_index", String.valueOf(i + 1));
            mapLogCommonData.put("tab_send", "search");
            MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_preview", mapLogCommonData, new Object[0]);
        }
    }

    public final void doSearchAction(String str) {
        List<?> list;
        if (this.mRequesting) {
            return;
        }
        this.mRequesting = true;
        if (!this.mSearchWord.equals(str)) {
            this.mCursor = 0L;
            this.mSearchActionId = new Date().getTime();
            showLoadingOrErrorResult(true, false);
            this.mSearchWord = str;
            C849740XEz c849740XEz = this.adapter;
            if (c849740XEz != null && (list = c849740XEz.a) != null) {
                list.clear();
            }
            this.mCurrentPlayItemPosition = -1;
            this.mCustomStartPlayPosition = -1;
            this.mCustomPausePlayPosition = -1;
            IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView = C1584970rEq.LIZ().LIZ;
            if (awemeCustomPureVideoPlayerView != null) {
                awemeCustomPureVideoPlayerView.stopVideoPlayer();
            }
        }
        if (this.mCursor == 0) {
            showLoadingOrErrorResult(true, false);
        } else {
            showFooterLoadingOrNoMoreWidget(true, false, true);
        }
        VideoApi videoApi = (VideoApi) LiveClient.get().getService(VideoApi.class);
        long j = this.mCursor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_");
        sb.append(this.mSearchActionId);
        Single<C941030aUE<C632902Se>> singleVideoSearch = videoApi.videoSearch("douyin_search", "normal_search", str, j, 12, StringBuilderCache.release(sb));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleVideoSearch.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 681), 305), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 682), 305)), this.compositeDisposable);
        logSearchClick();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    @Override // X.InterfaceC286940B6j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendVideoItem(X.C1584950rEo r24) {
        /*
            r23 = this;
            java.lang.String r0 = "videoItem"
            r4 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0rEp r5 = r4.LIZ
            if (r5 != 0) goto Lc
            return
        Lc:
            java.lang.Long r2 = r5.LJ()
            r0 = 0
            if (r2 == 0) goto L27
            long r9 = r2.longValue()
        L18:
            r8 = r23
            java.util.HashSet<java.lang.Long> r3 = r8.mCurrentSendVideoId
            java.lang.Long r2 = java.lang.Long.valueOf(r9)
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L2a
            return
        L27:
            r9 = 0
            goto L18
        L2a:
            java.lang.Long r2 = java.lang.Long.valueOf(r9)
            int r14 = r8.findAwemeVideoItemInfoByItemId(r2)
            java.util.HashSet<java.lang.Long> r3 = r8.mCurrentSendVideoId
            java.lang.Long r2 = java.lang.Long.valueOf(r9)
            r3.add(r2)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r2 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r2)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            if (r3 == 0) goto Lbf
            r2 = 0
            X.0rPs r2 = r3.getRoomDataContext(r2, r0)
            if (r2 == 0) goto Lbf
            X.04Zt r2 = r2.getRoom()
            if (r2 == 0) goto Lbf
            java.lang.Object r2 = r2.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
            if (r2 == 0) goto Lbf
            long r11 = r2.getId()
        L5e:
            java.lang.Long r2 = r5.LJFF()
            if (r2 == 0) goto L68
            long r0 = r2.longValue()
        L68:
            r22 = 5
            boolean r13 = r4.LIZIZ
            com.bytedance.android.live.network.LiveClient r3 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.comment.video.VideoApi> r2 = com.bytedance.android.livesdk.interactivity.api.comment.video.VideoApi.class
            java.lang.Object r15 = r3.getService(r2)
            com.bytedance.android.livesdk.interactivity.api.comment.video.VideoApi r15 = (com.bytedance.android.livesdk.interactivity.api.comment.video.VideoApi) r15
            if (r15 == 0) goto Lbd
            r16 = r11
            r18 = r9
            r20 = r0
            io.reactivex.Observable r1 = r15.videoPinShare(r16, r18, r20, r22)
            if (r1 == 0) goto Lbd
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r5 = r1.compose(r0)
            if (r5 == 0) goto Lbd
            com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment$sendVideoItem$1 r7 = new com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment$sendVideoItem$1
            r0 = r9
            r7.<init>()
            Y.AConsumerS119S0100000_32 r6 = new Y.AConsumerS119S0100000_32
            r2 = 305(0x131, float:4.27E-43)
            r6.<init>(r7, r2)
            kotlin.jvm.internal.ALambdaS58S0100100_32 r4 = new kotlin.jvm.internal.ALambdaS58S0100100_32
            r2 = 29
            r4.<init>(r8, r9, r2)
            Y.AConsumerS119S0100000_32 r3 = new Y.AConsumerS119S0100000_32
            r2 = 305(0x131, float:4.27E-43)
            r3.<init>(r4, r2)
            io.reactivex.disposables.Disposable r3 = r5.subscribe(r6, r3)
            if (r3 == 0) goto Lb9
            io.reactivex.disposables.CompositeDisposable r2 = r8.compositeDisposable
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r3, r2)
        Lb9:
            r8.logSendVideo(r0, r13, r14)
            return
        Lbd:
            r0 = r9
            goto Lb9
        Lbf:
            r11 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment.sendVideoItem(X.0rEo):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final void startBatchQueryAwemeInfoList(final C632902Se c632902Se) {
        ?? EmptyList;
        List<C1584960rEp> listLIZJ;
        if (c632902Se != null && (listLIZJ = c632902Se.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator it = listLIZJ.iterator();
            while (it.hasNext()) {
                EmptyList.add(((C1584960rEp) it.next()).LJ());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.isEmpty()) {
            this.mHasMore = true;
            C288080BAt c288080BAt = this.loadMoreScrollListener;
            if (c288080BAt != null) {
                c288080BAt.f = 0;
            }
            if (this.mCursor == 0) {
                showSearchEmptyResult();
            } else {
                tryRemoveLoadingMoreFooterWidget(true);
                if (!this.mHasMore) {
                    showFooterLoadingOrNoMoreWidget(false, false, true);
                    C288080BAt c288080BAt2 = this.loadMoreScrollListener;
                    if (c288080BAt2 != null) {
                        c288080BAt2.f = 2;
                    }
                }
            }
            this.mRequesting = false;
            logSearchSuccess(0);
            return;
        }
        Disposable disposableQueryBatchAweme = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).queryBatchAweme(EmptyList, new IMiddlewareHostBusiness.AwemeQueryCallBack() { // from class: X.0rEh
            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onSuccess(Object obj, long j) {
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onBatchSuccess(HashMap<Long, Object> map) {
                boolean zAreEqual;
                List<?> list;
                ArrayList arrayList;
                int size;
                RecyclerView recyclerView;
                Long lLIZ;
                Object obj;
                List<C1584960rEp> listLIZJ2;
                Long lLJIIIIZZ;
                Long lLIZLLL;
                VideoCommentSearchFragment videoCommentSearchFragment = this.LIZ;
                C632902Se c632902Se2 = c632902Se;
                if (c632902Se2 != null) {
                    zAreEqual = Intrinsics.areEqual(c632902Se2.LIZIZ(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                videoCommentSearchFragment.mHasMore = zAreEqual;
                C849740XEz c849740XEz = this.LIZ.adapter;
                ArrayList arrayList2 = null;
                if (c849740XEz != null) {
                    list = c849740XEz.a;
                } else {
                    list = null;
                }
                if (!TypeIntrinsics.isMutableList(list)) {
                    list = null;
                }
                C288080BAt c288080BAt3 = this.LIZ.loadMoreScrollListener;
                if (c288080BAt3 != null) {
                    c288080BAt3.f = 0;
                }
                C632902Se c632902Se3 = c632902Se;
                long jLongValue = 0;
                if (c632902Se3 != null && (listLIZJ2 = c632902Se3.LIZJ()) != null && (!listLIZJ2.isEmpty())) {
                    arrayList = new ArrayList();
                    for (Object obj2 : listLIZJ2) {
                        C1584960rEp c1584960rEp = (C1584960rEp) obj2;
                        if (c1584960rEp != null && (lLJIIIIZZ = c1584960rEp.LJIIIIZZ()) != null && lLJIIIIZZ.longValue() > 0 && (lLIZLLL = c1584960rEp.LIZLLL()) != null && lLIZLLL.longValue() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                VideoCommentSearchFragment videoCommentSearchFragment2 = this.LIZ;
                if (arrayList != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1584960rEp c1584960rEp2 = (C1584960rEp) it2.next();
                        C1584950rEo c1584950rEo = new C1584950rEo();
                        c1584950rEo.LIZ = c1584960rEp2;
                        c1584950rEo.LIZIZ = videoCommentSearchFragment2.mShouldShowPinButton;
                        if (map != null) {
                            obj = map.get(c1584960rEp2.LJ());
                        } else {
                            obj = null;
                        }
                        c1584950rEo.LIZJ = obj;
                        arrayList3.add(c1584950rEo);
                    }
                    arrayList2 = new ArrayList();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (((C1584950rEo) next).LIZJ != null) {
                            arrayList2.add(next);
                        }
                    }
                }
                Intrinsics.checkNotNull(arrayList2, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.livesdk.chatroom.model.AwemeVideoItemInfo>");
                videoCommentSearchFragment2.logSearchSuccess(arrayList2.size());
                if (videoCommentSearchFragment2.mHasMore) {
                    videoCommentSearchFragment2.tryRemoveLoadingMoreFooterWidget(false);
                    if (list != null) {
                        list.addAll(arrayList2);
                    }
                    C849740XEz c849740XEz2 = videoCommentSearchFragment2.adapter;
                    if (c849740XEz2 != null) {
                        c849740XEz2.notifyDataSetChanged();
                    }
                } else {
                    C288080BAt c288080BAt4 = videoCommentSearchFragment2.loadMoreScrollListener;
                    if (c288080BAt4 != null) {
                        c288080BAt4.f = 2;
                    }
                    videoCommentSearchFragment2.tryRemoveLoadingMoreFooterWidget(false);
                    if (list != null) {
                        list.addAll(arrayList2);
                    }
                    videoCommentSearchFragment2.showFooterLoadingOrNoMoreWidget(false, false, false);
                    C849740XEz c849740XEz3 = videoCommentSearchFragment2.adapter;
                    if (c849740XEz3 != null) {
                        c849740XEz3.notifyDataSetChanged();
                    }
                }
                this.LIZ.showLoadingOrErrorResult(false, false);
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                VideoCommentSearchFragment videoCommentSearchFragment3 = this.LIZ;
                if (videoCommentSearchFragment3.mCursor == 0 && size <= 0) {
                    videoCommentSearchFragment3.showSearchEmptyResult();
                }
                VideoCommentSearchFragment videoCommentSearchFragment4 = this.LIZ;
                if (videoCommentSearchFragment4.mCursor == 0 && size > 0) {
                    RecyclerView recyclerView2 = videoCommentSearchFragment4.recyclerView;
                    if (recyclerView2 != null) {
                        recyclerView2.scrollToPosition(0);
                    }
                    this.LIZ.logVideoItemShow(0);
                }
                final VideoCommentSearchFragment videoCommentSearchFragment5 = this.LIZ;
                if (videoCommentSearchFragment5.mCursor == 0 && size > 0) {
                    RecyclerView recyclerView3 = videoCommentSearchFragment5.recyclerView;
                    if (recyclerView3 != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView3, new Runnable() { // from class: X.0rEn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                videoCommentSearchFragment5.checkSingleRecyclerViewItemVisibleByPosition(0);
                            }
                        }, 300L);
                    }
                } else if (videoCommentSearchFragment5.mCurrentPlayItemPosition >= 0 && size > 0 && (recyclerView = videoCommentSearchFragment5.recyclerView) != null) {
                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0rEm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoCommentSearchFragment videoCommentSearchFragment6 = videoCommentSearchFragment5;
                            videoCommentSearchFragment6.checkSingleRecyclerViewItemVisibleByPosition(videoCommentSearchFragment6.mCurrentPlayItemPosition);
                        }
                    }, 300L);
                }
                VideoCommentSearchFragment videoCommentSearchFragment6 = this.LIZ;
                C632902Se c632902Se4 = c632902Se;
                if (c632902Se4 != null && (lLIZ = c632902Se4.LIZ()) != null) {
                    jLongValue = lLIZ.longValue();
                }
                videoCommentSearchFragment6.mCursor = jLongValue;
                this.LIZ.mRequesting = false;
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onFailure(String str, String str2, String str3) {
                boolean z;
                List<?> list;
                ToastUtil.centerToast(R.string.__res_0x7f1190cc);
                VideoCommentSearchFragment videoCommentSearchFragment = this.LIZ;
                if (videoCommentSearchFragment.mCursor != 0) {
                    z = true;
                } else {
                    z = false;
                }
                videoCommentSearchFragment.tryRemoveLoadingMoreFooterWidget(z);
                VideoCommentSearchFragment videoCommentSearchFragment2 = this.LIZ;
                if (videoCommentSearchFragment2.mCursor == 0) {
                    videoCommentSearchFragment2.showLoadingOrErrorResult(false, true);
                    C849740XEz c849740XEz = this.LIZ.adapter;
                    if (c849740XEz != null && (list = c849740XEz.a) != null) {
                        list.clear();
                    }
                    C849740XEz c849740XEz2 = this.LIZ.adapter;
                    if (c849740XEz2 != null) {
                        c849740XEz2.notifyDataSetChanged();
                    }
                }
                VideoCommentSearchFragment videoCommentSearchFragment3 = this.LIZ;
                C288080BAt c288080BAt3 = videoCommentSearchFragment3.loadMoreScrollListener;
                if (c288080BAt3 != null) {
                    c288080BAt3.f = 0;
                }
                videoCommentSearchFragment3.mRequesting = false;
            }
        });
        if (disposableQueryBatchAweme != null) {
            this.compositeDisposable.add(disposableQueryBatchAweme);
        }
    }

    @Override // X.InterfaceC286940B6j
    public void togglePinVideo(C1584950rEo videoItem) {
        long jLongValue;
        List<?> list;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Long lLJ;
        Intrinsics.checkNotNullParameter(videoItem, "videoItem");
        if (!this.mShouldShowPinButton) {
            return;
        }
        C1584960rEp c1584960rEp = videoItem.LIZ;
        if (c1584960rEp != null && (lLJ = c1584960rEp.LJ()) != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 0;
        }
        if (this.mCurrentSendVideoId.contains(Long.valueOf(jLongValue))) {
            return;
        }
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null) {
            list = c849740XEz.a;
        } else {
            list = null;
        }
        if (!TypeIntrinsics.isMutableList(list)) {
            list = null;
        }
        int iFindAwemeVideoItemInfoByItemId = findAwemeVideoItemInfoByItemId(Long.valueOf(jLongValue));
        if (iFindAwemeVideoItemInfoByItemId >= 0 && list != null && list.get(iFindAwemeVideoItemInfoByItemId) != null && (recyclerView = this.recyclerView) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindAwemeVideoItemInfoByItemId)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1584910rEk)) {
            boolean z = !((C1584950rEo) list.get(iFindAwemeVideoItemInfoByItemId)).LIZIZ;
            C1584910rEk c1584910rEk = (C1584910rEk) viewHolderFindViewHolderForAdapterPosition;
            if (z) {
                c1584910rEk.k.setBackgroundResource(R.drawable.__res_0x7f087267);
            } else {
                c1584910rEk.k.setBackgroundResource(R.drawable.__res_0x7f087268);
            }
            C1584950rEo c1584950rEo = c1584910rEk.o;
            if (c1584950rEo != null) {
                c1584950rEo.LIZIZ = z;
            }
            ((C1584950rEo) list.get(iFindAwemeVideoItemInfoByItemId)).LIZIZ = z;
        }
    }

    public final void checkRecyclerViewItemVisibleWhileVisibleRangeChange(int i, int i2) {
        if (this.mFirstVisiableItemPosition == i && this.mLastVisiableItemPosition == i2) {
            return;
        }
        this.mFirstVisiableItemPosition = i;
        this.mLastVisiableItemPosition = i2;
        int i3 = this.mCustomStartPlayPosition;
        if (i3 < i || i3 > i2) {
            this.mCustomStartPlayPosition = -1;
            this.mCustomPausePlayPosition = -1;
        }
        int i4 = this.mCustomPausePlayPosition;
        if (i4 < i || i4 > i2) {
            this.mCustomStartPlayPosition = -1;
            this.mCustomPausePlayPosition = -1;
        }
        if (this.mScrolling) {
            return;
        }
        checkRecyclerViewItemVisible();
    }

    public final void logVideoPlayAction(String str, String str2) {
        Map<String, String> mapLogCommonData = logCommonData();
        mapLogCommonData.put("video_id", str);
        mapLogCommonData.put("action_type", str2);
        mapLogCommonData.put("tab_send", "search");
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_preview_click", mapLogCommonData, new Object[0]);
    }

    public final void showLoadingOrErrorResult(boolean z, boolean z2) {
        if (z) {
            ViewGroup viewGroup = this.mSearchLoadingPanel;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.mSearchLoadingView;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.startAnimate();
            }
        } else {
            ViewGroup viewGroup2 = this.mSearchLoadingPanel;
            if (viewGroup2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.mSearchLoadingView;
            if (liveDoubleColorBallAnimationView2 != null) {
                liveDoubleColorBallAnimationView2.stopAnimate();
            }
        }
        if (z2) {
            ViewGroup viewGroup3 = this.mSearchReloadPanel;
            if (viewGroup3 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup3);
            }
        } else {
            ViewGroup viewGroup4 = this.mSearchReloadPanel;
            if (viewGroup4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup4);
            }
        }
        if (!z && !z2) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                UtilityKotlinExtentionsKt.LJIL(recyclerView);
            }
        } else {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
            }
        }
        ViewGroup viewGroup5 = this.mSearchEmptyPanel;
        if (viewGroup5 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0173  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private final void logSendVideo(long j, boolean z, int i) {
        String str;
        Map<String, String> mapLogCommonData = logCommonData();
        mapLogCommonData.put("tab_send", "search");
        mapLogCommonData.put("video_id", String.valueOf(j));
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        mapLogCommonData.put("pin_status", str);
        mapLogCommonData.put("video_index", String.valueOf(i + 1));
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_send", mapLogCommonData, new Object[0]);
    }

    public final void logSendVideoSiccess(long j, boolean z, int i) {
        String str;
        Map<String, String> mapLogCommonData = logCommonData();
        mapLogCommonData.put("tab_send", "search");
        mapLogCommonData.put("video_id", String.valueOf(j));
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        mapLogCommonData.put("pin_status", str);
        mapLogCommonData.put("video_index", String.valueOf(i + 1));
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_send_success", mapLogCommonData, new Object[0]);
    }

    public final void showFooterLoadingOrNoMoreWidget(boolean z, boolean z2, boolean z3) {
        C849740XEz c849740XEz;
        C849740XEz c849740XEz2;
        C849740XEz c849740XEz3 = this.adapter;
        List<?> list = null;
        if (c849740XEz3 != null) {
            list = c849740XEz3.a;
        }
        if (TypeIntrinsics.isMutableList(list) && list != null) {
            int size = list.size();
            if (z) {
                list.add(new C1584990rEs(1));
                if (z3 && (c849740XEz2 = this.adapter) != null) {
                    c849740XEz2.notifyItemInserted(size);
                    return;
                }
                return;
            }
            if (z2) {
                return;
            }
            list.add(new C1584990rEs(2));
            if (!z3 || (c849740XEz = this.adapter) == null) {
                return;
            }
            c849740XEz.notifyItemInserted(size);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        InterfaceC1591810rPs roomDataContext;
        Boolean boolIsAnchor;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zBooleanValue = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c64, viewGroup, false);
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (boolIsAnchor = roomDataContext.isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        }
        this.mIsAnchor = zBooleanValue;
        this.mSearchBackBtn = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w38);
        this.mSearchEditView = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s0l);
        this.mSearchActionBtn = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0v);
        this.mSearchClearBtn = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w_v_res_0x7f0a97ef);
        this.mSearchClearIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w_w_res_0x7f0a97f0);
        this.mSearchLoadingPanel = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4i1_res_0x7f0ac614);
        this.mSearchLoadingView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4i0_res_0x7f0ac613);
        this.mSearchReloadPanel = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4i3_res_0x7f0ac616);
        this.mSearchReloadIcon = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4i4_res_0x7f0ac617);
        this.mSearchReloadBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4i2_res_0x7f0ac615);
        this.mSearchEmptyPanel = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4iw_res_0x7f0ac60f);
        this.mSearchEmptyIcon = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ix_res_0x7f0ac610);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4gd_res_0x7f0ac5ac);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
