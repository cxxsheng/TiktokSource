package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEDownloaderConfig;
import com.ss.android.vesdk.VEFileDownloader;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS5S1000100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Sen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730780Sen implements InterfaceC720350S7i {
    public static String LIZIZ;
    public static InterfaceC730810Seq LIZLLL;
    public static volatile boolean LJ;
    public static final C730780Sen LIZ = new C730780Sen();
    public static final Map<String, VEFileDownloader> LIZJ = Collections.synchronizedMap(new LinkedHashMap());

    @Override // X.InterfaceC720350S7i
    public final void LIZLLL() {
        LIZLLL = null;
    }

    public static void LJ() {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear download size=");
        Map<String, VEFileDownloader> map = LIZJ;
        sb.append(map.size());
        ToolsLogUtil.d(c432510Gqs, "EditMusicStream", StringBuilderCache.release(sb));
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            ((VEFileDownloader) it.next()).destroyFileDownload();
        }
        LIZJ.clear();
        LIZIZ = null;
        LIZLLL = null;
    }

    @Override // X.InterfaceC720350S7i
    public final void LIZ() {
        if (LJ) {
            return;
        }
        LJ = true;
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "EditMusicStream", "init");
        File file = new File(C1FEY.LJIL);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    @Override // X.InterfaceC720350S7i
    public final void LIZIZ(InterfaceC730810Seq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ();
        LIZLLL = listener;
    }

    @Override // X.InterfaceC720350S7i
    public final int LIZJ(int i, String str) {
        LIZ();
        VEFileDownloader vEFileDownloader = LIZJ.get(str);
        if (vEFileDownloader != null) {
            return vEFileDownloader.getBufferTimeWithTimestamp(i);
        }
        return -1;
    }

    public final String LJFF(String str, String str2) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str3 = null;
        if (z) {
            return null;
        }
        if (MusicDownloadUseUrlKey.LIZ() && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
            return null;
        }
        LIZ();
        String str4 = C1FEY.LJIL;
        if (MusicDownloadUseUrlKey.LIZ()) {
            str3 = str2;
        }
        String filePathWithUrl = VEFileDownloader.getFilePathWithUrl(str4, str, str3);
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dir: ");
        sb.append(str4);
        sb.append(", getFilePathWithUrl url=");
        sb.append(str);
        sb.append(" urlKey=");
        sb.append(str2);
        sb.append(" path=");
        sb.append(filePathWithUrl);
        ToolsLogUtil.d(c432510Gqs, "EditMusicStream", StringBuilderCache.release(sb));
        return filePathWithUrl;
    }

    public final void LJI(final InterfaceC730810Seq listener, final String url, final String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            listener.onError(url, 0, 0, "network not available");
            return;
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreDownload url=");
        sb.append(url);
        sb.append(" urlKey=");
        sb.append(str);
        sb.append(" downloaderMap=");
        sb.append(LIZJ.size());
        ToolsLogUtil.d(c432510Gqs, "EditMusicStream", StringBuilderCache.release(sb));
        LIZ();
        while (true) {
            Map<String, VEFileDownloader> map = LIZJ;
            if (map.size() >= SettingsManager.getInstance().getIntValue("music_stream_on_edit_max_download_count", 3)) {
                String url2 = map.entrySet().iterator().next().getKey();
                Intrinsics.checkNotNull(url2);
                Intrinsics.checkNotNullParameter(url2, "url");
                C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stopPreDownload url=");
                sb2.append(url2);
                ToolsLogUtil.d(c432510Gqs2, "EditMusicStream", StringBuilderCache.release(sb2));
                VEFileDownloader vEFileDownloader = map.get(url2);
                if (vEFileDownloader != null) {
                    vEFileDownloader.destroyFileDownload();
                }
                map.remove(url2);
            } else {
                LIZIZ = url;
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Seo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VEDownloaderConfig vEDownloaderConfig;
                        String str2;
                        final InterfaceC730810Seq interfaceC730810Seq = listener;
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC730810Seq interfaceC730810Seq2 = new InterfaceC730810Seq() { // from class: X.0Sep
                            @Override // X.InterfaceC730810Seq
                            public final void onConnected(String str3) {
                                InterfaceC730810Seq interfaceC730810Seq3;
                                C432510Gqs c432510Gqs3 = C432510Gqs.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onConnected url=");
                                sb3.append(str3);
                                ToolsLogUtil.d(c432510Gqs3, "EditMusicStream", StringBuilderCache.release(sb3));
                                CreativeMonitorExperiment.LJII("music_stream_download", new ALambdaS5S1000100_9(str3, System.currentTimeMillis() - jCurrentTimeMillis, 2));
                                interfaceC730810Seq.onConnected(str3);
                                if (Intrinsics.areEqual(str3, C730780Sen.LIZIZ) && (interfaceC730810Seq3 = C730780Sen.LIZLLL) != null) {
                                    interfaceC730810Seq3.onConnected(str3);
                                }
                            }

                            @Override // X.InterfaceC730810Seq
                            public final void onFinished(final String str3) {
                                InterfaceC730810Seq interfaceC730810Seq3;
                                C432510Gqs c432510Gqs3 = C432510Gqs.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onFinished url=");
                                sb3.append(str3);
                                ToolsLogUtil.d(c432510Gqs3, "EditMusicStream", StringBuilderCache.release(sb3));
                                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                CreativeMonitorExperiment.LJII("music_stream_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.musicStream.MusicStreamMobHelper$mobDownloadOnFinished$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                        creativeMobEvent.appendParam("status", "finish");
                                        String str4 = str3;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        creativeMobEvent.appendParam("url", str4);
                                        creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                                        return Unit.INSTANCE;
                                    }
                                });
                                interfaceC730810Seq.onFinished(str3);
                                if (Intrinsics.areEqual(str3, C730780Sen.LIZIZ) && (interfaceC730810Seq3 = C730780Sen.LIZLLL) != null) {
                                    interfaceC730810Seq3.onFinished(str3);
                                }
                            }

                            @Override // X.InterfaceC730810Seq
                            public final void onProgress(String str3, float f) {
                                InterfaceC730810Seq interfaceC730810Seq3;
                                interfaceC730810Seq.onProgress(str3, f);
                                if (Intrinsics.areEqual(str3, C730780Sen.LIZIZ) && (interfaceC730810Seq3 = C730780Sen.LIZLLL) != null) {
                                    interfaceC730810Seq3.onProgress(str3, f);
                                }
                            }

                            @Override // X.InterfaceC730810Seq
                            public final void onOpenResult(final String str3, final boolean z) {
                                InterfaceC730810Seq interfaceC730810Seq3;
                                C432510Gqs c432510Gqs3 = C432510Gqs.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onOpenResult url=");
                                sb3.append(str3);
                                sb3.append(" success=");
                                sb3.append(z);
                                ToolsLogUtil.d(c432510Gqs3, "EditMusicStream", StringBuilderCache.release(sb3));
                                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                CreativeMonitorExperiment.LJII("music_stream_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.musicStream.MusicStreamMobHelper$mobDownloadOnOpenResult$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                        creativeMobEvent.appendParam("status", "open");
                                        String str4 = str3;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        creativeMobEvent.appendParam("url", str4);
                                        creativeMobEvent.appendParam("success", Boolean.valueOf(z));
                                        creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                                        return Unit.INSTANCE;
                                    }
                                });
                                interfaceC730810Seq.onOpenResult(str3, z);
                                if (Intrinsics.areEqual(str3, C730780Sen.LIZIZ) && (interfaceC730810Seq3 = C730780Sen.LIZLLL) != null) {
                                    interfaceC730810Seq3.onOpenResult(str3, z);
                                }
                            }

                            @Override // X.InterfaceC730810Seq
                            public final void onError(final String str3, final int i, int i2, String str4) {
                                InterfaceC730810Seq interfaceC730810Seq3;
                                C432510Gqs c432510Gqs3 = C432510Gqs.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onError url=");
                                sb3.append(str3);
                                sb3.append(" errorCode=");
                                sb3.append(i);
                                sb3.append(" ext=");
                                sb3.append(i2);
                                sb3.append(" msg=");
                                sb3.append(str4);
                                ToolsLogUtil.d(c432510Gqs3, "EditMusicStream", StringBuilderCache.release(sb3));
                                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                CreativeMonitorExperiment.LJII("music_stream_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.musicStream.MusicStreamMobHelper$mobDownloadOnError$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                        creativeMobEvent.appendParam("status", "error");
                                        String str5 = str3;
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        creativeMobEvent.appendParam("url", str5);
                                        creativeMobEvent.appendParam("errorCode", i);
                                        creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                                        return Unit.INSTANCE;
                                    }
                                });
                                interfaceC730810Seq.onError(str3, i, i2, str4);
                                if (Intrinsics.areEqual(str3, C730780Sen.LIZIZ) && (interfaceC730810Seq3 = C730780Sen.LIZLLL) != null) {
                                    interfaceC730810Seq3.onError(str3, i, i2, str4);
                                }
                            }
                        };
                        VEFileDownloader vEFileDownloader2 = new VEFileDownloader();
                        if (MusicDownloadUseUrlKey.LIZ() && (str2 = str) != null && !StringsKt__StringsKt.isBlank(str2)) {
                            vEDownloaderConfig = new VEDownloaderConfig(url, C1FEY.LJIL, str);
                        } else {
                            vEDownloaderConfig = new VEDownloaderConfig(url, C1FEY.LJIL);
                        }
                        vEDownloaderConfig.maxDownloadCount = SettingsManager.getInstance().getIntValue("music_stream_on_edit_max_download_count", 3);
                        vEDownloaderConfig.maxCacheFileCount = SettingsManager.getInstance().getIntValue("music_stream_on_edit_max_cache_count", 50);
                        vEDownloaderConfig.needSaveFile = true;
                        vEDownloaderConfig.businessTag = 2;
                        vEFileDownloader2.createFileDownload(vEDownloaderConfig, interfaceC730810Seq2);
                        Map<String, VEFileDownloader> map2 = C730780Sen.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(map2, "access$getVeFileDownloaderMap$p(...)");
                        map2.put(url, vEFileDownloader2);
                    }
                });
                return;
            }
        }
    }
}
