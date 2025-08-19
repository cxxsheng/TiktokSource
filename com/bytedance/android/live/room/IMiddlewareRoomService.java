package com.bytedance.android.live.room;

import X.AbstractC904960ZVj;
import X.C0B36;
import X.C941030aUE;
import X.InterfaceC1154804Wx;
import X.InterfaceC1322470kPS;
import X.InterfaceC919620Zvh;
import X.InterfaceC940100aSj;
import X.InterfaceC947030adu;
import X.InterfaceC953260anx;
import X.InterfaceC953270any;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface IMiddlewareRoomService extends IService {
    IBaseLiveActionHandler actionHandler();

    InterfaceC919620Zvh backToRoomDataUtil();

    boolean checkOrLoadAudioResource();

    void checkUerLiveFilterReason(String str, String str2, Function1<? super String, Unit> function1);

    Object configRoomParamsProducer(Object obj, Set<?> set, Bundle bundle);

    void doOnToolbarViewModelInit(DataCenter dataCenter);

    InterfaceC947030adu followTeaAndTraceMonitor();

    LiveEndPageData getDynamicComponentFromHost(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo);

    InterfaceC953260anx getEnterConfigManager();

    InterfaceC1322470kPS getFontManager();

    String getIntentRecognition();

    C0B36 getLiveOntologyRecord();

    ILiveRecordService getMiddlewareRecordService();

    MiddlewareRoomContext getMiddlewareRoomContextFromRoomSession(AbstractC904960ZVj abstractC904960ZVj);

    Observable<C941030aUE<Room>> getRoomInfoByScene(long j, String str);

    Class<? extends Widget> getToolbarWidgetClass();

    Class<? extends LiveRecyclableWidget> getVSRoomRankWidget();

    boolean isClearRecord();

    boolean isClearScreenDisableGuide();

    boolean isNewFeedStyle(DataCenter dataCenter);

    boolean isNewStyleForTTLite(DataCenter dataCenter);

    boolean isOnNeedMuteAudioFullPage();

    boolean isOpenCropImagePage();

    boolean isRecording();

    boolean isSlideUpTipShowing();

    boolean judgeTargetOnClearScreenForSingleView(int i, int i2, View view, MotionEvent motionEvent);

    InterfaceC1154804Wx roomCacheManager();

    InterfaceC940100aSj roomInteractService();

    void setIsOnNeedMuteAudioFullPage(boolean z);

    void setIsOpenCropImagePage(boolean z);

    void setOnNeedMuteAudioFullPage(boolean z);

    InterfaceC953270any share();

    boolean shouldFeedbackInterceptLeaveRoom(DataCenter dataCenter, int i);

    void showRecordTipDialog();

    void stopMultiLinkNotification();

    void updateMultiLinkNotificationStatus(boolean z);

    void userInfoAutoAntiDeterioration();
}
