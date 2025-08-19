package X;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.bean.HostThemeMode;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionStrategyInfo;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.LiveCastBusinessConvertUtil;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.LiveCastSDKConvertUtil;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388991IXe extends CastSourceUIDepend {
    public ILiveCastSourceUIDepend a;

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getHalfControlViewMaxHeight() {
        return 239;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        return 2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final HostThemeMode getThemeMode() {
        return HostThemeMode.LIGHT_MODE;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean canLandscapeExpandControlView() {
        return this.a.canLandscapeExpandControlView();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void changeLiveFlow() {
        this.a.changeLiveFlow();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean customChangeEpisode() {
        return this.a.customChangeEpisode();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean customChangeResolution() {
        return this.a.customChangeResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean enableHalfControlViewGesture() {
        return this.a.enableHalfControlViewGesture();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean enableLandscapeControlViewGesture() {
        return this.a.enableLandscapeControlViewGesture();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAlbumId() {
        return this.a.getAlbumId();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Integer getControlViewParentHeight() {
        return this.a.getControlViewParentHeight();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Integer getControlViewParentWidth() {
        return this.a.getControlViewParentWidth();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getHalfControlStyle() {
        return this.a.getHalfControlStyle();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getMaxRoomResolution() {
        return this.a.getMaxRoomResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final OptionControlViewInfo getOptionControlViewInfo() {
        return super.getOptionControlViewInfo();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return this.a.getOptions();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getSceneId() {
        return this.a.getSceneId();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Long getSearchTimeoutPeriodWifiXsg() {
        return this.a.getSearchTimeoutPeriodWifiXsg();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Integer getSearchViewTargetHeight() {
        return this.a.getSearchViewTargetHeight();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getUISettings() {
        return this.a.getUISettings();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getVideoId() {
        return this.a.getVideoId();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isMatchRoom() {
        return this.a.isMatchRoom();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Boolean isPad() {
        return this.a.isPad();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isPaidRoom() {
        return this.a.isPaidRoom();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isReplayRoom() {
        return this.a.isReplayRoom();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Boolean isXsgDeviceShowNotBDLink() {
        return this.a.isXsgDeviceShowNotBDLink();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean needControlClickEventPassThrough() {
        return this.a.needControlClickEventPassThrough();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onExitCasting() {
        this.a.onExitCasting();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String playerResolution() {
        return this.a.playerResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean searchNeedStartControl() {
        return this.a.searchNeedStartControl();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void showCastControlView() {
        this.a.showCastControlView();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean showHalfControlBackIcon() {
        return this.a.showHalfControlBackIcon();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean showHalfPlayController() {
        return this.a.showHalfPlayController();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean showLandscapePlayController() {
        return this.a.showLandscapePlayController();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean showLandscapeSearchMaskBg() {
        return this.a.showLandscapeSearchMaskBg();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportChangeResolution() {
        return this.a.supportChangeResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportEpisode() {
        return this.a.supportEpisode();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportFoldMode() {
        return this.a.supportFoldMode();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final DanmakuSetting getDanmakuSetting() {
        return LiveCastSDKConvertUtil.LIZIZ(this.a.getDanmakuSetting());
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final LiveScreenMode getLiveScreenMode() {
        LiveCastLiveScreenMode liveScreenMode = this.a.getLiveScreenMode();
        if (liveScreenMode == null) {
            return null;
        }
        int i = C1786806sR.LIZ[liveScreenMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LiveScreenMode.PORTRAIT_SCREEN;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LiveScreenMode.LANDSCAPE_SCREEN;
        }
        return LiveScreenMode.FULL_SCREEN;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final IMatchRoomLandScapeAnimCallback getMatchRoomLandScapeAnimCallback() {
        ILiveCastMatchRoomLandScapeAnimCallback matchRoomLandScapeAnimCallback = this.a.getMatchRoomLandScapeAnimCallback();
        if (matchRoomLandScapeAnimCallback == null) {
            return null;
        }
        return (IMatchRoomLandScapeAnimCallback) LiveCastSDKConvertUtil.LIZ.LIZ(matchRoomLandScapeAnimCallback, new ALambdaS884S0100000_53(matchRoomLandScapeAnimCallback, 55), new ALambdaS937S0100000_53(matchRoomLandScapeAnimCallback, 98));
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final OptionResolutionStrategyInfo getResolutionStrategyInfo() {
        LiveCastOptionResolutionStrategyInfo resolutionStrategyInfo = this.a.getResolutionStrategyInfo();
        if (resolutionStrategyInfo == null) {
            return null;
        }
        return (OptionResolutionStrategyInfo) LiveCastSDKConvertUtil.LIZ.LIZ(resolutionStrategyInfo, new ALambdaS834S0100000_3(resolutionStrategyInfo, 531), AFLambdaS355S0000000_3.get$arr$(676));
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean onKeyEvent(KeyEvent keyEvent) {
        return this.a.onKeyEvent(keyEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onPlayStatus(int i) {
        this.a.getMaxRoomResolution();
    }

    public C2388991IXe(ILiveCastSourceUIDepend depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.a = depend;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void appendLogExtra(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.appendLogExtra(params);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onChangeResolution(ResolutionInfo resolutionInfo) {
        this.a.onChangeResolution(LiveCastBusinessConvertUtil.LIZ(resolutionInfo));
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final ICastLoadingView getHostLoadingView(Context context) {
        ILiveCastLoadingView hostLoadingView = this.a.getHostLoadingView(context);
        if (hostLoadingView == null) {
            return null;
        }
        return (ICastLoadingView) LiveCastSDKConvertUtil.LIZ.LIZ(hostLoadingView, new ALambdaS884S0100000_53(hostLoadingView, 54), new ALambdaS937S0100000_53(hostLoadingView, 96));
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(IGetPlayInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILiveCastSourceUIDepend iLiveCastSourceUIDepend = this.a;
        ILiveCastGetPlayInfoCallback iLiveCastGetPlayInfoCallback = (ILiveCastGetPlayInfoCallback) LiveCastBusinessConvertUtil.LIZ.LIZ(callback, new ALambdaS879S0100000_48(callback, 489), new ALambdaS932S0100000_48(callback, 390));
        Intrinsics.checkNotNull(iLiveCastGetPlayInfoCallback);
        iLiveCastSourceUIDepend.getPlayInfo(iLiveCastGetPlayInfoCallback);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean hostShowToast(String toast, int i) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.a.LIZ(toast);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean openWebPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return this.a.openWebPage(context, url);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.a.useRouteOutCertIdToIntent(context, intent);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void accessibilityAddContent(View view, String str, boolean z) {
        this.a.accessibilityAddContent(view, str, z);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onControlPageClose(Context context, boolean z, int i) {
        this.a.onControlPageClose(context, z, i);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onOpenWebPageClick(String url, boolean z, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a.onOpenWebPageClick(url, z, i);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice newDevice) {
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        ILiveCastSourceUIDepend iLiveCastSourceUIDepend = this.a;
        ILiveCastSourceUIDevice iLiveCastSourceUIDeviceLIZIZ = LiveCastBusinessConvertUtil.LIZIZ(iCastSourceUIDevice);
        ILiveCastSourceUIDevice iLiveCastSourceUIDeviceLIZIZ2 = LiveCastBusinessConvertUtil.LIZIZ(newDevice);
        Intrinsics.checkNotNull(iLiveCastSourceUIDeviceLIZIZ2);
        iLiveCastSourceUIDepend.onDeviceSelected(z, iLiveCastSourceUIDeviceLIZIZ, iLiveCastSourceUIDeviceLIZIZ2);
    }
}
