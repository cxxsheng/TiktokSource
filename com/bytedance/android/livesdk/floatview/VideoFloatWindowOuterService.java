package com.bytedance.android.livesdk.floatview;

import X.C04KN;
import X.C04OJ;
import X.C04OK;
import X.C1152804Wd;
import X.C1157104Xu;
import X.C1752906my;
import X.C2388441IVb;
import X.C442650HHg;
import X.C914240Zn1;
import X.C914270Zn4;
import X.C940140aSn;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.LIVE_COMMERCE_MINI_WINDOW_SHOW_FIX;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class VideoFloatWindowOuterService implements ILiveVideoFloatWindowService {
    public static final C914270Zn4 Companion = new Object() { // from class: X.0Zn4
    };

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public boolean isPipOpen() {
        return C940140aSn.LJ();
    }

    private final NewVideoInnerFloatManager getFloatManager() {
        if (TTLiveService.getLiveService() == null) {
            return null;
        }
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        return C04OJ.LIZ();
    }

    private final VideoFloatWindowManager getOuterFloatManager() {
        if (TTLiveService.getLiveService() == null) {
            return null;
        }
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        return C04OK.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public boolean isFloatOpen() {
        boolean z = C940140aSn.LIZ;
        return C940140aSn.LIZJ(C442650HHg.LIZ());
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public boolean isFloatWindowShowing() {
        if (getFloatManager() != null && NewVideoInnerFloatManager.LJIIIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void stopShowFloat() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.LJIIZILJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public boolean checkWindowConflict() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager == null) {
            return false;
        }
        int i = floatManager.LJ;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public boolean isFloatWindowMute() {
        VideoFloatWindowView videoFloatWindowView;
        LivePlayerView mLivePlayerView$livesdk_release;
        ILivePlayerClient client;
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager == null || (videoFloatWindowView = floatManager.LIZ) == null || (mLivePlayerView$livesdk_release = videoFloatWindowView.getMLivePlayerView$livesdk_release()) == null || (client = mLivePlayerView$livesdk_release.getClient()) == null || !client.isMute()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public Integer getFloatWindowBottomMargin() {
        int i;
        RelativeLayout.LayoutParams layoutParams;
        FrameLayout videoContainer;
        NewVideoInnerFloatManager floatManager = getFloatManager();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (floatManager == null) {
            return null;
        }
        VideoFloatWindowView videoFloatWindowView = floatManager.LIZ;
        if (videoFloatWindowView != null && (videoContainer = videoFloatWindowView.getVideoContainer()) != null) {
            layoutParams2 = videoContainer.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            i = layoutParams.bottomMargin;
        } else {
            i = 86;
        }
        return Integer.valueOf(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() >>> ");
        sb.append(getFloatManager());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECFloatWindow_");
        sb2.append("VideoFloatWindowOuterService");
        ALogger.d(StringBuilderCache.release(sb2), msg);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void stopShowFloatInNextLifecycle() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopShowFloatInNextLifecycle, floatWindowCurrentState: ");
            sb.append(floatManager.LJ);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            if (floatManager.LJ == 2) {
                floatManager.LJ = 3;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void stopShowNow() {
        FrameLayout frameLayoutLIZIZ;
        InnerContextEntity containContext;
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            ALogger.i("NewVideoInnerFloatManager", "stopFloatNow");
            floatManager.LJIILLIIL();
            VideoFloatWindowView videoFloatWindowView = floatManager.LIZ;
            if (videoFloatWindowView != null) {
                InnerContextEntity containContext2 = videoFloatWindowView.getContainContext();
                if (containContext2 != null) {
                    frameLayoutLIZIZ = containContext2.LIZIZ();
                } else {
                    frameLayoutLIZIZ = null;
                }
                floatManager.LIZLLL(frameLayoutLIZIZ);
                if (!floatManager.LJIIJJI() && (containContext = videoFloatWindowView.getContainContext()) != null) {
                    ((ArrayList) floatManager.LJII).remove(Integer.valueOf(containContext.hashCode()));
                    ((ArrayList) floatManager.LJFF).remove(containContext);
                }
            }
            if (floatManager.LJ == 2) {
                floatManager.LJ = 3;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public void addFloatManagerListenerForOuter(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        VideoFloatWindowManager outerFloatManager = getOuterFloatManager();
        if (outerFloatManager != null) {
            outerFloatManager.addVideoFloatManagerListener(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public void removeFloatManagerListenerForOuter(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        VideoFloatWindowManager outerFloatManager = getOuterFloatManager();
        if (outerFloatManager != null) {
            outerFloatManager.removeVideoFloatManagerListener(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && videoFloatManagerListener != null && !((ArrayList) floatManager.LIZJ).contains(videoFloatManagerListener)) {
            ((ArrayList) floatManager.LIZJ).add(videoFloatManagerListener);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add listener ");
            sb.append(videoFloatManagerListener);
            sb.append(", size: ");
            sb.append(((ArrayList) floatManager.LIZJ).size());
            ALogger.d("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void preloadVideoFloatWindowView(Activity activity) {
        FrameLayout frameLayoutLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && LiveInfraSettingKeys.PRELOAD_COMMERCE_FLOAT_WINDOW_VIEW.getValue().booleanValue() && (frameLayoutLIZIZ = C914240Zn1.LIZ(activity, null).LIZIZ()) != null) {
            Context context = frameLayoutLIZIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            floatManager.LIZIZ = new VideoFloatWindowView(context, 1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && videoFloatManagerListener != null && ((ArrayList) floatManager.LIZJ).contains(videoFloatManagerListener)) {
            ((ArrayList) floatManager.LIZJ).remove(videoFloatManagerListener);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove listener ");
            sb.append(videoFloatManagerListener);
            sb.append(", size: ");
            sb.append(((ArrayList) floatManager.LIZJ).size());
            ALogger.d("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void setFloatWindowBottomMargin(int i) {
        VideoFloatWindowView videoFloatWindowView;
        FrameLayout videoContainer;
        RelativeLayout.LayoutParams layoutParams;
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && i >= 0 && (videoFloatWindowView = floatManager.LIZ) != null && (videoContainer = videoFloatWindowView.getVideoContainer()) != null) {
            ViewGroup.LayoutParams layoutParams2 = videoContainer.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = null;
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = (int) C1752906my.LIZ(C442650HHg.LIZ(), i);
                layoutParams.topMargin = 0;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoContainer, layoutParams3);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public void toggleLiveAudio(boolean z) {
        VideoFloatWindowView videoFloatWindowView;
        ILivePlayerClient client;
        ILivePlayerClient client2;
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && (videoFloatWindowView = floatManager.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toggleLiveAudio: ");
            sb.append(z);
            ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
            videoFloatWindowView.LJ(R.id.i_u_res_0x7f0a3f9e).setSelected(z);
            videoFloatWindowView.u = Boolean.valueOf(z);
            if (z) {
                LivePlayerView livePlayerView = videoFloatWindowView.i;
                if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null) {
                    client2.mute("VideoFloatWindowView.toggleLiveAudio");
                    return;
                }
                return;
            }
            LivePlayerView livePlayerView2 = videoFloatWindowView.i;
            if (livePlayerView2 == null || (client = livePlayerView2.getClient()) == null) {
                return;
            }
            client.unmute("VideoFloatWindowView.toggleLiveAudio");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public void hideFloatWindow(Fragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && (fragment instanceof IVideoFloatManager.AutoFloatEnable) && ((IVideoFloatManager.AutoFloatEnable) fragment).isAutoFloatEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detachFragment by ");
            sb.append(fragment);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LJIIZILJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public boolean onFloatWindowInterceptTouchEvent(Fragment fragment, MotionEvent event) {
        VideoFloatWindowView videoFloatWindowView;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(event, "event");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager == null || floatManager.LJI != fragment.hashCode() || (videoFloatWindowView = floatManager.LIZ) == null || (boolValueOf = Boolean.valueOf(((DragRelativeLayout) videoFloatWindowView.LJ(R.id.i_j_res_0x7f0a3f93)).LIZ(event))) == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void preloadVideoFloatWindowView(DialogFragment fragment, FrameLayout rootView) {
        FrameLayout frameLayoutLIZIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && LiveInfraSettingKeys.PRELOAD_COMMERCE_FLOAT_WINDOW_VIEW.getValue().booleanValue() && (frameLayoutLIZIZ = C914240Zn1.LIZIZ(fragment, rootView, null).LIZIZ()) != null) {
            Context context = frameLayoutLIZIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            floatManager.LIZIZ = new VideoFloatWindowView(context, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void specialHideFloatWindow(Fragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null && (fragment instanceof IVideoFloatManager.AutoFloatEnable) && ((IVideoFloatManager.AutoFloatEnable) fragment).isAutoFloatEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("specialDetachFragment by ");
            sb.append(fragment);
            sb.append(", floatWindowCurrentState = ");
            sb.append(floatManager.LJ);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            if (!LIVE_COMMERCE_MINI_WINDOW_SHOW_FIX.INSTANCE.getValue().booleanValue() || floatManager.LJ != 1) {
                floatManager.LJIIZILJ();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void startShowFloatInNextLifecycle(Activity activity, InnerContextEntity.InnerFloatExtra extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            if (!((List) floatManager.LJIIIZ.getValue()).contains(activity.getClass().getSimpleName())) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LIZIZ(simpleName);
            }
            extra.getBusinessLine();
            C1157104Xu.LIZ.getValue().booleanValue();
            NewVideoInnerFloatManager.LJ();
            if (!C940140aSn.LIZ()) {
                ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShowFloatInNextLifecycle by ");
            sb.append(activity);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LIZJ();
            floatManager.LJ = 1;
            floatManager.LJI = activity.hashCode();
            floatManager.LJIIIIZZ = extra;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void startShowFloat(Activity activity, InnerContextEntity.InnerFloatExtra extra) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            if (!((List) floatManager.LJIIIZ.getValue()).contains(activity.getClass().getSimpleName())) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LIZIZ(simpleName);
            }
            extra.getBusinessLine();
            C1157104Xu.LIZ.getValue().booleanValue();
            NewVideoInnerFloatManager.LJ();
            if (!C940140aSn.LIZ() && !Intrinsics.areEqual(extra.getRequestPage(), "live_cloud_game")) {
                ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
                return;
            }
            if (!extra.getSkipCheckResumed()) {
                Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                Class<?> cls2 = activity.getClass();
                if (topActivity != null) {
                    cls = topActivity.getClass();
                } else {
                    cls = null;
                }
                if (!Intrinsics.areEqual(cls2, cls)) {
                    ALogger.i("NewVideoInnerFloatManager", "entity is not resumed");
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShowFloat by ");
            sb.append(activity);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LIZJ();
            floatManager.LJIIIIZZ = extra;
            InnerContextEntity innerContextEntityLIZ = C914240Zn1.LIZ(activity, extra);
            String requestPage = extra.getRequestPage();
            Intrinsics.checkNotNullParameter(requestPage, "<set-?>");
            innerContextEntityLIZ.LJ = requestPage;
            ((ArrayList) floatManager.LJFF).add(innerContextEntityLIZ);
            floatManager.LJ = 2;
            floatManager.LIZ(innerContextEntityLIZ, (LifecycleOwner) activity);
            floatManager.LJI = activity.hashCode();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void startShowFloatInNextLifecycle(DialogFragment fragment, InnerContextEntity.InnerFloatExtra extra) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            if (!((List) floatManager.LJIIIZ.getValue()).contains(fragment.getClass().getSimpleName())) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                String simpleName = fragment.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LIZIZ(simpleName);
            }
            extra.getBusinessLine();
            C1157104Xu.LIZ.getValue().booleanValue();
            NewVideoInnerFloatManager.LJ();
            if (!C940140aSn.LIZ()) {
                ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShowFloatInNextLifecycle by ");
            sb.append(fragment);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LIZJ();
            floatManager.LJ = 1;
            floatManager.LJI = fragment.hashCode();
            floatManager.LJIIIIZZ = extra;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    public void showFloatWindow(Fragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        InnerContextEntity.InnerFloatExtra innerFloatExtra2;
        HashMap<String, String> mobParams;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            if (!((List) floatManager.LJIIIZ.getValue()).contains(fragment.getClass().getSimpleName())) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                String simpleName = fragment.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LIZIZ(simpleName);
            }
            NewVideoInnerFloatManager.LJ();
            if (!C940140aSn.LIZ()) {
                ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
                return;
            }
            if (!(fragment instanceof IVideoFloatManager.AutoFloatEnable)) {
                return;
            }
            IVideoFloatManager.AutoFloatEnable autoFloatEnable = (IVideoFloatManager.AutoFloatEnable) fragment;
            if (!autoFloatEnable.isAutoFloatEnable()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachFragment by ");
            sb.append(fragment);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LIZJ();
            if (innerFloatExtra == null) {
                innerFloatExtra2 = new InnerContextEntity.InnerFloatExtra();
            } else {
                innerFloatExtra2 = innerFloatExtra;
            }
            innerFloatExtra2.setRequestPage(autoFloatEnable.getRequestPage());
            floatManager.LJIIIIZZ = innerFloatExtra2;
            InnerContextEntity innerContextEntity = new InnerContextEntity(autoFloatEnable, rootView);
            String requestPage = autoFloatEnable.getRequestPage();
            Intrinsics.checkNotNullParameter(requestPage, "<set-?>");
            innerContextEntity.LJ = requestPage;
            innerContextEntity.LJII = C1152804Wd.LIZ(innerFloatExtra);
            if (innerFloatExtra != null) {
                mobParams = innerFloatExtra.getMobParams();
            } else {
                mobParams = null;
            }
            innerContextEntity.LJIIIIZZ = mobParams;
            innerContextEntity.LJFF = floatManager.LJIIIIZZ;
            ((ArrayList) floatManager.LJFF).add(innerContextEntity);
            floatManager.LIZ(innerContextEntity, fragment);
            floatManager.LJ = 3;
            floatManager.LJI = fragment.hashCode();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService
    public void startShowFloat(DialogFragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra extra) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            if (!((List) floatManager.LJIIIZ.getValue()).contains(fragment.getClass().getSimpleName())) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                String simpleName = fragment.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LIZIZ(simpleName);
            }
            extra.getBusinessLine();
            C1157104Xu.LIZ.getValue().booleanValue();
            NewVideoInnerFloatManager.LJ();
            if (!C940140aSn.LIZ() && !Intrinsics.areEqual(extra.getRequestPage(), "live_cloud_game")) {
                ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
                return;
            }
            if (!fragment.isResumed() && new SSettingKey<Boolean>() { // from class: X.0Onu
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ALogger.i("NewVideoInnerFloatManager", "entity is not resumed");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShowFloat by ");
            sb.append(fragment);
            ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
            floatManager.LIZJ();
            floatManager.LJIIIIZZ = extra;
            InnerContextEntity innerContextEntityLIZIZ = C914240Zn1.LIZIZ(fragment, rootView, extra);
            String requestPage = extra.getRequestPage();
            Intrinsics.checkNotNullParameter(requestPage, "<set-?>");
            innerContextEntityLIZIZ.LJ = requestPage;
            ((ArrayList) floatManager.LJFF).add(innerContextEntityLIZIZ);
            floatManager.LJ = 2;
            floatManager.LIZ(innerContextEntityLIZIZ, fragment);
            floatManager.LJI = fragment.hashCode();
        }
    }
}
