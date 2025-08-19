package com.bytedance.android.livesdk.api;

import X.AbstractC272200Aet;
import X.AbstractC904960ZVj;
import X.AbstractC919760Zvv;
import X.C923240a1X;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.IRoomManager;
import com.bytedance.android.live.room.IRoomUtils;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.live.room.apm.ILiveMkMetricHelper;
import com.bytedance.android.live.room.apm.ILiveMkStallManager;
import com.bytedance.android.live.room.apm.ILiveRoomAPMMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomFpsMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.ViewPagerDelegate;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.detail.ILivePingController;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.room.business.permission.IRoomForceLoginHelper;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.chatroom.room.log.IRoomALogHelper;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog;
import com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager;
import com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomEngineHookService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;

@ServiceLookup("com.bytedance.android.livesdk.impl.RoomModuleService")
/* loaded from: classes16.dex */
public interface IRoomModuleService extends IService {
    IAutoPageChangeManager createAutoPageChangeManager(LifecycleOwner lifecycleOwner, ViewPagerDelegate viewPagerDelegate, PagerAdapter pagerAdapter);

    IAppBehaviorLogManager getAppBehaviorLogManager();

    List<IBackendHandler> getBackendHandlers();

    ILinkVideoManager getLinkVideoManager();

    ILinkVideoTeaLog getLinkVideoTea();

    ILiveMkMetricHelper getLiveMkMetricHelper();

    C923240a1X getLiveRoomBackendMonitor();

    ILiveRoomBackendUtils getLiveRoomBackendUtils();

    ILiveRoomFpsMonitor getLiveRoomFpsMonitor();

    ILiveRoomMonitorHelper getLiveRoomMonitorHelper();

    ILiveSplitEnterRoomUtils getLiveSplitEnterRoomUtils();

    IPreEnterRoomManager getPreEnterRoomManager();

    IRoomALogHelper getRoomALogHelper();

    IRoomEngineHookService getRoomEngineHookService();

    IRoomForceLoginHelper getRoomForceLoginHelper();

    IRoomManager getRoomManager();

    IRoomParamsConsumeManager getRoomParamsConsumeManager();

    Class<? extends AbstractC919760Zvv> getRoomTaskClass(int i);

    IRoomUtils getRoomUtils();

    IUILinkVideoManager getUILinkVideoManager();

    ILiveMkStallManager newAnchorMkStallManager(IPerformanceManager iPerformanceManager, LivePlayerStallManager livePlayerStallManager, boolean z);

    IBlackScreenMonitor newBlackScreenMonitor(LifecycleOwner lifecycleOwner, long j);

    IEnterRoomController newEnterRoomController(IEnterRoomController.EnterListener enterListener, long j, String str, Object obj, IRoom iRoom);

    ILiveAudienceEndFragment newLiveAudienceEndFragment();

    void newLiveEndTabGuideManager(Bundle bundle, Fragment fragment, AbstractC272200Aet abstractC272200Aet);

    ILiveMkStallManager newLiveMkStallManager(IPerformanceManager iPerformanceManager, LivePlayerStallManager livePlayerStallManager);

    ILivePingController newLivePingController(long j, long j2, String str, boolean z, ILivePingController.PingListener pingListener, DataCenter dataCenter, long j3);

    ILiveRoomAPMMonitor newLiveRoomAPMMonitor(Object obj, Object obj2);

    ILiveRoomAPMTraceMonitor newLiveRoomAPMTraceMonitor(LifecycleOwner lifecycleOwner, Object obj, Object obj2, IBlackScreenMonitor iBlackScreenMonitor);

    IRoomEngine newRoomEngine(AbstractC904960ZVj abstractC904960ZVj);

    IRoomEnterDegradeHelper newRoomEnterDegradeHelper(DataCenter dataCenter, long j);

    IRoomEnterExtensionMonitor newRoomEnterExtensionMonitor(String str);

    IRoomExitExtensionMonitor newRoomExitExtensionMonitor(String str);

    BaseRoomFetcher newRoomFetcher(int i, BaseRoomFetcher.FetchListener fetchListener, long j, String str);

    DialogFragment showLinkVideoDialog(FragmentManager fragmentManager, int i, String str, long j);

    public static final class DefaultImpls {
        public static /* synthetic */ BaseRoomFetcher newRoomFetcher$default(IRoomModuleService iRoomModuleService, int i, BaseRoomFetcher.FetchListener fetchListener, long j, String str, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    j = 0;
                }
                if ((i2 & 8) != 0) {
                    str = "";
                }
                return iRoomModuleService.newRoomFetcher(i, fetchListener, j, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newRoomFetcher");
        }
    }
}
