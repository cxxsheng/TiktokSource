package X;

import android.content.Context;
import android.media.MediaCodec;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0weC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792890weC extends TransmitThread implements InterfaceC1792930weG {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public CallbackRunnable _d_p;
    public final InterfaceC1960607fN u;
    public Context w;
    public int z;
    public final AtomicBoolean v = new AtomicBoolean(false);
    public final CopyOnWriteArrayList<C644620PAb> x = new CopyOnWriteArrayList<>();
    public String y = "";
    public String G = "";

    @Override // X.InterfaceC1792930weG
    public final void LIZIZ(int i) {
    }

    @Override // X.InterfaceC1792930weG
    public final void LIZJ(int i) {
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() throws MediaCodec.CryptoException {
        AtomicBoolean atomicBoolean;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init 是否可以init音频数据:");
        sb.append(!this.v.get());
        ALogger.d("VSAudioDataPushThread", StringBuilderCache.release(sb));
        while (!this.v.get()) {
            try {
                C1792900weD.LIZIZ = this.w;
                C1792900weD.LIZLLL = this;
                C1792900weD.LIZIZ(this.A, this.B, this.C, this.D, this.E);
                this.v.set(true);
                ALogger.d("VSAudioDataPushThread", "初始化成功");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.rec1.vsa", "com_bytedance_android_livesdk_chatroom_ui_record_recorder_VSAudioDataPushThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startRecord Fail:");
                sb2.append(e.getMessage());
                ALogger.d("VSAudioDataPushThread", StringBuilderCache.release(sb2));
                this.v.set(false);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("push 是否可以push音频数据:");
        sb3.append(C1792960weJ.LJFF.get());
        ALogger.d("VSAudioDataPushThread", StringBuilderCache.release(sb3));
        while (true) {
            atomicBoolean = C1792960weJ.LJFF;
            if (!atomicBoolean.get()) {
                break;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("push 是否有可push的音频数据:");
            sb4.append(!CollectionUtils.isEmpty(this.x));
            ALogger.d("VSAudioDataPushThread", StringBuilderCache.release(sb4));
            while (!CollectionUtils.isEmpty(this.x)) {
                try {
                    C644620PAb c644620PAb = (C644620PAb) CollectionsKt___CollectionsKt.first((List) this.x);
                    if (c644620PAb != null) {
                        byte[] bArr = c644620PAb.LIZ;
                        int i = c644620PAb.LIZIZ;
                        int i2 = this.D;
                        int i3 = this.E;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("pushAudioFrame samples:");
                        sb5.append(i);
                        sb5.append(" channel:");
                        sb5.append(i2);
                        sb5.append(" audioFormat:");
                        sb5.append(i3);
                        ALogger.d("QuickInsideRecordManager", StringBuilderCache.release(sb5));
                        if (bArr != null) {
                            int i4 = i * i2 * (i3 / 8);
                            C1792910weE c1792910weE = C1792900weD.LIZ;
                            if (c1792910weE != null && c1792910weE.LIZJ != null && !C1792960weJ.LIZLLL.get() && !C1792960weJ.LJ.get()) {
                                try {
                                    int iDequeueInputBuffer = c1792910weE.LIZJ.dequeueInputBuffer(0L);
                                    if (iDequeueInputBuffer < 0) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("return  buffIndex 为:");
                                        sb6.append(iDequeueInputBuffer);
                                        ALogger.d("MediaEncodeManager", StringBuilderCache.release(sb6));
                                    } else {
                                        ByteBuffer inputBuffer = c1792910weE.LIZJ.getInputBuffer(iDequeueInputBuffer);
                                        if (inputBuffer != null) {
                                            inputBuffer.clear();
                                            inputBuffer.put(bArr);
                                            try {
                                                try {
                                                    try {
                                                        c1792910weE.LJIIJ += (long) (((i4 * 1.0d) / ((c1792910weE.LJII * c1792910weE.LJIIIIZZ) * (c1792910weE.LJIIIZ / 8))) * 1000000.0d);
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append("pcm一帧时间戳 = ");
                                                        sb7.append(c1792910weE.LJIIJ / 1000000.0f);
                                                        ALogger.d("MediaEncodeManager", StringBuilderCache.release(sb7));
                                                        c1792910weE.LIZJ.queueInputBuffer(iDequeueInputBuffer, 0, i4, c1792910weE.LJIIJ, 0);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.rec1.med7", "sepcso", "java/lang/Exception", ProfileManager.VERSION);
                                                        StringBuilder sb8 = StringBuilderCache.get();
                                                        sb8.append("setPcmSource: MediaCodec对象已释放 msg:");
                                                        sb8.append(e.getMessage());
                                                        ALogger.d("MediaEncodeManager", StringBuilderCache.release(sb8));
                                                        ALogger.d("VSAudioDataPushThread", "pushFrame");
                                                        this.x.remove(0);
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                            }
                        }
                        ALogger.d("VSAudioDataPushThread", "pushFrame");
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.li.ch.ui.rec.rec1.vsa", "com_bytedance_android_livesdk_chatroom_ui_record_recorder_VSAudioDataPushThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                }
                try {
                    this.x.remove(0);
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.a.li.ch.ui.rec.rec1.vsa", "com_bytedance_android_livesdk_chatroom_ui_record_recorder_VSAudioDataPushThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        ALogger.d("VSAudioDataPushThread", "stop pushFrame");
        atomicBoolean.set(false);
        ALogger.i("QuickInsideRecordManager", "stopRecord");
        C1792910weE c1792910weE2 = C1792900weD.LIZ;
        if (c1792910weE2 != null) {
            c1792910weE2.LIZ();
        }
        this.y = C1792900weD.LIZJ;
        ALogger.i("QuickInsideRecordManager", "releaseRecorder");
        C1792900weD.LIZJ = "";
    }

    public C1792890weC(InterfaceC1960607fN interfaceC1960607fN) {
        this.u = interfaceC1960607fN;
    }

    @Override // X.InterfaceC1792930weG
    public final void LIZ(int i, String str, String str2) {
        this.z++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processFinish threadFinishNum:");
        sb.append(this.z);
        ALogger.i("VSAudioDataPushThread", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2) || i > 0) {
            this.G = str2;
            this.F = i;
        }
        if (this.z == 2) {
            InterfaceC1960607fN interfaceC1960607fN = this.u;
            if (interfaceC1960607fN != null) {
                interfaceC1960607fN.LIZIZ(this.F, this.y, this.G);
            }
            this.G = "";
            this.F = 0;
        }
    }
}
