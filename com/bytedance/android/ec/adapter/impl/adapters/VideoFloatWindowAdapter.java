package com.bytedance.android.ec.adapter.impl.adapters;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoFloatWindowAdapter implements IVideoFloatWindowAdapter {
    public static Integer LIZJ;
    public static final VideoFloatWindowAdapter LIZ = new VideoFloatWindowAdapter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(1));
    public static final HashMap<Integer, LifecycleObserver> LIZLLL = new HashMap<>();

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void stopShowFloat() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void stopShowFloatInNextLifecycle() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloatInNextLifecycle();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void stopShowNow() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowNow();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final boolean checkWindowConflict() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService == null || !iLiveVideoFloatWindowService.checkWindowConflict()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final Integer getFloatWindowBottomMargin() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            return iLiveVideoFloatWindowService.getFloatWindowBottomMargin();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final boolean isFloatOpen() {
        IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iMiddlewareLiveVideoFloatWindowService == null || !iMiddlewareLiveVideoFloatWindowService.isFloatOpen()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final boolean isFloatWindowShowing() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService == null || !iLiveVideoFloatWindowService.isFloatWindowShowing()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final boolean isPipOpen() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService == null || !iLiveVideoFloatWindowService.isPipOpen()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void setFloatWindowBottomMargin(int i) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.setFloatWindowBottomMargin(i);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void toggleLiveAudio(boolean z) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.toggleLiveAudio(z);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final Object addVideoFloatManagerListener(final ECVideoFloatManagerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = new IVideoFloatManager.VideoFloatManagerListener() { // from class: X.0ZnM
            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LIZIZ(int i, int i2, int i3, int i4) {
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJI() {
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClick() {
                listener.onClick();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onReturnClick() {
                listener.onReturnClick();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onShow() {
                listener.onShow();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClose(boolean z) {
                listener.onClose(z);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                listener.onMuteButtonClick(z);
            }
        };
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.addVideoFloatManagerListener(videoFloatManagerListener);
        }
        return videoFloatManagerListener;
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void preloadFloatView(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.preloadVideoFloatWindowView(activity);
            LIZJ = Integer.valueOf(activity.hashCode());
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void removeVideoFloatManagerListener(Object listener) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((listener instanceof IVideoFloatManager.VideoFloatManagerListener) && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.removeVideoFloatManagerListener((IVideoFloatManager.VideoFloatManagerListener) listener);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void hideFloatWindow(Fragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.hideFloatWindow(fragment, rootView);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void specialHideFloatWindow(Fragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.specialHideFloatWindow(fragment, rootView);
        }
    }

    public static void LIZIZ(FloatExtra floatExtra, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        String enterMethod = floatExtra.getEnterMethod();
        String str = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        innerFloatExtra.setEnterMethod(enterMethod);
        String enterFromMerge = floatExtra.getEnterFromMerge();
        if (enterFromMerge != null) {
            str = enterFromMerge;
        }
        innerFloatExtra.setEnterFromMerge(str);
        innerFloatExtra.setExtParams(floatExtra.getExtraParams());
        if (floatExtra.getExtraParams() != null) {
            innerFloatExtra.setEnableExtParams(true);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    public final void preloadFloatView(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.preloadVideoFloatWindowView(fragment, rootView);
            LIZJ = Integer.valueOf(fragment.hashCode());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startShowFloatInNextLifecycle(androidx.fragment.app.DialogFragment r6, com.bytedance.android.ec.adapter.api.FloatExtra r7) {
        /*
            r5 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService> r0 = com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService r4 = (com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService) r4
            if (r4 == 0) goto L91
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r3 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra
            r3.<init>()
            java.lang.String r0 = r7.getRequestPage()
            r3.setRequestPage(r0)
            java.lang.Long r0 = r7.getEnterRoomId()
            r3.setEnterRoomId(r0)
            java.util.HashMap r0 = r7.getMobParams()
            r3.setMobParams(r0)
            android.widget.RelativeLayout$LayoutParams r0 = r7.getParams()
            r3.setParams(r0)
            boolean r0 = r7.getMute()
            r3.setMute(r0)
            boolean r0 = r7.getForceNewActivityWhenJumpRoom()
            r3.setForceNewActivityWhenJumpRoom(r0)
            com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump r2 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump
            r2.<init>()
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L96
            boolean r1 = r0.getEnable()
            r0 = 1
            if (r1 != r0) goto L96
        L55:
            r2.setEnable(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            r1 = 0
            if (r0 == 0) goto L94
            kotlin.jvm.functions.Function0 r0 = r0.getAction()
        L63:
            r2.setAction(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L92
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZLLL
        L6e:
            r2.LIZLLL = r0
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L78
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r0.LJ
        L78:
            r2.LIZIZ = r1
            r3.setUserCustomJump(r2)
            boolean r0 = r7.getForceNotSharedLiveClient()
            r3.setForceNotSharedLiveClient(r0)
            boolean r0 = r7.getReportFloatRoomReturnFull()
            r3.setReportFloatRoomReturnFull(r0)
            LIZIZ(r7, r3)
            r4.startShowFloatInNextLifecycle(r6, r3)
        L91:
            return
        L92:
            r0 = r1
            goto L6e
        L94:
            r0 = r1
            goto L63
        L96:
            r0 = 0
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.startShowFloatInNextLifecycle(androidx.fragment.app.DialogFragment, com.bytedance.android.ec.adapter.api.FloatExtra):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startShowFloat(android.app.Activity r11, com.bytedance.android.ec.adapter.api.FloatExtra r12) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.startShowFloat(android.app.Activity, com.bytedance.android.ec.adapter.api.FloatExtra):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startShowFloatInNextLifecycle(android.app.Activity r6, com.bytedance.android.ec.adapter.api.FloatExtra r7) {
        /*
            r5 = this;
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r6 != 0) goto L8
            return
        L8:
            java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService> r0 = com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService r4 = (com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService) r4
            if (r4 == 0) goto L8f
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r3 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra
            r3.<init>()
            java.lang.String r0 = r7.getRequestPage()
            r3.setRequestPage(r0)
            java.lang.Long r0 = r7.getEnterRoomId()
            r3.setEnterRoomId(r0)
            java.util.HashMap r0 = r7.getMobParams()
            r3.setMobParams(r0)
            android.widget.RelativeLayout$LayoutParams r0 = r7.getParams()
            r3.setParams(r0)
            boolean r0 = r7.getMute()
            r3.setMute(r0)
            boolean r0 = r7.getForceNewActivityWhenJumpRoom()
            r3.setForceNewActivityWhenJumpRoom(r0)
            com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump r2 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump
            r2.<init>()
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L94
            boolean r1 = r0.getEnable()
            r0 = 1
            if (r1 != r0) goto L94
        L53:
            r2.setEnable(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            r1 = 0
            if (r0 == 0) goto L92
            kotlin.jvm.functions.Function0 r0 = r0.getAction()
        L61:
            r2.setAction(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L90
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZLLL
        L6c:
            r2.LIZLLL = r0
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r7.getUserCustomJump()
            if (r0 == 0) goto L76
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r0.LJ
        L76:
            r2.LIZIZ = r1
            r3.setUserCustomJump(r2)
            boolean r0 = r7.getForceNotSharedLiveClient()
            r3.setForceNotSharedLiveClient(r0)
            boolean r0 = r7.getReportFloatRoomReturnFull()
            r3.setReportFloatRoomReturnFull(r0)
            LIZIZ(r7, r3)
            r4.startShowFloatInNextLifecycle(r6, r3)
        L8f:
            return
        L90:
            r0 = r1
            goto L6c
        L92:
            r0 = r1
            goto L61
        L94:
            r0 = 0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.startShowFloatInNextLifecycle(android.app.Activity, com.bytedance.android.ec.adapter.api.FloatExtra):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showFloatWindow(androidx.fragment.app.Fragment r7, android.widget.FrameLayout r8, com.bytedance.android.ec.adapter.api.FloatExtra r9) {
        /*
            r6 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService> r0 = com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService r3 = (com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService) r3
            if (r3 == 0) goto L9b
            r5 = 0
            if (r9 == 0) goto L98
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r2 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra
            r2.<init>()
            java.lang.String r0 = r9.getRequestPage()
            r2.setRequestPage(r0)
            java.lang.Long r0 = r9.getEnterRoomId()
            r2.setEnterRoomId(r0)
            java.util.HashMap r0 = r9.getMobParams()
            r2.setMobParams(r0)
            android.widget.RelativeLayout$LayoutParams r0 = r9.getParams()
            r2.setParams(r0)
            boolean r0 = r9.getMute()
            r2.setMute(r0)
            boolean r0 = r9.getForceNewActivityWhenJumpRoom()
            r2.setForceNewActivityWhenJumpRoom(r0)
            com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump r4 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump
            r4.<init>()
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r9.getUserCustomJump()
            if (r0 == 0) goto La0
            boolean r1 = r0.getEnable()
            r0 = 1
            if (r1 != r0) goto La0
        L58:
            r4.setEnable(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r9.getUserCustomJump()
            if (r0 == 0) goto L9e
            kotlin.jvm.functions.Function0 r0 = r0.getAction()
        L65:
            r4.setAction(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r9.getUserCustomJump()
            if (r0 == 0) goto L9c
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZLLL
        L70:
            r4.LIZLLL = r0
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r9.getUserCustomJump()
            if (r0 == 0) goto L7a
            kotlin.jvm.functions.Function0<java.lang.Boolean> r5 = r0.LJ
        L7a:
            r4.LIZIZ = r5
            r2.setUserCustomJump(r4)
            boolean r0 = r9.getForceNotSharedLiveClient()
            r2.setForceNotSharedLiveClient(r0)
            boolean r0 = r9.getReportFloatRoomReturnFull()
            r2.setReportFloatRoomReturnFull(r0)
            boolean r0 = r9.getEnableChangePosition()
            r2.setEnableChangePosition(r0)
            LIZIZ(r9, r2)
            r5 = r2
        L98:
            r3.showFloatWindow(r7, r8, r5)
        L9b:
            return
        L9c:
            r0 = r5
            goto L70
        L9e:
            r0 = r5
            goto L65
        La0:
            r0 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.showFloatWindow(androidx.fragment.app.Fragment, android.widget.FrameLayout, com.bytedance.android.ec.adapter.api.FloatExtra):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    @Override // com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startShowFloat(androidx.fragment.app.DialogFragment r10, android.widget.FrameLayout r11, com.bytedance.android.ec.adapter.api.FloatExtra r12) {
        /*
            r9 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService> r0 = com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService r2 = (com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService) r2
            if (r2 == 0) goto L100
            int r7 = r10.hashCode()
            java.lang.Integer r0 = com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.LIZJ
            r1 = 1
            if (r0 == 0) goto L10a
            int r0 = r0.intValue()
            if (r7 != r0) goto L10a
            r4 = 1
        L29:
            kotlin.Lazy r0 = com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L107
            java.util.HashMap<java.lang.Integer, androidx.lifecycle.LifecycleObserver> r6 = com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.LIZLLL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object r0 = r6.get(r0)
            if (r0 != 0) goto L107
            androidx.lifecycle.Lifecycle r5 = r10.getLifecycle()
            X.0ZnK r3 = new X.0ZnK
            r3.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r6.put(r0, r3)
            r5.addObserver(r3)
            r3 = 1
        L57:
            long r7 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r5 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra
            r5.<init>()
            java.lang.String r0 = r12.getRequestPage()
            r5.setRequestPage(r0)
            java.lang.Long r0 = r12.getEnterRoomId()
            r5.setEnterRoomId(r0)
            java.util.HashMap r0 = r12.getMobParams()
            r5.setMobParams(r0)
            android.widget.RelativeLayout$LayoutParams r0 = r12.getParams()
            r5.setParams(r0)
            boolean r0 = r12.getMute()
            r5.setMute(r0)
            boolean r0 = r12.getForceNewActivityWhenJumpRoom()
            r5.setForceNewActivityWhenJumpRoom(r0)
            java.lang.Boolean r0 = r12.getForceResumeWhenStop()
            if (r0 == 0) goto L97
            boolean r0 = r0.booleanValue()
            r5.setForceResumeWhenStop(r0)
        L97:
            com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump r6 = new com.bytedance.android.livesdkapi.model.InnerContextEntity$UserCustomJump
            r6.<init>()
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r12.getUserCustomJump()
            if (r0 == 0) goto L105
            boolean r0 = r0.getEnable()
            if (r0 != r1) goto L105
        La8:
            r6.setEnable(r1)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r12.getUserCustomJump()
            r1 = 0
            if (r0 == 0) goto L103
            kotlin.jvm.functions.Function0 r0 = r0.getAction()
        Lb6:
            r6.setAction(r0)
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r12.getUserCustomJump()
            if (r0 == 0) goto L101
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZLLL
        Lc1:
            r6.LIZLLL = r0
            com.bytedance.android.ec.adapter.api.UserCustomJump r0 = r12.getUserCustomJump()
            if (r0 == 0) goto Lcb
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r0.LJ
        Lcb:
            r6.LIZIZ = r1
            r5.setUserCustomJump(r6)
            boolean r0 = r12.getForceNotSharedLiveClient()
            r5.setForceNotSharedLiveClient(r0)
            boolean r0 = r12.getEnableChangePosition()
            r5.setEnableChangePosition(r0)
            boolean r0 = r12.getReportFloatRoomReturnFull()
            r5.setReportFloatRoomReturnFull(r0)
            LIZIZ(r12, r5)
            r2.startShowFloat(r10, r11, r5)
            java.lang.Class r0 = r10.getClass()
            java.lang.String r2 = r0.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r7
            LIZ(r0, r2, r4, r3)
        L100:
            return
        L101:
            r0 = r1
            goto Lc1
        L103:
            r0 = r1
            goto Lb6
        L105:
            r1 = 0
            goto La8
        L107:
            r3 = 0
            goto L57
        L10a:
            r4 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter.startShowFloat(androidx.fragment.app.DialogFragment, android.widget.FrameLayout, com.bytedance.android.ec.adapter.api.FloatExtra):void");
    }

    public static void LIZ(long j, String str, boolean z, boolean z2) {
        Object obj;
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return;
        }
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        MonitorScenes monitorScenes = MonitorScenes.EC_FLOAT_LIVE;
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(j)));
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("page_name", str);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("flag_invoke_preload", obj);
        if (!z2) {
            str2 = "0";
        }
        pairArr[2] = TuplesKt.to("flag_first_open", str2);
        commerceMonitorManager.createAndReportMonitor(monitorScenes, mapMapOf, MapsKt__MapsKt.mapOf(pairArr), null);
    }
}
