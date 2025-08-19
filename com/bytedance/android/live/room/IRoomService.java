package com.bytedance.android.live.room;

import X.C1478670oTO;
import X.C941030aUE;
import X.InterfaceC1322470kPS;
import X.InterfaceC1627390sLG;
import X.InterfaceC1795706ts;
import X.InterfaceC1901807Qf;
import X.InterfaceC1901907Qg;
import X.InterfaceC2278981E2b;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

@ServiceLookup("com.bytedance.android.livesdk.module.RoomService")
/* loaded from: classes34.dex */
public interface IRoomService extends IMiddlewareRoomService, ILiveRoomService {
    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    /* bridge */ /* synthetic */ IBaseLiveActionHandler actionHandler();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    ILiveActionHandler actionHandler();

    InterfaceC1901807Qf getAnimatedButtonController();

    InterfaceC1901807Qf getAnimatedButtonController(long j, long j2);

    Class<? extends AbsMergeWidget> getCardPlaceWidgetClass();

    AbsMergeWidget getCardPlaceWidgetInstance();

    C1478670oTO getCrossRoomGift();

    Dialog getEnsureKickOutDialog(Context context, long j, String str, String str2, String str3);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    InterfaceC1322470kPS getFontManager();

    int getInteractionLayoutId();

    int getLiveCurType();

    InterfaceC2278981E2b getLiveMultiTabHandler();

    String getLiveType(Room room);

    Dialog getManageDialog(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle, boolean z4);

    ILiveRecordService getRecordService();

    IMessage getRoomPushMessage(long j, ImageModel imageModel, String str, int i, String str2, String str3, String str4, String str5);

    InterfaceC1627390sLG getShortTermIndicatorManager(DataCenter dataCenter);

    InterfaceC1795706ts getToolbarConfig();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    Class<? extends Widget> getToolbarWidgetClass();

    Class<? extends Widget> getTopRightBannerWidgetClass();

    LiveRecyclableWidget getUnionAnchorInfoWidget(boolean z);

    HashMap<String, Class<? extends LiveRecyclableWidget>> getWidgetPool();

    void gotoLiveByProfile(Activity activity, DataCenter dataCenter, String str, String str2, long j);

    Disposable inviteUserForGame(DataCenter dataCenter, long j);

    boolean isAudienceNewMorePanel(DataCenter dataCenter);

    boolean isAudienceNewMorePanelLightTheme(DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isClearRecord();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isClearScreenDisableGuide();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isNewFeedStyle(DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isNewStyleForTTLite(DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isOnNeedMuteAudioFullPage();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isOpenCropImagePage();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean isRecording();

    boolean isStopPlayingOnBg();

    boolean isVrCamera(DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean judgeTargetOnClearScreenForSingleView(int i, int i2, View view, MotionEvent motionEvent);

    InterfaceC1901907Qg messageManagerHelper();

    boolean needHideShare(IUser iUser);

    PermissionGrantStatus obtainPermissionGrantStatus();

    void openDrawer(Activity activity, boolean z, Bundle bundle, DataCenter dataCenter);

    Spannable parsePatternAndGetSpannable(Text text, String str);

    Spannable parsePatternAndGetSpannable(String str, Text text);

    void preOpenLynxDrawer(Activity activity, boolean z, Bundle bundle, DataCenter dataCenter);

    void registerActions();

    void savePermissionGrantStatus(PermissionGrantStatus permissionGrantStatus);

    void setBroadcastActivityDirectlyShow(boolean z);

    C1478670oTO setCrossRoomGift(C1478670oTO c1478670oTO);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    void setIsOpenCropImagePage(boolean z);

    void setLiveCurType(int i);

    void setLiveRoomDetail(DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    boolean shouldFeedbackInterceptLeaveRoom(DataCenter dataCenter, int i);

    Disposable silenceAnonymousUser(long j, boolean z, Consumer<C941030aUE<Object>> consumer, Consumer<Throwable> consumer2);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    void stopMultiLinkNotification();

    IToolbarManagerHelper toolbarManagerHelper();

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    void updateMultiLinkNotificationStatus(boolean z);

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    void userInfoAutoAntiDeterioration();
}
