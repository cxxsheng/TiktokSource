package com.bytedance.android.gamecp.download.addownload.compliance;

import X.C11WU;
import X.C19583411cr;
import X.InterfaceC19583111co;
import X.InterfaceC19583511cs;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.BitmapCache;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.download.utils.Chain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BitmapCache extends LruCache<Long, Bitmap> {
    public final Map<Long, SoftReference<InterfaceC19583111co>> callbackMap;

    public static BitmapCache getInstance() {
        return C19583411cr.LIZ;
    }

    public BitmapCache() {
        super(8, 8);
        this.callbackMap = new HashMap();
    }

    public static ByteArrayOutputStream cloneInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i > -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream;
            }
        }
    }

    public void setCallback(long j, InterfaceC19583111co interfaceC19583111co) {
        if (get(Long.valueOf(j)) != null) {
            interfaceC19583111co.loadFinish(get(Long.valueOf(j)));
        } else {
            this.callbackMap.put(Long.valueOf(j), new SoftReference<>(interfaceC19583111co));
        }
    }

    public static int getFitInSampleSize(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 <= i && options.outHeight <= i2) {
            return 1;
        }
        return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
    }

    public void loadBitmap(final long j, final long j2, final String str) throws JSONException {
        if (get(Long.valueOf(j)) != null) {
            SoftReference<InterfaceC19583111co> softReferenceRemove = this.callbackMap.remove(Long.valueOf(j));
            if (softReferenceRemove != null && softReferenceRemove.get() != null) {
                softReferenceRemove.get().loadFinish(get(Long.valueOf(j)));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C11WU.LIZJ(108, j2);
            return;
        }
        Chain<?, P> chain = new Chain<>(2, new InterfaceC19583511cs<Object, Object>() { // from class: X.11cq
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable[]] */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable[]] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable[]] */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v4 */
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
            @Override // X.InterfaceC19583511cs
            public final Object run(Object obj) throws Throwable {
                InputStream inputStream;
                ByteArrayOutputStream byteArrayOutputStreamCloneInputStream;
                int i;
                Object obj2;
                int byteCount;
                ?? byteArrayInputStream = 3;
                ?? byteArrayInputStream2 = 2;
                Object obj3 = null;
                try {
                    try {
                        IDownloadHttpConnection iDownloadHttpConnectionDownloadWithConnection = DownloadComponentManager.downloadWithConnection(true, 0, str, null);
                        if (iDownloadHttpConnectionDownloadWithConnection == null) {
                            DownloadUtils.safeClose(null, null, null, null);
                            return null;
                        }
                        inputStream = iDownloadHttpConnectionDownloadWithConnection.getInputStream();
                        try {
                            byteArrayOutputStreamCloneInputStream = BitmapCache.cloneInputStream(inputStream);
                            try {
                                byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                            } catch (Exception e) {
                                e = e;
                                byteArrayInputStream2 = 0;
                                byteArrayInputStream = 0;
                                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C1303280juV.LIZ.monitorException(true, true, e, "BitmapCache loadBitmap");
                                DownloadUtils.safeClose((Closeable[]) new Closeable[]{inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream2, byteArrayInputStream});
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                byteArrayInputStream2 = 0;
                                i = 4;
                                obj2 = byteArrayInputStream2;
                                ?? r1 = new Closeable[i];
                                r1[0] = inputStream;
                                r1[1] = byteArrayOutputStreamCloneInputStream;
                                r1[2] = obj2;
                                r1[3] = obj3;
                                DownloadUtils.safeClose((Closeable[]) r1);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            byteArrayOutputStreamCloneInputStream = null;
                            byteArrayInputStream2 = 0;
                            byteArrayInputStream = 0;
                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C1303280juV.LIZ.monitorException(true, true, e, "BitmapCache loadBitmap");
                            DownloadUtils.safeClose((Closeable[]) new Closeable[]{inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream2, byteArrayInputStream});
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStreamCloneInputStream = null;
                            byteArrayInputStream2 = 0;
                            i = 4;
                            obj2 = byteArrayInputStream2;
                            ?? r12 = new Closeable[i];
                            r12[0] = inputStream;
                            r12[1] = byteArrayOutputStreamCloneInputStream;
                            r12[2] = obj2;
                            r12[3] = obj3;
                            DownloadUtils.safeClose((Closeable[]) r12);
                            throw th;
                        }
                        try {
                            byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                            try {
                                try {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream2, null, options);
                                    int i2 = options.outWidth;
                                    int i3 = options.outHeight;
                                    int i4 = (int) ((60.0f * C11XO.LIZ().getResources().getDisplayMetrics().density) + 0.5f);
                                    options.inSampleSize = BitmapCache.getFitInSampleSize(i4, i4, options);
                                    options.inJustDecodeBounds = false;
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options);
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.putOpt("ttdownloader_type", "load_bitmap");
                                        jSONObject.putOpt("bm_original_w", Integer.valueOf(i2));
                                        jSONObject.putOpt("bm_original_h", Integer.valueOf(i3));
                                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                                            byteCount = -1;
                                        } else {
                                            byteCount = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getByteCount();
                                        }
                                        jSONObject.putOpt("bm_bytes", Integer.valueOf(byteCount));
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.a.g.do.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    }
                                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                                    long j3 = j2;
                                    adEventHandler.getClass();
                                    C11XA c11xaLJFF = C11MF.LIZ.LJFF(j3);
                                    if (c11xaLJFF != null) {
                                        AdEventHandler.LJIILJJIL(0, c11xaLJFF, "ttd_pref_monitor", jSONObject);
                                    }
                                    this.LIZLLL.put(Long.valueOf(j), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                                    DownloadUtils.safeClose((Closeable[]) new Closeable[]{inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream2, byteArrayInputStream});
                                    return null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj3 = byteArrayInputStream;
                                    i = 4;
                                    obj2 = byteArrayInputStream2;
                                    ?? r122 = new Closeable[i];
                                    r122[0] = inputStream;
                                    r122[1] = byteArrayOutputStreamCloneInputStream;
                                    r122[2] = obj2;
                                    r122[3] = obj3;
                                    DownloadUtils.safeClose((Closeable[]) r122);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C1303280juV.LIZ.monitorException(true, true, e, "BitmapCache loadBitmap");
                                DownloadUtils.safeClose((Closeable[]) new Closeable[]{inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream2, byteArrayInputStream});
                                return null;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            byteArrayInputStream = 0;
                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C1303280juV.LIZ.monitorException(true, true, e, "BitmapCache loadBitmap");
                            DownloadUtils.safeClose((Closeable[]) new Closeable[]{inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream2, byteArrayInputStream});
                            return null;
                        } catch (Throwable th4) {
                            th = th4;
                            i = 4;
                            obj2 = byteArrayInputStream2;
                            ?? r1222 = new Closeable[i];
                            r1222[0] = inputStream;
                            r1222[1] = byteArrayOutputStreamCloneInputStream;
                            r1222[2] = obj2;
                            r1222[3] = obj3;
                            DownloadUtils.safeClose((Closeable[]) r1222);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    inputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                }
            }
        });
        Chain<R, ?> chain2 = new Chain<>(0, new InterfaceC19583511cs<Object, Object>() { // from class: X.11cp
            @Override // X.InterfaceC19583511cs
            public final Object run(Object obj) {
                SoftReference<InterfaceC19583111co> softReferenceRemove2 = this.LIZIZ.callbackMap.remove(Long.valueOf(j));
                if (softReferenceRemove2 != null && softReferenceRemove2.get() != null) {
                    softReferenceRemove2.get().loadFinish(this.LIZIZ.get(Long.valueOf(j)));
                    return null;
                }
                return null;
            }
        });
        chain.f = chain2;
        chain2.e = chain;
        chain2.LIZ();
    }
}
