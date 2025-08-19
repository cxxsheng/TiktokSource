package com.bytedance.android.ec.adapter.api;

import X.InterfaceC2339661GbR;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.auth.IECNewAuthReport;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider;
import com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService;
import com.bytedance.android.ec.adapter.api.model.msg.AbsECLiveMessage;
import com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IAdapterService {
    void cancelMuteLiveRoom();

    void doDouyinAuth(Activity activity, String str, Function1<? super Boolean, Unit> function1);

    void ecAnnieLifeCallback(String str, InterfaceC2339661GbR interfaceC2339661GbR);

    void excActionBySetting(String str);

    void forceResumePlayer(String str);

    MutableLiveData<Boolean> getAppEnterBackgroundOb();

    IECNewAuthReport getAuthReport();

    void getCurrentAccountPhoneNumber(Function1<? super String, Unit> function1);

    IFragmentDispatcher getFragmentDispatcher();

    IExternalHybridServiceAdapter getIExternaHybridService();

    String getIfClearModeValueWithClick();

    String getIfClearModeValueWithIntroCardShow();

    ILIvePerformanceAdapter getLivePerformanceManager();

    <T> T getLiveSettingsValue(String str, T t2);

    IVideoFloatWindowAdapter getLiveWindowService();

    IMessageManagerService getMessageManagerService();

    IECPlayerViewService getPlayerViewService();

    IStrategyService getStrategyService();

    IUxTracerAdapter getUxTracerService();

    String getWebcastAppId();

    boolean handleSchemaWithLive(Context context, Uri uri, boolean z, Bundle bundle);

    Boolean hasLivePlayingMute();

    void injectMessage();

    void injectMessageOnSaas(Object obj);

    void injectRoomControllerProvider(IECLiveRoomControllerProvider iECLiveRoomControllerProvider);

    <T> void injectRoomControllerProviderV2(T t2);

    boolean isLiveServiceReady();

    boolean isLiving();

    void isPhoneNumberUsedInDouyin(Function1<? super Boolean, Unit> function1);

    void loginUserAgreeAuth(Activity activity, String str, String str2, String str3, boolean z, Function0<Unit> function0, Function0<Unit> function02);

    void muteLiveRoom();

    void notifyCommodityNoFilterStatus(boolean z, boolean z2, IECCommodityNoFilterUploadCallBack iECCommodityNoFilterUploadCallBack);

    void notifyMiniApp(int i);

    void notifyPanelEventByLiveCard(boolean z, int i, long j, long j2, boolean z2);

    void notifyPanelEventByLiveList(boolean z, int i, long j, long j2, boolean z2);

    void notifyPushStream(int i);

    void notifyShowBubble();

    void onOffsetChanged(float f, int i, long j);

    void preOperateNoFilterStatus(boolean z, Bundle bundle);

    void registerPerformanceStrategyTask(ECBasePerformanceStrategyTask eCBasePerformanceStrategyTask);

    void requestForShoppingAccess(Context context, String str);

    void sendLiveLogger(String str, HashMap<String, String> map);

    void sendMessage(AbsECLiveMessage absECLiveMessage);

    void setAutoUnmute(boolean z);

    Fragment showFloatLiveWindow(FrameLayout frameLayout, FragmentManager fragmentManager, FloatExtra floatExtra, IFloatLiveWindow iFloatLiveWindow);

    void showInteractionAndEnterRoom(String str);

    void showInteractionMask(String str);

    Dialog showProtocolConfirmDialog(Context context, String str, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03);

    void unregisterPerformanceStrategyTask();

    public static final class DefaultImpls {
        public static void injectMessageOnSaas(IAdapterService iAdapterService, Object injectionStub) {
            Intrinsics.checkNotNullParameter(injectionStub, "injectionStub");
        }

        public static /* synthetic */ boolean handleSchemaWithLive$default(IAdapterService iAdapterService, Context context, Uri uri, boolean z, Bundle bundle, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                if ((i & 8) != 0) {
                    bundle = new Bundle();
                }
                return iAdapterService.handleSchemaWithLive(context, uri, z, bundle);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleSchemaWithLive");
        }
    }
}
