package com.bytedance.android.livesdk.chatroom.vs.video;

import X.AnonymousClass0733;
import X.C06ZL;
import X.C1751106mg;
import X.InterfaceC1750906me;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView;
import com.bytedance.android.livesdk.chatroom.vs.video.VideoPlayerWidget;
import com.bytedance.android.livesdkapi.paid.PaidPrivilegeItem;
import com.bytedance.android.livesdkapi.paid.SimpleVideoItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class VideoPlayerWidget extends LiveRecyclableWidget {
    public final InterfaceC1750906me a;
    public final C06ZL b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public List<SimpleVideoItem> f;
    public PaidPrivilegeItem g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6394m;
    public final int n;
    public final int o;
    public boolean p;
    public final C1751106mg q;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d41ed;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC1750906me interfaceC1750906me;
        super.onResume();
        if (this.p && (interfaceC1750906me = this.a) != null) {
            interfaceC1750906me.resume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1750906me interfaceC1750906me = this.a;
        if (interfaceC1750906me != null) {
            interfaceC1750906me.pause();
        }
        InterfaceC1750906me interfaceC1750906me2 = this.a;
        if (interfaceC1750906me2 != null) {
            interfaceC1750906me2.release();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        InterfaceC1750906me interfaceC1750906me = this.a;
        boolean z = false;
        if (interfaceC1750906me != null && interfaceC1750906me.isPlaying()) {
            z = true;
        }
        this.p = z;
        InterfaceC1750906me interfaceC1750906me2 = this.a;
        if (interfaceC1750906me2 != null) {
            interfaceC1750906me2.pause();
        }
        Jg();
    }

    public final void hideLoading() {
        View view = (View) this.d.getValue();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) this.d.getValue();
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.LIZJ();
        }
        View view2 = (View) this.c.getValue();
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        LoadingAnimView loadingAnimView = (LoadingAnimView) this.c.getValue();
        if (loadingAnimView != null) {
            loadingAnimView.f6352m = false;
            loadingAnimView.LIZJ();
        }
    }

    public final void Jg() {
        String videoModelStr;
        String videoRefStr;
        long currentPlaybackTime;
        TTVideoEngine videoEngine;
        SimpleVideoItem simpleVideoItem;
        List<SimpleVideoItem> list = this.f;
        if (list != null && list.isEmpty()) {
            return;
        }
        List<SimpleVideoItem> list2 = this.f;
        if (list2 != null && (simpleVideoItem = list2.get(this.h)) != null) {
            videoModelStr = simpleVideoItem.getVideoModelStr();
        } else {
            videoModelStr = null;
        }
        VideoModel videoModelLIZ = AnonymousClass0733.LIZ(videoModelStr);
        if (videoModelLIZ == null || (videoRefStr = videoModelLIZ.getVideoRefStr(2)) == null) {
            videoRefStr = "";
        }
        SharedPreferences.Editor editorEdit = this.b.SO().edit();
        try {
            VideoContext videoContext = VideoContext.getVideoContext(this.context);
            if (videoContext != null && (videoEngine = videoContext.getVideoEngine()) != null) {
                currentPlaybackTime = videoEngine.getCurrentPlaybackTime();
            } else {
                currentPlaybackTime = 0;
            }
            editorEdit.putLong(videoRefStr, currentPlaybackTime);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs.vi.vid237", "sahispro2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("VSVideoProgressUtil", "save local progress failed " + e);
        }
        editorEdit.apply();
    }

    public final void showLoading() {
        if (LiveFlavorUtils.isDouyin) {
            DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) this.d.getValue();
            if (douyinLoadingLayout != null) {
                douyinLoadingLayout.LIZIZ();
            }
            View view = (View) this.d.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        LoadingAnimView loadingAnimView = (LoadingAnimView) this.c.getValue();
        if (loadingAnimView != null) {
            loadingAnimView.f6352m = true;
            loadingAnimView.c.setVisibility(4);
            loadingAnimView.LIZIZ();
        }
        View view2 = (View) this.c.getValue();
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view2);
    }

    public final void Ig() {
        int size;
        List<SimpleVideoItem> list;
        SimpleVideoItem simpleVideoItem;
        String videoModelStr;
        FrameLayout frameLayout;
        String videoRefStr;
        int videoRefInt;
        List<SimpleVideoItem> list2 = this.f;
        if (list2 != null && list2.isEmpty()) {
            return;
        }
        List<SimpleVideoItem> list3 = this.f;
        if (list3 != null) {
            size = list3.size();
        } else {
            size = 0;
        }
        int i = this.h;
        if (size <= i || (list = this.f) == null || (simpleVideoItem = list.get(i)) == null || (videoModelStr = simpleVideoItem.getVideoModelStr()) == null || TextUtils.isEmpty(videoModelStr) || (frameLayout = (FrameLayout) this.e.getValue()) == null) {
            return;
        }
        VideoModel videoModelLIZ = AnonymousClass0733.LIZ(videoModelStr);
        if (videoModelLIZ == null || (videoRefStr = videoModelLIZ.getVideoRefStr(2)) == null) {
            videoRefStr = "";
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("current_playing_video_id", videoRefStr);
        }
        long j = 0;
        if (this.k) {
            if (videoModelLIZ != null) {
                videoRefInt = videoModelLIZ.getVideoRefInt(3);
            } else {
                videoRefInt = 0;
            }
            int i2 = videoRefInt * 1000;
            long j2 = this.b.SO().getLong(videoRefStr, 0L);
            if (j2 < i2 - 10000) {
                j = j2;
            }
            this.k = false;
        }
        InterfaceC1750906me interfaceC1750906me = this.a;
        if (interfaceC1750906me != null) {
            interfaceC1750906me.LIZ(videoModelStr, frameLayout, j, null);
        }
        showLoading();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        PaidPrivilegeItem paidPrivilegeItem;
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(this.q);
        }
        DataCenter dataCenter = this.dataCenter;
        List<SimpleVideoItem> videoList = null;
        if (dataCenter != null) {
            paidPrivilegeItem = (PaidPrivilegeItem) dataCenter.get("paid_privilege_item", (String) new PaidPrivilegeItem());
        } else {
            paidPrivilegeItem = null;
        }
        this.g = paidPrivilegeItem;
        if (paidPrivilegeItem != null) {
            videoList = paidPrivilegeItem.getVideoList();
        }
        this.f = videoList;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int clickVideoIndex;
        VideoContext videoContext;
        PaidPrivilegeItem paidPrivilegeItem = this.g;
        if (paidPrivilegeItem != null) {
            clickVideoIndex = paidPrivilegeItem.getClickVideoIndex();
        } else {
            clickVideoIndex = 0;
        }
        this.h = clickVideoIndex;
        ViewGroup viewGroup = (ViewGroup) this.e.getValue();
        if (viewGroup != null && (videoContext = VideoContext.getVideoContext(this.context)) != null) {
            videoContext.setFullScreenRoot(viewGroup);
        }
        Ig();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.06mg] */
    public VideoPlayerWidget(InterfaceC1750906me interfaceC1750906me, C06ZL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = interfaceC1750906me;
        this.b = callback;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 305));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 304));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 306));
        this.k = true;
        int portraitWidth = ScreenUtils.getPortraitWidth();
        this.l = portraitWidth;
        int portraitHeight = ScreenUtils.getPortraitHeight();
        this.f6394m = (portraitWidth * 9) / 16;
        this.n = portraitWidth;
        this.o = RangesKt___RangesKt.coerceAtMost((portraitWidth * 16) / 9, portraitHeight);
        this.p = true;
        this.q = new IVideoPlayListener.Stub() { // from class: X.06mg
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onUpdateVideoSize(VideoInfo videoInfo) {
                int valueInt;
                int valueInt2 = 0;
                if (videoInfo != null) {
                    valueInt = videoInfo.getValueInt(1);
                    valueInt2 = videoInfo.getValueInt(2);
                } else {
                    valueInt = 0;
                }
                this.a.Kg(valueInt, valueInt2);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.hideLoading();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.showLoading();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.Jg();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.hideLoading();
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("video_start_play_ts", Long.valueOf(System.currentTimeMillis()));
                }
                C06ZM.LIZIZ(this.a.dataCenter, "livesdk_vs_right_sub_panel_right_video_play", null);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                DataCenter dataCenter;
                Long l;
                this.a.hideLoading();
                DataCenter dataCenter2 = this.a.dataCenter;
                if ((dataCenter2 == null || (l = (Long) dataCenter2.get("video_start_play_ts", (String) (-1L))) == null || l.longValue() < 0) && (dataCenter = this.a.dataCenter) != null) {
                    dataCenter.lambda$put$1("video_start_play_ts", Long.valueOf(System.currentTimeMillis()));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                int size;
                List<SimpleVideoItem> list;
                SimpleVideoItem simpleVideoItem;
                C06ZM.LIZ(this.a.dataCenter);
                this.a.hideLoading();
                VideoPlayerWidget videoPlayerWidget = this.a;
                int i = videoPlayerWidget.h + 1;
                List<SimpleVideoItem> list2 = videoPlayerWidget.f;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if (size <= i) {
                    i = 0;
                }
                List<SimpleVideoItem> list3 = this.a.f;
                if (list3 != null && list3.size() > 0 && (list = this.a.f) != null && (simpleVideoItem = list.get(i)) != null && simpleVideoItem.getVideoModelStr() != null) {
                    VideoPlayerWidget videoPlayerWidget2 = this.a;
                    videoPlayerWidget2.h = i;
                    videoPlayerWidget2.Ig();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
                this.a.showLoading();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                this.a.hideLoading();
                this.a.Jg();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                String str = null;
                if (error != null) {
                    numValueOf = Integer.valueOf(error.code);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                if (error != null) {
                    str = error.description;
                }
                sb.append(str);
                ALogger.i("SimpleVideoPlayerWidget", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                this.a.Kg(i, i2);
            }
        };
    }

    public final void Kg(int i, int i2) {
        final int i3;
        final int i4;
        this.j = i2;
        this.i = i;
        if (i2 > 0 && i > 0) {
            if (i <= i2) {
                View view = (View) this.e.getValue();
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
                }
                this.b.Zy(i, i2);
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                i3 = this.o;
            } else {
                i3 = this.l;
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                i4 = this.n;
            } else {
                i4 = this.f6394m;
            }
            View view2 = (View) this.e.getValue();
            if (view2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(i3, i4));
            LayoutParamExtensionsKt.LJIIIZ(view2, 17);
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.06bZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((View) this.a.e.getValue(), new int[2]);
                    this.a.b.Zy(i3, i4);
                }
            });
        }
    }
}
