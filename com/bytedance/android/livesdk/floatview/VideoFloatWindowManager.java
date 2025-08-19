package com.bytedance.android.livesdk.floatview;

import X.C04OK;
import X.C04YG;
import X.C07NN;
import X.C07P6;
import X.C1621630sBy;
import X.C2388441IVb;
import X.C442650HHg;
import X.C454590HlO;
import X.C913940ZmX;
import X.C914090Zmm;
import X.C940140aSn;
import X.InterfaceC1702406ep;
import X.InterfaceC2388451IVc;
import X.InterfaceC913090ZlA;
import X.InterfaceC914100Zmn;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.IFloatWindowManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.FloatWindowRevisitParam;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoFloatWindowManager implements IFloatWindowManager {
    public static final C2388441IVb f;
    public static final Lazy<VideoFloatWindowManager> g;
    public static final float h;
    public static final float i;
    public Room b;
    public boolean c;
    public C913940ZmX e;
    public final String a = "video_float_view";
    public final List<IVideoFloatManager.VideoFloatManagerListener> d = new ArrayList();

    public enum ActionType {
        SHOW,
        CLICK,
        MUTECLICK,
        CLOSE,
        RETURNCLICK
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void reset() {
        this.b = null;
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final Room getCurRoom() {
        return this.b;
    }

    public final LiveFloatWindow LIZJ() {
        return (LiveFloatWindow) LiveFloatWindowManager.get(this.a);
    }

    public final DataCenter LIZIZ() {
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702406epZl1 = roomContextLIZLLL.zl1()) == null) {
            return null;
        }
        return interfaceC1702406epZl1.getValue();
    }

    static {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        f = new C2388441IVb(applicationLIZ, new InterfaceC2388451IVc() { // from class: X.0Zme
            @Override // X.InterfaceC2388451IVc
            public final void LIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2388451IVc
            public final void onPause(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void onStart(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void onStop(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                for (Class cls : ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity()) {
                    if (cls != null && cls.isAssignableFrom(activity.getClass())) {
                        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
                        IFloatWindowManager.DefaultImpls.hideFloatWindow$default(C04OK.LIZ(), false, 1, null);
                        return;
                    }
                }
            }

            @Override // X.InterfaceC2388451IVc
            public final void onResume(Activity activity) {
                Class<?> cls;
                ActivityManager activityManager;
                List<ActivityManager.AppTask> appTasks;
                ActivityManager.AppTask appTask;
                InterfaceC1702306eo<Boolean> interfaceC1702306eoHo1;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
                boolean zBooleanValue = false;
                IFloatWindowManager.DefaultImpls.hideFloatWindow$default(C04OK.LIZ(), false, 1, null);
                if (C940140aSn.LIZLLL()) {
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702306eoHo1 = roomContextLIZLLL.Ho1()) != null) {
                        zBooleanValue = interfaceC1702306eoHo1.getValue().booleanValue();
                    }
                    List<Class> allWatchLiveActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllWatchLiveActivity(zBooleanValue);
                    Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                    Intrinsics.checkNotNull(allWatchLiveActivity);
                    for (Object obj : allWatchLiveActivity) {
                        if (topActivity != null) {
                            cls = topActivity.getClass();
                        } else {
                            cls = null;
                        }
                        if (Intrinsics.areEqual(cls, obj) && !Intrinsics.areEqual(topActivity, activity) && !topActivity.isFinishing()) {
                            Object systemService = activity.getSystemService("activity");
                            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null && (appTasks = activityManager.getAppTasks()) != null && appTasks.size() > 0 && (appTask = appTasks.get(appTasks.size() - 1)) != null) {
                                appTask.moveToFront();
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
            
                if ((r1 instanceof com.bytedance.android.livesdk.player.State.Background) != false) goto L40;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2388451IVc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.content.Context r17) {
                /*
                    Method dump skipped, instructions count: 795
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C914010Zme.LIZLLL(android.content.Context):void");
            }
        });
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(488));
        h = 12.0f;
        i = 162.0f;
    }

    public static boolean LJ() {
        try {
            Object systemService = C442650HHg.LIZ().getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            if (!powerManager.isInteractive()) {
                if (powerManager.isScreenOn()) {
                    return true;
                }
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.flo2.vid89", "isscrint9", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean LJFF() {
        try {
            Object systemService = C442650HHg.LIZ().getSystemService("keyguard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            return ((KeyguardManager) systemService).inKeyguardRestrictedInputMode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.vid89", "isscrloc4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void showFloatWindow() {
        long roomId;
        LiveFloatWindow liveFloatWindowLIZJ;
        boolean z;
        LiveFloatWindow liveFloatWindowLIZJ2;
        if (!f.a) {
            return;
        }
        boolean z2 = C940140aSn.LIZ;
        if (C940140aSn.LIZJ(C442650HHg.LIZ())) {
            if (!this.c) {
                this.c = true;
                LiveFloatWindow liveFloatWindowLIZJ3 = LIZJ();
                if (liveFloatWindowLIZJ3 != null && liveFloatWindowLIZJ3.isShowing() && (liveFloatWindowLIZJ2 = LIZJ()) != null) {
                    liveFloatWindowLIZJ2.dismiss();
                }
                Application applicationLIZ = C442650HHg.LIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                VideoFloatWindowView videoFloatWindowView = new VideoFloatWindowView(applicationLIZ, 0);
                this.e = videoFloatWindowView.getFloatWindowLogger();
                videoFloatWindowView.setFloatViewListener(new InterfaceC913090ZlA() { // from class: X.0Zml
                    @Override // X.InterfaceC913090ZlA
                    public final /* synthetic */ void LIZIZ(int i2, int i3, int i4, int i5) {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZLLL(View releasedChild) {
                        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LJ(View changedView) {
                        Intrinsics.checkNotNullParameter(changedView, "changedView");
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final /* synthetic */ void onMuteButtonClick(boolean z3) {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onClick() {
                        VideoFloatWindowManager.LJI(this.LIZ.d, VideoFloatWindowManager.ActionType.CLICK, false);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onShow() {
                        VideoFloatWindowManager.LJI(this.LIZ.d, VideoFloatWindowManager.ActionType.SHOW, false);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZJ() {
                        IFloatWindowManager.DefaultImpls.hideFloatWindow$default(this.LIZ, false, 1, null);
                        VideoFloatWindowManager.LJI(this.LIZ.d, VideoFloatWindowManager.ActionType.CLOSE, false);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onClose() {
                        this.LIZ.hideFloatWindow(false);
                        VideoFloatWindowManager.LJI(this.LIZ.d, VideoFloatWindowManager.ActionType.CLOSE, true);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onReturnClick() throws PackageManager.NameNotFoundException {
                        Application applicationLIZ2 = C442650HHg.LIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "getApplication(...)");
                        String packageName = C442650HHg.LIZ().getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        C1456650nts.LIZIZ(applicationLIZ2, packageName);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onConfigurationChanged(Configuration newConfig) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        LiveFloatWindow liveFloatWindowLIZJ4 = this.LIZ.LIZJ();
                        if (liveFloatWindowLIZJ4 != null) {
                            liveFloatWindowLIZJ4.onConfigurationChanged(newConfig);
                        }
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZ(int i2, int i3) {
                        boolean z3;
                        int i4;
                        DataCenter dataCenterLIZIZ;
                        DataCenter dataCenterLIZIZ2;
                        LiveFloatWindow liveFloatWindowLIZJ4 = this.LIZ.LIZJ();
                        if (liveFloatWindowLIZJ4 != null) {
                            VideoFloatWindowManager videoFloatWindowManager = this.LIZ;
                            if (i2 < i3) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!VrUtils.LIZLLL(videoFloatWindowManager.LIZIZ()) || (((dataCenterLIZIZ = videoFloatWindowManager.LIZIZ()) == null || !DataCenterExtensionsKt.isPortrait(dataCenterLIZIZ, true) || z3) && (((dataCenterLIZIZ2 = videoFloatWindowManager.LIZIZ()) != null && DataCenterExtensionsKt.isPortrait(dataCenterLIZIZ2, true)) || !z3))) {
                                i4 = i2;
                                i2 = i3;
                            } else {
                                i4 = i3;
                            }
                            liveFloatWindowLIZJ4.getFloatView().updateWH(i4, i2);
                            int screenWidth = UIUtils.getScreenWidth(C442650HHg.LIZ());
                            int screenHeight = UIUtils.getScreenHeight(C442650HHg.LIZ());
                            int iMin = Math.min(screenWidth, screenHeight) - i4;
                            Application applicationLIZ2 = C442650HHg.LIZ();
                            C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
                            liveFloatWindowLIZJ4.getFloatView().updatePos(iMin - ((int) UIUtils.dip2Px(applicationLIZ2, VideoFloatWindowManager.h)), (Math.max(screenWidth, screenHeight) - i2) - ((int) UIUtils.dip2Px(C442650HHg.LIZ(), VideoFloatWindowManager.i)));
                            liveFloatWindowLIZJ4.show();
                        }
                    }
                });
                if (C07NN.LIZJ(C04OK.LIZ().b).mg(PaidSceneEnum.ALL) && C07P6.LIZ.getValue().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
                builderWith.setView(videoFloatWindowView);
                builderWith.setWidth(0);
                builderWith.setHeight(0);
                builderWith.setTag(this.a);
                builderWith.setMoveType(2);
                builderWith.setMargin((int) UIUtils.dip2Px(C442650HHg.LIZ(), 12.0f), (int) UIUtils.dip2Px(C442650HHg.LIZ(), 12.0f));
                builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
                builderWith.setDesktopShow(true);
                builderWith.setInsideWindow(true);
                builderWith.setNeedBanRecord(z);
                builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0Zmf
                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onBackToDestop() {
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onHide() {
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onMoveStart() {
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onPosUpdate(int i2, int i3) {
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onShow() {
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onMoveEnd() {
                        C913940ZmX c913940ZmX = this.LIZ.e;
                        if (c913940ZmX != null) {
                            c913940ZmX.LJIIL();
                        }
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onClick() throws PackageManager.NameNotFoundException {
                        String packageName;
                        String packageName2;
                        C913940ZmX c913940ZmX = this.LIZ.e;
                        if (c913940ZmX != null) {
                            c913940ZmX.LJIIJ(null, null);
                        }
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null) {
                            roomContextLIZLLL.i7 = new FloatWindowRevisitParam("out", SystemClock.elapsedRealtime(), MiPushMessage.KEY_CONTENT, ProfileManager.VERSION, null, 16, null);
                        }
                        String str = "";
                        if (!new SSettingKey<Boolean>() { // from class: X.0OoN
                            {
                                Boolean bool = Boolean.FALSE;
                            }
                        }.getValue().booleanValue()) {
                            IFloatWindowManager.DefaultImpls.hideFloatWindow$default(this.LIZ, false, 1, null);
                            Application applicationLIZ2 = C442650HHg.LIZ();
                            Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "getApplication(...)");
                            Application applicationLIZ3 = C442650HHg.LIZ();
                            if (applicationLIZ3 != null && (packageName2 = applicationLIZ3.getPackageName()) != null) {
                                str = packageName2;
                            }
                            C1456650nts.LIZIZ(applicationLIZ2, str);
                            return;
                        }
                        Application applicationLIZ4 = C442650HHg.LIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZ4, "getApplication(...)");
                        Application applicationLIZ5 = C442650HHg.LIZ();
                        if (applicationLIZ5 != null && (packageName = applicationLIZ5.getPackageName()) != null) {
                            str = packageName;
                        }
                        if (!C1456650nts.LIZIZ(applicationLIZ4, str)) {
                            return;
                        }
                        IFloatWindowManager.DefaultImpls.hideFloatWindow$default(this.LIZ, false, 1, null);
                    }
                });
                builderWith.build();
            }
            Room room = C04OK.LIZ().b;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            if (!C07NN.LIZ(roomId, null).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                ALogger.i("VideoFloatWindowManager", "showFloatWindow cant show: PaidLiveUtils.hasFullWatchRight is false");
                return;
            }
            if (!C07NN.LIZ(roomId, null).hg(PaidInteractEntry.CONTROL_ENTRY_FLOAT_WINDOW)) {
                ALogger.i("VideoFloatWindowManager", "showFloatWindow cant show: paidManagerService check is false");
                return;
            }
            if (this.b != null) {
                LiveFloatWindow liveFloatWindowLIZJ4 = LIZJ();
                if ((liveFloatWindowLIZJ4 == null || !liveFloatWindowLIZJ4.isShowing()) && (liveFloatWindowLIZJ = LIZJ()) != null) {
                    liveFloatWindowLIZJ.show();
                    liveFloatWindowLIZJ.hide();
                    KeyEvent.Callback view = liveFloatWindowLIZJ.getFloatView().getView();
                    if (view instanceof InterfaceC914100Zmn) {
                        ((InterfaceC914100Zmn) view).LIZLLL(this.b, true);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void setRoom(Room room) {
        this.b = room;
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && !((ArrayList) this.d).contains(videoFloatManagerListener)) {
            ((ArrayList) this.d).add(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && ((ArrayList) this.d).contains(videoFloatManagerListener)) {
            ((ArrayList) this.d).remove(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdk.floatview.IFloatWindowManager
    public final void hideFloatWindow(boolean z) {
        KeyEvent.Callback view;
        InterfaceC914100Zmn interfaceC914100Zmn;
        InterfaceC914100Zmn interfaceC914100Zmn2;
        VideoFloatWindowService.Companion.getClass();
        C454590HlO.LIZ();
        C913940ZmX c913940ZmX = this.e;
        KeyEvent.Callback view2 = null;
        if (c913940ZmX != null) {
            c913940ZmX.LJIIJJI(z, null, null);
        }
        LiveFloatWindow liveFloatWindowLIZJ = LIZJ();
        if (liveFloatWindowLIZJ != null) {
            LiveFloatView floatView = liveFloatWindowLIZJ.getFloatView();
            if (floatView != null) {
                view = floatView.getView();
            } else {
                view = null;
            }
            if ((view instanceof InterfaceC914100Zmn) && (interfaceC914100Zmn2 = (InterfaceC914100Zmn) view) != null) {
                interfaceC914100Zmn2.stop();
            }
            if (liveFloatWindowLIZJ.isShowing()) {
                liveFloatWindowLIZJ.hide();
            }
            LiveFloatView floatView2 = liveFloatWindowLIZJ.getFloatView();
            if (floatView2 != null) {
                view2 = floatView2.getView();
            }
            if ((view2 instanceof InterfaceC914100Zmn) && (interfaceC914100Zmn = (InterfaceC914100Zmn) view2) != null) {
                interfaceC914100Zmn.reset();
            }
        }
    }

    public static void LJI(List list, ActionType actionType, boolean z) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        int i2 = C914090Zmm.LIZ[actionType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
                                if (videoFloatManagerListener != null) {
                                    videoFloatManagerListener.onReturnClick();
                                }
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener2 = (IVideoFloatManager.VideoFloatManagerListener) it2.next();
                        if (videoFloatManagerListener2 != null) {
                            videoFloatManagerListener2.onClose(z);
                        }
                    }
                    return;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener3 = (IVideoFloatManager.VideoFloatManagerListener) it3.next();
                    if (videoFloatManagerListener3 != null) {
                        videoFloatManagerListener3.onMuteButtonClick(z);
                    }
                }
                return;
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener4 = (IVideoFloatManager.VideoFloatManagerListener) it4.next();
                if (videoFloatManagerListener4 != null) {
                    videoFloatManagerListener4.onClick();
                }
            }
            return;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener5 = (IVideoFloatManager.VideoFloatManagerListener) it5.next();
            if (videoFloatManagerListener5 != null) {
                videoFloatManagerListener5.onShow();
            }
        }
    }
}
