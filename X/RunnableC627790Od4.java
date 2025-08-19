package X;

import android.media.AudioRecord;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ByteBufferUtils;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Od4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC627790Od4 implements Runnable {
    public CallbackRunnable _d_p;
    public final AudioRecord a;
    public final SafeHandlerThread b;
    public volatile boolean c;
    public final ByteBuffer d;
    public final int e;
    public final int f;
    public int g;
    public final int h;
    public final Deque<ByteBuffer> i;
    public InterfaceC627460OcX j;
    public int k;

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        int i;
        int i2;
        InterfaceC627460OcX interfaceC627460OcX;
        String strStringPlus;
        Process.setThreadPriority(-19);
        long jNanoTime = TimeUtils.nanoTime() / 1000;
        while (this.c) {
            try {
                AudioRecord audioRecord = this.a;
                ByteBuffer byteBuffer = this.d;
                i = audioRecord.read(byteBuffer, byteBuffer.capacity());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.nodes.scr1.IESAudioInnerRecordThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                i = -3;
            }
            if (i == this.d.capacity()) {
                ByteBuffer byteBuffer2 = this.d;
                int iCapacity = byteBuffer2.capacity();
                int i3 = 0;
                while (true) {
                    if (i3 < iCapacity) {
                        if (byteBuffer2.get(i3) != 0) {
                            i2 = 0;
                            break;
                        }
                        i3++;
                    } else {
                        i2 = this.k + 10;
                        break;
                    }
                }
                this.k = i2;
                if (i2 > 5000 && (interfaceC627460OcX = this.j) != null) {
                    Intrinsics.checkNotNull(interfaceC627460OcX);
                    interfaceC627460OcX.onAudioDataIsSilence();
                    this.k = 0;
                }
                InterfaceC627460OcX interfaceC627460OcX2 = this.j;
                Deque<ByteBuffer> deque = this.i;
                if (this.h > 0 && deque != null) {
                    ByteBuffer byteBufferClone = ByteBufferUtils.clone(this.d);
                    int i4 = this.g;
                    this.g = i4 + 1;
                    if (i4 < this.h) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.d.capacity());
                        while (byteBufferAllocate.hasRemaining()) {
                            byteBufferAllocate.put((byte) 0);
                        }
                        byteBufferAllocate.flip();
                        ((LinkedList) deque).addFirst(byteBufferAllocate);
                    }
                    LinkedList linkedList = (LinkedList) deque;
                    linkedList.addLast(byteBufferClone);
                    this.d.rewind();
                    this.d.put((ByteBuffer) linkedList.poll());
                }
                if (interfaceC627460OcX2 != null) {
                    ByteBuffer byteBuffer3 = this.d;
                    int i5 = this.f;
                    interfaceC627460OcX2.onData(byteBuffer3, i5 / 100, i5, this.e, jNanoTime);
                }
                jNanoTime += 10000;
            } else {
                AVLog.e("AudioRecordThread", "AudioRecord.read failed: " + i);
                if (i == -3) {
                    this.c = false;
                    AVLog.e("AudioRecordThread", "AudioRecord read error, invalid operation");
                    InterfaceC627460OcX interfaceC627460OcX3 = this.j;
                    if (interfaceC627460OcX3 != null) {
                        interfaceC627460OcX3.onError(-302, new Exception("AudioRecord read error, invalid operation"));
                    }
                }
                AudioRecord audioRecord2 = this.a;
                if (audioRecord2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AudioRecord read error (");
                    sb.append(i);
                    sb.append(") stat ");
                    String strRelease = StringBuilderCache.release(sb);
                    try {
                        strStringPlus = Intrinsics.stringPlus(strRelease, Integer.valueOf(audioRecord2.getState()));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ieslivestreamsdk.nodes.scr1.IESAudioInnerRecordThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        strStringPlus = Intrinsics.stringPlus(strRelease, "unknown");
                    }
                    AVLog.logToIODevice2(4, "AudioRecordThread", strStringPlus, (Throwable) null, 49, 10000);
                }
            }
        }
    }

    public RunnableC627790Od4(AudioRecord audioRecord) {
        Intrinsics.checkNotNullParameter(audioRecord, "audioRecord");
        this.c = true;
        this.i = new LinkedList();
        this.h = 0;
        int channelCount = audioRecord.getChannelCount();
        this.e = channelCount;
        int sampleRate = audioRecord.getSampleRate();
        this.f = sampleRate;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(channelCount * 2 * (sampleRate / 100));
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "ByteBuffer.allocateDirec…rFrame * framesPerBuffer)");
        this.d = byteBufferAllocateDirect;
        if (byteBufferAllocateDirect.hasArray()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("byteBuffer.capacity: ");
            sb.append(byteBufferAllocateDirect.capacity());
            sb.append(" mScreenAudioCaptureDelayMicPackage :");
            sb.append(0);
            AVLog.d("AudioRecordThread", StringBuilderCache.release(sb));
            this.a = audioRecord;
            SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSAudioRecordJavaThread");
            Intrinsics.checkNotNullExpressionValue(safeHandlerThreadLockThread, "SafeHandlerThreadPoolExe…LSAudioRecordJavaThread\")");
            this.b = safeHandlerThreadLockThread;
            ThreadMethodProxy.start(safeHandlerThreadLockThread);
            return;
        }
        AVLog.logKibana(6, "AudioRecordThread", "ByteBuffer does not have backing array.", null);
        throw new IllegalStateException("ByteBuffer does not have backing array.");
    }
}
