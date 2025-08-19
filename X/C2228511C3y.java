package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.network.upload.BdpUploadCallback;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228511C3y {
    public final int LIZ;
    public final Context LIZIZ;
    public final BdpUploadRequest LIZJ;
    public final BdpUploadCallback LIZLLL;
    public final long LJ;
    public final AtomicInteger LJFF;
    public IBdpNetCall LJI;
    public long LJII;

    public final BdpNetResponse LIZ() {
        BdpUploadCallback bdpUploadCallback;
        BdpUploadCallback bdpUploadCallback2 = this.LIZLLL;
        if (bdpUploadCallback2 != null) {
            bdpUploadCallback2.onStart(this.LIZ);
        }
        if (!this.LJFF.compareAndSet(1, 2)) {
            return LIZIZ(-201, "task is finished");
        }
        if (this.LIZJ.getMaxLength() > 0 && this.LIZJ.getBody().length() > this.LIZJ.getMaxLength()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request body exceed max size ");
            sb.append(this.LIZJ.getMaxLength());
            return LIZIZ(-202, StringBuilderCache.release(sb));
        }
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(this.LIZIZ);
        final BdpUploadRequest bdpUploadRequest = this.LIZJ;
        BdpRequestBody bdpRequestBody = new BdpRequestBody() { // from class: X.12kY
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
            public final String contentType() {
                return bdpUploadRequest.getBody().contentType();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
            public final String fileName() {
                return bdpUploadRequest.getBody().fileName();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
            public final long length() {
                return bdpUploadRequest.getBody().length();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
            public final String md5() {
                return bdpUploadRequest.getBody().md5();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
            public final void writeTo(final OutputStream output) {
                Intrinsics.checkNotNullParameter(output, "output");
                BdpRequestBody body = bdpUploadRequest.getBody();
                final C2228511C3y c2228511C3y = this;
                body.writeTo(new OutputStream(c2228511C3y, output) { // from class: X.1C3z
                    public final OutputStream a;
                    public long b;
                    public final /* synthetic */ C2228511C3y c;

                    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws IOException {
                        this.a.close();
                    }

                    @Override // java.io.OutputStream, java.io.Flushable
                    public final void flush() throws IOException {
                        this.a.flush();
                    }

                    @Override // java.io.OutputStream
                    public final void write(int i) throws IOException {
                        this.a.write(i);
                        final C2228511C3y c2228511C3y2 = this.c;
                        final BdpUploadCallback bdpUploadCallback3 = c2228511C3y2.LIZLLL;
                        if (bdpUploadCallback3 != null) {
                            final long j = this.b + 1;
                            this.b = j;
                            c2228511C3y2.getClass();
                            if (j == c2228511C3y2.LJ) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C41
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        BdpUploadCallback bdpUploadCallback4 = bdpUploadCallback3;
                                        C2228511C3y c2228511C3y3 = c2228511C3y2;
                                        bdpUploadCallback4.onProgress(c2228511C3y3.LIZ, j, c2228511C3y3.LJ);
                                    }
                                });
                            } else {
                                if (c2228511C3y2.LJFF.get() != 2 || System.currentTimeMillis() - c2228511C3y2.LJII < 100) {
                                    return;
                                }
                                c2228511C3y2.LJII = System.currentTimeMillis();
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C40
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (c2228511C3y2.LJFF.get() == 2) {
                                            BdpUploadCallback bdpUploadCallback4 = bdpUploadCallback3;
                                            C2228511C3y c2228511C3y3 = c2228511C3y2;
                                            bdpUploadCallback4.onProgress(c2228511C3y3.LIZ, j, c2228511C3y3.LJ);
                                        }
                                    }
                                });
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(output, "output");
                        this.a = output;
                    }
                });
            }
        };
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpUploadRequest.getAppContext(), bdpUploadRequest.getUrl(), bdpUploadRequest.getFrom());
        builder.requestLibType(bdpUploadRequest.getRequestLibType());
        builder.addBdpCommonParams(bdpUploadRequest.getAddBdpCommonParams());
        builder.addHostCommonParams(bdpUploadRequest.getAddHostCommonParams());
        builder.addHostSecurityParams(bdpUploadRequest.getAddHostSecurityParams());
        builder.connectTimeOut(bdpUploadRequest.getTimeout());
        builder.readTimeOut(bdpUploadRequest.getTimeout());
        builder.writeTimeOut(bdpUploadRequest.getTimeout());
        builder.setHeaders(bdpUploadRequest.getHeaders());
        builder.method(bdpUploadRequest.getMethod(), bdpRequestBody);
        builder.enableHttp2(bdpUploadRequest.getEnableHttp2());
        builder.reportMonitor(false);
        builder.cacheControl(null);
        builder.responseStreaming(false);
        IBdpNetCall iBdpNetCallNewCall = bdpNetworkManagerWith.newCall(builder.build());
        this.LJI = iBdpNetCallNewCall;
        BdpNetResponse bdpNetResponseExecute = iBdpNetCallNewCall.execute();
        if (this.LJFF.compareAndSet(2, 3)) {
            BdpUploadCallback bdpUploadCallback3 = this.LIZLLL;
            if (bdpUploadCallback3 != null) {
                bdpUploadCallback3.onFinish(this.LIZ, this.LIZJ, bdpNetResponseExecute);
            }
        } else if (this.LJFF.get() == 4 && (bdpUploadCallback = this.LIZLLL) != null) {
            bdpUploadCallback.onCancel(this.LIZ, this.LIZJ);
        }
        BdpNetworkEventHelper.INSTANCE.mpUploadMonitor(this.LIZJ, bdpNetResponseExecute, this.LJFF.get());
        return bdpNetResponseExecute;
    }

    public final BdpNetResponse LIZIZ(int i, String str) {
        BdpUploadCallback bdpUploadCallback;
        BdpNetResponse bdpNetResponse = new BdpNetResponse(i, str, this.LIZJ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, new Exception(str), this.LIZJ.getRequestLibType(), new BdpNetworkMetric(), MapsKt__MapsKt.emptyMap());
        if (this.LJFF.compareAndSet(2, 3)) {
            BdpUploadCallback bdpUploadCallback2 = this.LIZLLL;
            if (bdpUploadCallback2 != null) {
                bdpUploadCallback2.onFinish(this.LIZ, this.LIZJ, bdpNetResponse);
            }
        } else if (this.LJFF.get() == 4 && (bdpUploadCallback = this.LIZLLL) != null) {
            bdpUploadCallback.onCancel(this.LIZ, this.LIZJ);
        }
        BdpNetworkEventHelper.INSTANCE.mpUploadMonitor(this.LIZJ, bdpNetResponse, this.LJFF.get());
        return bdpNetResponse;
    }

    public C2228511C3y(int i, Context context, BdpUploadRequest uploadRequest, BdpUploadCallback bdpUploadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uploadRequest, "uploadRequest");
        this.LIZ = i;
        this.LIZIZ = context;
        this.LIZJ = uploadRequest;
        this.LIZLLL = bdpUploadCallback;
        this.LJ = uploadRequest.getBody().length();
        this.LJFF = new AtomicInteger(1);
    }
}
