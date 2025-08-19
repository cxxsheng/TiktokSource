package X;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebResourceResponse;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0nuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457290nuu {
    public static final C1457290nuu LIZIZ = new C1457290nuu();
    public final List<InterfaceC1457310nuw> LIZ;

    public C1457290nuu() {
        LinkedList linkedList = new LinkedList();
        this.LIZ = linkedList;
        linkedList.add(new InterfaceC1457310nuw() { // from class: X.0nuv
            @Override // X.InterfaceC1457310nuw
            public final WebResourceResponse LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!new SSettingKey<Boolean>() { // from class: X.0Zuk
                    {
                        Boolean bool = Boolean.TRUE;
                        String[] strArr = {"false:不开启", "true:开启"};
                    }
                }.getValue().booleanValue()) {
                    return null;
                }
                return LiveResourcesDistribution.INSTANCE.interceptRequest(null, uri.toString());
            }
        });
        linkedList.add(new InterfaceC1457310nuw() { // from class: X.0oXt
            @Override // X.InterfaceC1457310nuw
            public final WebResourceResponse LIZ(Uri uri) {
                String path;
                String str;
                PipedInputStream pipedInputStream;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!new SSettingKey<Boolean>() { // from class: X.0mfF
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue() || (path = uri.getPath()) == null) {
                    return null;
                }
                if (!StringsKt__StringsJVMKt.endsWith$default(path, "jpg", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(path, "jpeg", false, 2, null)) {
                    if (StringsKt__StringsJVMKt.endsWith$default(path, "png", false, 2, null)) {
                        str = "image/png";
                    } else if (StringsKt__StringsJVMKt.endsWith$default(path, "gif", false, 2, null)) {
                        str = "image/gif";
                    } else {
                        if (!StringsKt__StringsJVMKt.endsWith$default(path, "ico", false, 2, null)) {
                            return null;
                        }
                        str = "image/x-icon";
                    }
                } else {
                    str = "image/jpeg";
                }
                TransmitHandler transmitHandler = ImageLoader.LIZ;
                final PipedOutputStream pipedOutputStream = new PipedOutputStream();
                try {
                    pipedInputStream = new PipedInputStream(pipedOutputStream);
                    Fresco.getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(uri).build(), null).subscribe(new DataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: X.0ynn
                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onProgressUpdate(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onCancellation(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            try {
                                pipedOutputStream.close();
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.ImageLoader$2", "onCancellation", "java/io/IOException", ProfileManager.VERSION);
                            } catch (Throwable th) {
                                dataSource.close();
                                throw th;
                            }
                            dataSource.close();
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onFailure(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            try {
                                pipedOutputStream.close();
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.ImageLoader$2", "ofai1", "java/io/IOException", ProfileManager.VERSION);
                            } catch (Throwable th) {
                                dataSource.close();
                                throw th;
                            }
                            dataSource.close();
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onNewResult(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            CloseableReference<PooledByteBuffer> result = dataSource.getResult();
                            if (result != null) {
                                PooledByteBuffer pooledByteBuffer = result.get();
                                byte[] bArr = new byte[pooledByteBuffer.size()];
                                pooledByteBuffer.read(0, bArr, 0, pooledByteBuffer.size());
                                try {
                                    try {
                                        pipedOutputStream.write(bArr);
                                        pipedOutputStream.close();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.ImageLoader$2", "onNewResult", "java/io/IOException", ProfileManager.VERSION);
                                    }
                                } finally {
                                    dataSource.close();
                                }
                            }
                        }
                    }, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.ima50", "getEncodedImageStream", "java/io/IOException", ProfileManager.VERSION);
                    pipedInputStream = null;
                }
                if (pipedInputStream == null) {
                    return null;
                }
                return new WebResourceResponse(str, "", pipedInputStream);
            }
        });
        linkedList.add(new C1457280nut());
    }

    public static String LIZ(String str) {
        Uri.Builder builderBuildUpon = Uri.parse("liveresource://file").buildUpon();
        builderBuildUpon.scheme("liveresource").appendQueryParameter(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        return builderBuildUpon.build().toString();
    }

    public final void LIZIZ(String str) {
        for (InterfaceC1457310nuw interfaceC1457310nuw : this.LIZ) {
            if (interfaceC1457310nuw instanceof C1457280nut) {
                C1457280nut c1457280nut = (C1457280nut) interfaceC1457310nuw;
                c1457280nut.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(File.separator);
                c1457280nut.LIZ = StringBuilderCache.release(sb);
            }
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }
}
