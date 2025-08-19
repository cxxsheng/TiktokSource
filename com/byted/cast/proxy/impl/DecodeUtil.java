package com.byted.cast.proxy.impl;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.CastProxyMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class DecodeUtil {
    public static final Handler castProxyHandler;
    public static final HandlerThread decodeHandlerThread;
    public static boolean isNeedRemoveSps;
    public static long lastResizeFpsRecordTime;
    public static MediaCodec mediaCodec;
    public static int resizeFps;
    public static final List<Integer> resizeFpsList = new ArrayList(30);

    public static native byte[] decode(String str, byte[] bArr, boolean z);

    public static native byte[] decodeV2(String str, String str2, byte[] bArr, boolean z);

    public static native void ffmpegDecode(String str, String str2, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5);

    public static native int[] getDiscardEvent();

    public static void jniCallback() {
    }

    public static native void startDiscardFrame();

    public static native void stopDiscardFrame();

    public static native void stopFfmpegDecode();

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("castproxy");
        } catch (Throwable unused) {
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DecodeThread");
        decodeHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "DecodeUtil_<clinit>_castProxyHandler");
        castProxyHandler = transmitHandler;
    }

    public static void releaseMediaCodec() throws JSONException {
        try {
            MediaCodec mediaCodec2 = mediaCodec;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
                mediaCodec.release();
                mediaCodec = null;
            }
        } catch (Throwable th) {
            mediaCodec = null;
            CastProxyMonitor castProxyMonitor = CastProxyMonitor.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseMediaCodec error:");
            sb.append(th);
            castProxyMonitor.notifyMediaCodecEncodeError(24000021, StringBuilderCache.release(sb));
        }
    }

    public static void setNeedRemoveSps(boolean z) {
        isNeedRemoveSps = z;
    }

    public static void notifyEvent(String str) throws JSONException {
        Utils.getInstance().notifyJniEvent(str);
    }

    public static void notifyError(int i, String str) throws JSONException {
        Utils.getInstance().notifyJniError(i, str);
    }

    public static int writePacket(byte[] bArr, int i) throws InterruptedException {
        if (isNeedRemoveSps) {
            Utils.getInstance().produce(FLVConverter.removeVideoTags(bArr));
            return i;
        }
        Utils.getInstance().produce(bArr);
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r0
      0x002e: PHI (r0v5 int) = (r0v4 int), (r0v6 int) binds: [B:10:0x0028, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int initMediaCodec(int r10, int r11, int r12) throws org.json.JSONException {
        /*
            r9 = r12
            java.lang.String r1 = "video/avc"
            int r6 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r8 = r11
            r7 = r10
            releaseMediaCodec()     // Catch: java.lang.Throwable -> L72
            android.media.MediaCodec r0 = android.media.MediaCodec.createEncoderByType(r1)     // Catch: java.lang.Throwable -> L72
            com.byted.cast.proxy.impl.DecodeUtil.mediaCodec = r0     // Catch: java.lang.Throwable -> L72
            android.media.MediaFormat r5 = android.media.MediaFormat.createVideoFormat(r1, r7, r8)     // Catch: java.lang.Throwable -> L72
            r0 = 1080(0x438, float:1.513E-42)
            if (r8 < r0) goto L1e
            r1 = 4000000(0x3d0900, float:5.605194E-39)
            goto L21
        L1e:
            r1 = 2000000(0x1e8480, float:2.802597E-39)
        L21:
            if (r9 > 0) goto L26
            r9 = 30
            goto L2f
        L26:
            r0 = 22
            if (r9 <= r0) goto L2e
            r0 = 60
            if (r9 < r0) goto L2f
        L2e:
            r9 = r0
        L2f:
            java.lang.String r0 = "bitrate"
            r5.setInteger(r0, r1)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = "frame-rate"
            r5.setInteger(r0, r9)     // Catch: java.lang.Throwable -> L72
            r0 = 24
            r4 = 2
            r3 = 1
            if (r6 < r0) goto L4f
            java.lang.String r0 = "color-standard"
            r5.setInteger(r0, r3)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = "color-transfer"
            r0 = 3
            r5.setInteger(r1, r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = "color-range"
            r5.setInteger(r0, r4)     // Catch: java.lang.Throwable -> L72
        L4f:
            java.lang.String r1 = "color-format"
            r0 = 2135033992(0x7f420888, float:2.5791453E38)
            r5.setInteger(r1, r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = "i-frame-interval"
            r5.setInteger(r0, r4)     // Catch: java.lang.Throwable -> L72
            android.media.MediaCodec r0 = com.byted.cast.proxy.impl.DecodeUtil.mediaCodec     // Catch: java.lang.Throwable -> L72
            r0.configure(r5, r2, r2, r3)     // Catch: java.lang.Throwable -> L72
            android.media.MediaCodec r0 = com.byted.cast.proxy.impl.DecodeUtil.mediaCodec     // Catch: java.lang.Throwable -> L72
            r0.start()     // Catch: java.lang.Throwable -> L72
            com.byted.cast.proxy.CastProxyMonitor r6 = com.byted.cast.proxy.CastProxyMonitor.getInstance()     // Catch: java.lang.Throwable -> L72
            r10 = 1
            java.lang.String r11 = ""
            r6.notifyInitMediaCodecEvent(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L72
            r0 = 0
            return r0
        L72:
            r0 = move-exception
            com.byted.cast.proxy.impl.DecodeUtil.mediaCodec = r2
            com.byted.cast.proxy.CastProxyMonitor r6 = com.byted.cast.proxy.CastProxyMonitor.getInstance()
            r10 = 0
            java.lang.String r11 = java.lang.String.valueOf(r0)
            r6.notifyInitMediaCodecEvent(r7, r8, r9, r10, r11)
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.proxy.impl.DecodeUtil.initMediaCodec(int, int, int):int");
    }

    public static void writeYUVData(byte[] bArr, long j, long j2, int i) throws JSONException {
        boolean z;
        if (mediaCodec != null) {
            resizeFps++;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - lastResizeFpsRecordTime >= 1000) {
                List<Integer> list = resizeFpsList;
                list.add(Integer.valueOf(resizeFps));
                resizeFps = 0;
                lastResizeFpsRecordTime = jCurrentTimeMillis;
                if (list.size() >= 30) {
                    ArrayList<Integer> arrayList = new ArrayList<>(list.size());
                    arrayList.addAll(list);
                    list.clear();
                    CastProxyMonitor.getInstance().notifyResizeFpsEvent(arrayList);
                }
            }
            try {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer != null) {
                        inputBuffer.put(bArr, 0, bArr.length);
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j * 1000, 0);
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, -1L);
                        if (iDequeueOutputBuffer >= 0) {
                            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                            if (outputBuffer != null) {
                                byte[] bArr2 = new byte[bufferInfo.size];
                                outputBuffer.get(bArr2);
                                if ((bufferInfo.flags & 1) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Utils.getInstance().produce(FLVConverter.h264ToFLV(bArr2, j, j2, FLVConverter.isSpsOrPps(bArr2), z));
                            } else {
                                CastProxyMonitor.getInstance().notifyMediaCodecEncodeError(24000025, "outputBuffer is null.");
                            }
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            return;
                        }
                        CastProxyMonitor castProxyMonitor = CastProxyMonitor.getInstance();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("outputBufferIndex is ");
                        sb.append(iDequeueOutputBuffer);
                        castProxyMonitor.notifyMediaCodecEncodeError(24000026, StringBuilderCache.release(sb));
                        return;
                    }
                    CastProxyMonitor.getInstance().notifyMediaCodecEncodeError(24000023, "inputBuffer is null.");
                    return;
                }
                CastProxyMonitor castProxyMonitor2 = CastProxyMonitor.getInstance();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inputBufferIndex is ");
                sb2.append(iDequeueInputBuffer);
                castProxyMonitor2.notifyMediaCodecEncodeError(24000024, StringBuilderCache.release(sb2));
                return;
            } catch (Throwable th) {
                CastProxyMonitor castProxyMonitor3 = CastProxyMonitor.getInstance();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mediaCodec encode Exception: ");
                sb3.append(th);
                castProxyMonitor3.notifyMediaCodecEncodeError(24000027, StringBuilderCache.release(sb3));
                return;
            }
        }
        CastProxyMonitor.getInstance().notifyMediaCodecEncodeError(24000022, "mediaCodec is null or not support.");
    }
}
