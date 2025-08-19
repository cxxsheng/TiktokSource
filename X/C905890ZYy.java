package X;

import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905890ZYy implements C0ZVC {
    public ITTLivePlayer h;
    public final ConcurrentHashMap<Integer, C0ZYR> a = new ConcurrentHashMap<>();
    public final List<C0ZYR> b = new ArrayList();
    public final LinkedList<C0ZYR> c = new LinkedList<>();
    public final C0ZZ1 d = new C0ZZ1();
    public int e = -1;
    public final Object f = new Object();
    public final Object g = new Object();
    public final C905900ZYz i = new C0ZYR() { // from class: X.0ZYz
        public final String a = "AudioProcessorProxy$realAudioProcessor#";

        @Override // X.C0ZYR
        public final void LIZJ() {
            C905890ZYy c905890ZYy = this.b;
            synchronized (c905890ZYy.f) {
                if (c905890ZYy.a.size() > 0) {
                    Iterator<Map.Entry<Integer, C0ZYR>> it = c905890ZYy.a.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LIZJ();
                    }
                } else {
                    c905890ZYy.LIZ();
                }
                C0ZZ2.LIZIZ("realAudioProcessor::audioClose");
            }
        }

        @Override // X.C0ZYR
        public final void LJFF(int i) {
            C905890ZYy c905890ZYy = this.b;
            synchronized (c905890ZYy.f) {
                C0ZZ2.LIZIZ("realAudioProcessor::audioRelease");
                Iterator<C0ZYR> it = c905890ZYy.b.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(i);
                }
                c905890ZYy.LIZ();
            }
        }

        @Override // X.C0ZYR
        public final void LJ(ByteBuffer[] byteBufferArr, int i, long j) {
            ByteBuffer byteBufferAllocate;
            C905890ZYy c905890ZYy = this.b;
            synchronized (c905890ZYy.g) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(" audioProcess: samples: ");
                sb.append(i);
                sb.append(", timestamp: ");
                sb.append(j);
                C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
                for (Map.Entry<Integer, C0ZYR> entry : c905890ZYy.a.entrySet()) {
                    ByteBuffer[] byteBufferArr2 = null;
                    if (byteBufferArr != null) {
                        int length = byteBufferArr.length;
                        ByteBuffer[] byteBufferArr3 = new ByteBuffer[length];
                        for (int i2 = 0; i2 < length; i2++) {
                            ByteBuffer byteBuffer = byteBufferArr[i2];
                            if (byteBuffer == null) {
                                byteBufferAllocate = null;
                            } else {
                                byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
                                byteBuffer.rewind();
                                byteBufferAllocate.put(byteBuffer);
                                byteBuffer.rewind();
                                byteBufferAllocate.flip();
                            }
                            byteBufferArr3[i2] = byteBufferAllocate;
                        }
                        byteBufferArr2 = byteBufferArr3;
                    }
                    entry.getValue().LJ(byteBufferArr2, i, j);
                }
                C0ZZ2.LIZIZ("realAudioProcessor::audioProcess");
            }
        }

        @Override // X.C0ZYR
        public final void LIZLLL(int i, int i2, int i3, int i4) {
            C905890ZYy c905890ZYy = this.b;
            synchronized (c905890ZYy.f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(" audioOpen: samplerate: ");
                sb.append(i);
                sb.append(", channels: ");
                sb.append(i2);
                sb.append(", duration: ");
                sb.append(i3);
                sb.append(", format: ");
                sb.append(i4);
                C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
                C0ZZ1 c0zz1 = c905890ZYy.d;
                c0zz1.LIZ = i;
                c0zz1.LIZIZ = i2;
                c0zz1.LIZJ = i3;
                c0zz1.LIZLLL = i4;
                c0zz1.LJ = true;
                int i5 = c905890ZYy.e + 1;
                c905890ZYy.e = i5;
                if (i5 != 0) {
                    if (i5 > 0) {
                        Iterator<Map.Entry<Integer, C0ZYR>> it = c905890ZYy.a.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().LIZLLL(i, i2, i3, i4);
                        }
                    }
                } else {
                    while (c905890ZYy.c.size() > 0) {
                        C0ZYR c0zyrPoll = c905890ZYy.c.poll();
                        if (c0zyrPoll != null) {
                            c0zyrPoll.LIZLLL(i, i2, i3, i4);
                        }
                    }
                }
                C0ZZ2.LIZIZ("realAudioProcessor::audioOpen: audioOpenVersion: " + c905890ZYy.e);
            }
        }
    };

    public final void LIZ() {
        ((ArrayList) this.b).clear();
        this.a.clear();
        this.c.clear();
        C0ZZ1 c0zz1 = this.d;
        c0zz1.LIZ = -1;
        c0zz1.LIZIZ = -1;
        c0zz1.LIZJ = -1;
        c0zz1.LIZLLL = -1;
        c0zz1.LJ = false;
        this.e = -1;
    }

    @Override // X.C0ZVC
    public final void setAudioProcessor(C0ZYR audioProcessorWrapper, boolean z) {
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
        if (this.h == null) {
            return;
        }
        this.a.put(Integer.valueOf(audioProcessorWrapper.hashCode()), audioProcessorWrapper);
        ((ArrayList) this.b).add(audioProcessorWrapper);
        if (this.a.size() == 1) {
            ITTLivePlayer iTTLivePlayer2 = this.h;
            if (iTTLivePlayer2 != null) {
                iTTLivePlayer2.i0(this.i, z);
            }
        } else if (this.a.size() > 1 && z && (iTTLivePlayer = this.h) != null) {
            iTTLivePlayer.T();
        }
        C0ZZ1 c0zz1 = this.d;
        if (c0zz1.LJ) {
            audioProcessorWrapper.LIZLLL(c0zz1.LIZ, c0zz1.LIZIZ, c0zz1.LIZJ, c0zz1.LIZLLL);
        } else {
            this.c.offer(audioProcessorWrapper);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioProcessorProxy::setAudioProcessor: activeProcessorMap.size: ");
        sb.append(this.a.size());
        sb.append("audioOpenInfo.isInit: ");
        sb.append(this.d.LJ);
        C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.C0ZVC
    public final void unbindAudioProcessor(C0ZYR audioProcessorWrapper, boolean z) {
        boolean z2;
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
        if (this.h == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioProcessorProxy::unbindAudioProcessor: activeProcessorMap.size: ");
        sb.append(this.a.size());
        sb.append("processorIsValid: ");
        if (this.a.get(Integer.valueOf(audioProcessorWrapper.hashCode())) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
        if (this.a.size() != 0 && this.a.get(Integer.valueOf(audioProcessorWrapper.hashCode())) != null) {
            audioProcessorWrapper.LIZJ();
            this.a.remove(Integer.valueOf(audioProcessorWrapper.hashCode()));
            if (this.a.size() == 0) {
                ITTLivePlayer iTTLivePlayer2 = this.h;
                if (iTTLivePlayer2 != null) {
                    iTTLivePlayer2.unbindAudioProcessor();
                    return;
                }
                return;
            }
            if (this.a.size() <= 0 || !z || (iTTLivePlayer = this.h) == null) {
                return;
            }
            iTTLivePlayer.N();
        }
    }
}
