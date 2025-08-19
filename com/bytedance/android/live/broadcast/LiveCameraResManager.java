package com.bytedance.android.live.broadcast;

import X.C1621630sBy;
import X.C289910BHu;
import Y.AActionS605S0100000_47;
import Y.ACallableS433S0100000_47;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS134S0100000_47;
import android.content.res.AssetManager;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class LiveCameraResManager {
    public static final /* synthetic */ LiveCameraResManager[] $VALUES;
    public static final String FILTER_DIRECTORY;
    public static final String[] FOLDER_RES_FILES;
    public static final LiveCameraResManager INST;
    public static final String ROI;
    public static String sLiveCameraResStoragePath;
    public MutableLiveData<Boolean> isLoadedRes = new MutableLiveData<>();
    public boolean isLoadingRes;
    public String lastTimeFailedReason;

    public static LiveCameraResManager[] values() {
        return (LiveCameraResManager[]) $VALUES.clone();
    }

    public String getROIResPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sLiveCameraResStoragePath);
        sb.append(ROI);
        return StringBuilderCache.release(sb);
    }

    static {
        LiveCameraResManager liveCameraResManager = new LiveCameraResManager();
        INST = liveCameraResManager;
        $VALUES = new LiveCameraResManager[]{liveCameraResManager};
        FILTER_DIRECTORY = "live_res";
        ROI = "roi";
        FOLDER_RES_FILES = new String[0];
        File dir = C1621630sBy.LJI().getDir("live_res", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dir.getAbsolutePath());
        sb.append(File.separator);
        sLiveCameraResStoragePath = StringBuilderCache.release(sb);
    }

    public boolean isLoadedRes() {
        if (this.isLoadedRes.getValue() == null) {
            this.isLoadedRes.setValue(Boolean.valueOf("0.0.23".equals(LivePluginProperties.LIVE_RESOURCE_CURRENT_VERSION.LIZ())));
        }
        return this.isLoadedRes.getValue().booleanValue();
    }

    public synchronized void loadResources() {
        if (this.isLoadingRes) {
            return;
        }
        if ("0.0.23".equals(LivePluginProperties.LIVE_RESOURCE_CURRENT_VERSION.LIZ())) {
            if (this.isLoadedRes.getValue() == null || !this.isLoadedRes.getValue().booleanValue()) {
                Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 74));
            }
        } else {
            this.isLoadingRes = true;
            Flowable.LJIJ(new ACallableS433S0100000_47(this, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS134S0100000_47(this, 4), new AConsumerS134S0100000_47(this, 5), new AActionS605S0100000_47(this, 0));
        }
    }

    public static LiveCameraResManager valueOf(String str) {
        return (LiveCameraResManager) Enum.valueOf(LiveCameraResManager.class, str);
    }

    public static Boolean LIZIZ(LiveCameraResManager liveCameraResManager) throws Throwable {
        liveCameraResManager.getClass();
        AssetManager assets = C1621630sBy.LJI().getAssets();
        boolean z = true;
        for (String str : FOLDER_RES_FILES) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sLiveCameraResStoragePath);
                sb.append(File.separator);
                sb.append(str);
                LJFF(assets, str, StringBuilderCache.release(sb));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.liv405", "lo", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ALogger.e("LiveCameraResManager", e);
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ void LJ(LiveCameraResManager liveCameraResManager, Throwable th) {
        liveCameraResManager.isLoadedRes.setValue(Boolean.FALSE);
        liveCameraResManager.isLoadingRes = false;
        liveCameraResManager.lastTimeFailedReason = th.toString();
        ALogger.e("LiveCameraResManager", th.toString());
    }

    public static void LIZLLL(LiveCameraResManager liveCameraResManager, Boolean bool) {
        liveCameraResManager.getClass();
        if (bool.booleanValue()) {
            liveCameraResManager.isLoadingRes = false;
            PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_RESOURCE_CURRENT_VERSION;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, "0.0.23");
            liveCameraResManager.isLoadedRes.setValue(Boolean.TRUE);
            return;
        }
        liveCameraResManager.isLoadingRes = false;
        liveCameraResManager.isLoadedRes.setValue(Boolean.FALSE);
    }

    public static void LJFF(AssetManager assetManager, String str, String str2) throws Throwable {
        String[] list = assetManager.list(str);
        if (list.length > 0) {
            new File(str2).mkdirs();
            for (String str3 : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                String str4 = File.separator;
                sb.append(str4);
                sb.append(str3);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(str4);
                sb2.append(str3);
                LJFF(assetManager, strRelease, StringBuilderCache.release(sb2));
            }
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            BufferedSink bufferedSinkBuffer = null;
            InputStream inputStreamOpen = assetManager.open(str);
            try {
                Source source = Okio.source(inputStreamOpen);
                try {
                    File file = new File(str2);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    Sink sink = Okio.sink(file);
                    try {
                        bufferedSinkBuffer = Okio.buffer(sink);
                        bufferedSinkBuffer.writeAll(source);
                        bufferedSinkBuffer.flush();
                        bufferedSinkBuffer.close();
                        if (sink != null) {
                            sink.close();
                        }
                        if (source != null) {
                            source.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedSinkBuffer != null) {
                            bufferedSinkBuffer.close();
                        }
                        if (sink != null) {
                            sink.close();
                        }
                        if (source != null) {
                            source.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
