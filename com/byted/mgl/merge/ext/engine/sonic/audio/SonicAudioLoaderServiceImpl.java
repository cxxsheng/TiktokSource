package com.byted.mgl.merge.ext.engine.sonic.audio;

import O.O;
import android.app.Application;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.base.SonicApp;
import com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* loaded from: classes30.dex */
public final class SonicAudioLoaderServiceImpl implements SonicAudioLoaderService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final OkHttpClient okhttpClient;

    public static final class Companion {
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicAudioLoaderService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicAudioLoaderService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicAudioLoaderService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicAudioLoaderService.DefaultImpls.onInit(this, sonicApp);
    }

    public SonicAudioLoaderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.okhttpClient = new OkHttpClient();
    }

    @Override // com.bytedance.sonic.audio.SonicAudioLoaderService
    public void load(String url, final SonicAudioLoaderService.ISonicAudioLoaderListener listener) {
        BdpRequestType bdpRequestType;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpLogger.i("SonicAudioLoaderServiceImpl", "loadUrl: ", url);
        try {
            Request.Builder builder = new Request.Builder();
            builder.url(url);
            if (builder.build() != null) {
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
                if (Intrinsics.areEqual("ttnet", ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getEngineRequestType(this.appContext))) {
                    bdpRequestType = BdpRequestType.HOST;
                } else {
                    bdpRequestType = BdpRequestType.OK;
                }
                BdpNetRequest.Builder builder2 = new BdpNetRequest.Builder(this.appContext, url, BdpFromSource.merge);
                builder2.requestLibType(bdpRequestType);
                builder2.get();
                BdpNetRequest bdpNetRequestBuild = builder2.build();
                BdpLogger.d("SonicAudioLoaderServiceImpl", "load use:", bdpRequestType.name());
                BdpNetworkManager.Companion.with(hostApplication).queueRequest(bdpNetRequestBuild, new BdpRequestCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.audio.SonicAudioLoaderServiceImpl.load.1
                    @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                    public void onCancel(int i, BdpNetRequest request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                    }

                    @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                    public void onStart(int i) {
                    }

                    @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                    public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.isSuccessful()) {
                            BdpLogger.d("SonicAudioLoaderServiceImpl", "load url succeeded.");
                            byte[] bArrBytes = response.bytes();
                            if (bArrBytes == null) {
                                BdpLogger.e("SonicAudioLoaderServiceImpl", "response.getRawData() == null");
                                listener.onResponse(0);
                            } else {
                                listener.onResponse(bArrBytes.length);
                                listener.onData(bArrBytes, bArrBytes.length);
                            }
                        } else {
                            BdpLogger.d("SonicAudioLoaderServiceImpl", "loadUrl failed.");
                            Throwable throwable = response.getThrowable();
                            BdpLogger.e("SonicAudioLoaderServiceImpl", Log.getStackTraceString(throwable));
                            if (throwable instanceof IOException) {
                                listener.onError(new Error(throwable));
                            } else {
                                listener.onError(new Error("request failed."));
                            }
                        }
                        listener.onEnd();
                    }
                });
                return;
            }
        } catch (RuntimeException e) {
            BdpLogger.e("SonicAudioLoaderServiceImpl", e);
        }
        listener.onError(new Error(O.C("unexpected url: ", url)));
    }
}
