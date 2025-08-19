package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import X.C197271120c;
import X.InterfaceC1094740eU9;
import X.InterfaceC197443126s;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes35.dex */
public interface IGameCpCloudGameService extends C0PEI {
    <T> String appendOrReplaceData(String str, String str2, T t2);

    void clearRuntime(String str);

    void closeLiveCloudGame(String str, String str2, int i);

    void cloudGamePay(String str);

    Map<String, Object> createStartParams(String str, String str2, String str3, String str4, List<? extends Pair<String, ? extends Object>> list, Map<String, String> map, int i, boolean z);

    String getCloudGameSchemaHost();

    Map<String, String> getCloudGameTrackParams(String str);

    InterfaceC1094740eU9 getDirectPlayCardInfo(String str);

    <T> T getParam(String str, String str2);

    <T> T getTrackParams(long j, String str, String str2);

    boolean hasGameQueuing();

    boolean hasGameRunning();

    boolean hasLogin();

    @Deprecated(message = "给gp云游戏容器调用，切换抖音云游戏容器后废弃")
    void initGameEnv(Context context, String str, String str2, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2);

    void initMonitor(long j, String str, Map<String, String> map);

    boolean isShow();

    void monitorEvent(long j, String str, String str2, Map<String, String> map);

    void onWxMiniProgramResp(int i, String str, String str2);

    void openAuthExchange(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1<? super Boolean, Unit> function1);

    void openCloudGame(Context context, String str, Bundle bundle, IGameCloudGameStatusListener iGameCloudGameStatusListener, IXPlayApiForLive iXPlayApiForLive, InterfaceC197443126s interfaceC197443126s);

    void openCloudGameLynxPage(Context context, String str, Bundle bundle);

    void preloadCloudGamePlugin();

    Observable<C197271120c> registerCloudGameLaunchResult();

    <T> void setTrackValue(long j, String str, String str2, T t2);

    void showForbiddenDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str);

    void trackEvent(long j, String str, String str2, Map<String, String> map);

    void userExecInstall();

    boolean userHasExecInstall();
}
