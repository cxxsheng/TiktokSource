package X;

import android.content.Context;
import bytekn.foundation.concurrent.CurrentThreadKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.EmptyByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12NQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NQ implements InterfaceC2315931FeG {
    public static final Object LJ = new Object();
    public static C12NQ LJFF;
    public final Object LIZ;
    public final Context LIZIZ;
    public final ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> LIZJ;
    public final ConcurrentHashMap<Integer, Object> LIZLLL;

    public C12NQ(Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = (Context) context;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
    }

    public static String LIZIZ(String str) {
        String str2 = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null));
        if (str2.length() == 0) {
            return str;
        }
        return str2;
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.INetworkClient
    public final NetResponse fetchFromNetwork(NetRequest netRequest) {
        Intrinsics.checkNotNullParameter(netRequest, "netRequest");
        return new NetResponse(601, new EmptyByteReadStream(), -1L, null);
    }

    public final void LIZLLL(int i) {
        Object obj = this.LIZLLL.get(Integer.valueOf(i));
        if (obj != null) {
            synchronized (obj) {
                try {
                    obj.notifyAll();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.n.INetworkClientExImpl", "unl1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LIZJ(DownloadTask downloadTask) {
        if (this.LIZLLL.get(Integer.valueOf(downloadTask.getDownloadId())) == null) {
            this.LIZLLL.put(Integer.valueOf(downloadTask.getDownloadId()), new Object());
        }
        Object obj = this.LIZLLL.get(Integer.valueOf(downloadTask.getDownloadId()));
        if (obj != null) {
            synchronized (obj) {
                try {
                    obj.wait();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.n.INetworkClientExImpl", "lock", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        this.LIZLLL.remove(Integer.valueOf(downloadTask.getDownloadId()));
    }

    @Override // X.InterfaceC2315931FeG
    public final void cancel(String requestUrl) {
        String first;
        DownloadTask second;
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Triple<String, DownloadTask, NetResponse> triple = this.LIZJ.get(LIZIZ(requestUrl));
        if (triple == null) {
            first = "";
            second = null;
        } else {
            first = triple.getFirst();
            second = triple.getSecond();
        }
        DownloadTask downloadTask = second;
        if (downloadTask != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String str = "[下载库][取消][" + first + "][剩余任务" + this.LIZJ.values().size() + "个][DownLoadID : " + downloadTask.getDownloadId() + ']';
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", str, null);
            Downloader.getInstance(this.LIZIZ).cancel(downloadTask.getDownloadId());
            if (!CurrentThreadKt.LIZ()) {
                LIZJ(downloadTask);
            }
        }
    }

    @Override // X.InterfaceC2315931FeG
    public final void pause(String requestUrl) {
        String first;
        DownloadTask second;
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Triple<String, DownloadTask, NetResponse> triple = this.LIZJ.get(LIZIZ(requestUrl));
        String url = null;
        if (triple == null) {
            first = "";
            second = null;
        } else {
            first = triple.getFirst();
            second = triple.getSecond();
        }
        DownloadTask downloadTask = second;
        if (downloadTask != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = new StringBuilder("[下载库][暂停][调用SDK][");
            sb.append(first);
            sb.append("][剩余任务");
            sb.append(this.LIZJ.values().size());
            sb.append("个][暂停链接:");
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                url = downloadInfo.getUrl();
            }
            sb.append((Object) url);
            sb.append(']');
            String string = sb.toString();
            c2318031Fhe.getClass();
            C2318031Fhe.LIZLLL("JKL", string);
            Downloader.getInstance(this.LIZIZ).pause(downloadTask.getDownloadId());
            if (!CurrentThreadKt.LIZ()) {
                LIZJ(downloadTask);
            }
        }
    }

    @Override // X.InterfaceC2315931FeG
    public final NetResponse LIZ(NetRequest netRequest, String path, String tag, final C12NU c12nu) throws JSONException {
        DownloadTask second;
        NetResponse third;
        Intrinsics.checkNotNullParameter(netRequest, "netRequest");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Triple<String, DownloadTask, NetResponse> triple = this.LIZJ.get(LIZIZ(netRequest.getUrl()));
        Object obj = null;
        if (triple == null) {
            second = null;
        } else {
            second = triple.getSecond();
        }
        if (second != null && second.getDownloadId() != 0) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[下载库][恢复下载请求][");
            sb.append(tag);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZJ("JKL", strRelease);
            Downloader.getInstance(this.LIZIZ).resume(second.getDownloadId());
        } else {
            second = BaseDownloader.with(this.LIZIZ);
            second.url(netRequest.getUrl());
            List<String> list = netRequest.LIZ;
            if (list != null) {
                second.backUpUrls(list);
            }
            second.savePath(C2315281FdD.LJIIIIZZ(path));
            second.name(C2315281FdD.LJI(path));
            second.setTaskPriority(5);
            EpABConfig.INSTANCE.getClass();
            if (EpABConfig.LJIILL) {
                second.fastDownload();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fast_download_thread_pool_size_limit", EpABConfig.LJIILLIIL);
                second.downloadSetting(jSONObject);
            }
            Map<String, Object> map = netRequest.LIZIZ;
            if (map != null) {
                obj = map.get("ParamsNetLimit");
            }
            if ((obj instanceof Long) && !Intrinsics.areEqual(obj, (Object) 0L)) {
                second.throttleNetSpeed(((Number) obj).longValue());
            }
            second.subThreadListener(new IDownloadListener() { // from class: X.12NR
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    C12NU c12nu2 = c12nu;
                    if (c12nu2 != null) {
                        c12nu2.onProgress(entity.getDownloadProcess(), entity.getTotalBytes());
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo entity) {
                    String first;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][开始][");
                    sb2.append(first);
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZJ("JKL", strRelease2);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo entity) {
                    String first;
                    NetResponse third2;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][取消][");
                    sb2.append(first);
                    sb2.append("][网络响应码: ");
                    sb2.append(entity.getHttpStatusCode());
                    sb2.append("][耗时:");
                    sb2.append(entity.getDownloadTime());
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap2 = this.a.LIZJ;
                    String url2 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple3 = concurrentHashMap2.get(C12NQ.LIZIZ(url2));
                    if (triple3 != null && (third2 = triple3.getThird()) != null) {
                        third2.LIZ = 600;
                        third2.LIZIZ = new EmptyByteReadStream();
                        third2.LIZJ = -3L;
                    }
                    C12NQ c12nq = this.a;
                    String url3 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "entity.url");
                    c12nq.LIZJ.remove(C12NQ.LIZIZ(url3));
                    this.a.LIZLLL(entity.getId());
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo entity) {
                    String first;
                    NetResponse third2;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][暂停][");
                    sb2.append(first);
                    sb2.append("][网络状态码:");
                    sb2.append(entity.getHttpStatusCode());
                    sb2.append("][进度:");
                    sb2.append(entity.getDownloadProcess());
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZLLL("JKL", strRelease2);
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap2 = this.a.LIZJ;
                    String url2 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple3 = concurrentHashMap2.get(C12NQ.LIZIZ(url2));
                    if (triple3 != null && (third2 = triple3.getThird()) != null) {
                        third2.LIZ = 206;
                        third2.LIZIZ = new EmptyByteReadStream();
                        third2.LIZJ = -2L;
                    }
                    this.a.LIZLLL(entity.getId());
                }

                /* JADX WARN: Type inference failed for: r0v20, types: [X.12Tn] */
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    String first;
                    long totalBytes;
                    NetResponse third2;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][成功][");
                    sb2.append(first);
                    sb2.append("][状态码:");
                    sb2.append(entity.getHttpStatusCode());
                    sb2.append("][总大小:");
                    sb2.append(entity.getTotalBytes());
                    sb2.append("][耗时:");
                    sb2.append(entity.getDownloadTime());
                    sb2.append("][FastMode: ");
                    EpABConfig.INSTANCE.getClass();
                    sb2.append(EpABConfig.LJIILL);
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZJ("JKL", strRelease2);
                    File file = new File(entity.getTargetFilePath());
                    final FileInputStream fileInputStream = new FileInputStream(file);
                    final ?? r0 = new FilterInputStream(fileInputStream) { // from class: X.12Tn
                        public final /* synthetic */ FileInputStream a;

                        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            super.close();
                            this.a.close();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fileInputStream);
                            this.a = fileInputStream;
                        }
                    };
                    ByteReadStream byteReadStream = new ByteReadStream(r0) { // from class: X.12NS
                        public final InputStream LIZ;

                        @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
                        public final void close() throws IOException {
                            this.LIZ.close();
                        }

                        @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
                        public final int read() {
                            return this.LIZ.read();
                        }

                        @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
                        public final boolean available() {
                            if (this.LIZ.available() >= 0) {
                                return true;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(r0, "inputStream");
                            this.LIZ = r0;
                        }

                        @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
                        public final int read(byte[] b, int i, int i2) {
                            Intrinsics.checkNotNullParameter(b, "b");
                            return this.LIZ.read(b, i, i2);
                        }
                    };
                    if (entity.getTotalBytes() == 0) {
                        totalBytes = file.length();
                    } else {
                        totalBytes = entity.getTotalBytes();
                    }
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap2 = this.a.LIZJ;
                    String url2 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple3 = concurrentHashMap2.get(C12NQ.LIZIZ(url2));
                    if (triple3 != null && (third2 = triple3.getThird()) != null) {
                        third2.LIZ = CameraPositionSearchWaitTime.DEFAULT;
                        third2.LIZIZ = byteReadStream;
                        third2.LIZJ = totalBytes;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(entity.getSavePath());
                        sb3.append((Object) File.separator);
                        sb3.append((Object) entity.getName());
                        third2.LJ = StringBuilderCache.release(sb3);
                    }
                    C12NQ c12nq = this.a;
                    String url3 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "entity.url");
                    c12nq.LIZJ.remove(C12NQ.LIZIZ(url3));
                    this.a.LIZLLL(entity.getId());
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo entity, BaseException baseException) {
                    String first;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][重试][");
                    sb2.append(first);
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo entity, BaseException e) {
                    String first;
                    NetResponse third2;
                    int httpStatusCode;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(e, "e");
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap = this.a.LIZJ;
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple2 = concurrentHashMap.get(C12NQ.LIZIZ(url));
                    if (triple2 == null || (first = triple2.getFirst()) == null) {
                        first = "";
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[下载库][失败][");
                    sb2.append(first);
                    sb2.append("][耗时:");
                    sb2.append(entity.getDownloadTime());
                    sb2.append("][StatusCode:");
                    sb2.append(entity.getHttpStatusCode());
                    sb2.append("][Size: ");
                    sb2.append(entity.getExpectFileLength());
                    sb2.append("][ErrorMsg:");
                    sb2.append((Object) e.getErrorMessage());
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                    ConcurrentHashMap<String, Triple<String, DownloadTask, NetResponse>> concurrentHashMap2 = this.a.LIZJ;
                    String url2 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "entity.url");
                    Triple<String, DownloadTask, NetResponse> triple3 = concurrentHashMap2.get(C12NQ.LIZIZ(url2));
                    if (triple3 != null && (third2 = triple3.getThird()) != null) {
                        if (entity.getHttpStatusCode() == 200) {
                            httpStatusCode = 601;
                        } else {
                            httpStatusCode = entity.getHttpStatusCode();
                        }
                        third2.LIZ = httpStatusCode;
                        third2.LIZIZ = new EmptyByteReadStream();
                        third2.LIZJ = -1L;
                        third2.LIZLLL = e.getErrorMessage();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C12NQ c12nq = this.a;
                    String url3 = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "entity.url");
                    c12nq.LIZJ.remove(C12NQ.LIZIZ(url3));
                    this.a.LIZLLL(entity.getId());
                }
            });
            triple = new Triple<>(tag, second, new NetResponse(601, new EmptyByteReadStream(), -1L, null));
            this.LIZJ.put(LIZIZ(netRequest.getUrl()), triple);
            second.download();
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[下载库][收到下载请求][");
            sb2.append(tag);
            sb2.append(']');
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZJ("JKL", strRelease2);
        }
        LIZJ(second);
        if (triple == null || (third = triple.getThird()) == null) {
            return new NetResponse(601, new EmptyByteReadStream(), -1L, null);
        }
        return third;
    }
}
