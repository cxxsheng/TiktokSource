package X;

import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import com.benchmark.mediacodec.TEMediaCodecEncoder;
import com.benchmark.presenter.HWEncodeManager;
import com.benchmark.settings.HWEncoderStrategyWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0wVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787300wVB extends TEMediaCodecEncoder {
    public final LinkedBlockingQueue<Integer> LJIJI = new LinkedBlockingQueue<>();

    @Override // com.benchmark.mediacodec.TEMediaCodecEncoder
    public final void LJIIIIZZ() {
        LJII();
        this.LJIJI.clear();
    }

    @Override // com.benchmark.mediacodec.TEMediaCodecEncoder
    public final void LIZ() {
        MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: X.0wV8
            @Override // android.media.MediaCodec.Callback
            public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError: ");
                sb.append(codecException.getMessage());
                StringBuilderCache.release(sb);
                C1784050wPw.LIZIZ("BXMediaCodecAsyncEncoder");
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOutputFormatChanged: ");
                sb.append(mediaFormat.toString());
                StringBuilderCache.release(sb);
                C1784050wPw.LIZJ("BXMediaCodecAsyncEncoder");
                this.LIZ.LIZJ = mediaFormat;
            }

            @Override // android.media.MediaCodec.Callback
            public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInputBufferAvailable: index = ");
                sb.append(i);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZ("BXMediaCodecAsyncEncoder");
                if (!this.LIZ.LIZ.useSurfaceInput()) {
                    this.LIZ.LJIJI.offer(Integer.valueOf(i));
                }
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
                boolean z;
                byte[] bArr;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOutputBufferAvailable: index = ");
                sb.append(i);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZ("BXMediaCodecAsyncEncoder");
                C1787300wVB c1787300wVB = this.LIZ;
                if (c1787300wVB.LJIIZILJ != TEMediaCodecEncoder.EncoderStatus.STARTED) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the mediaCodec status is not started ,the status is ");
                    sb2.append(c1787300wVB.LJIIZILJ);
                    StringBuilderCache.release(sb2);
                    C1784050wPw.LJ("BXMediaCodecEncoder");
                    return;
                }
                boolean z2 = false;
                if ((bufferInfo.flags & 2) != 0) {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i);
                    outputBuffer.get(4);
                    c1787300wVB.LJIJ = new byte[bufferInfo.size];
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    outputBuffer.get(c1787300wVB.LJIJ);
                    c1787300wVB.LJIIJ = c1787300wVB.LJIJ[5];
                    mediaCodec.releaseOutputBuffer(i, false);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("output frame index: ");
                sb3.append(c1787300wVB.LJIIIIZZ);
                StringBuilderCache.release(sb3);
                C1784050wPw.LIZJ("BXMediaCodecEncoder");
                int i2 = c1787300wVB.LJIIIIZZ + 1;
                c1787300wVB.LJIIIIZZ = i2;
                if (i2 == 1) {
                    c1787300wVB.LJIIL = System.currentTimeMillis() - c1787300wVB.LJIILIIL;
                }
                C1787310wVC c1787310wVC = new C1787310wVC();
                ByteBuffer outputBuffer2 = mediaCodec.getOutputBuffer(i);
                outputBuffer2.position(bufferInfo.offset);
                outputBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                int i3 = bufferInfo.size;
                if (i3 > 0) {
                    byte[] bArr2 = new byte[i3];
                    c1787310wVC.LIZIZ = bArr2;
                    outputBuffer2.get(bArr2);
                } else if ((bufferInfo.flags & 4) == 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("frame.mBufferInfo.size <= 0. size:");
                    sb4.append(bufferInfo.size);
                    StringBuilderCache.release(sb4);
                    C1784050wPw.LIZIZ("BXMediaCodecEncoder");
                }
                mediaCodec.releaseOutputBuffer(i, false);
                if ((bufferInfo.flags & 1) != 0) {
                    z = true;
                    byte[] bArr3 = c1787300wVB.LJIJ;
                    if (bArr3 != null && (bArr = c1787310wVC.LIZIZ) != null && bArr.length > bArr3.length + 4 && bArr[4] == bArr3[4] && (bArr[bArr3.length + 4] & 31) == 5) {
                        int length = bArr.length - bArr3.length;
                        byte[] bArr4 = new byte[length];
                        System.arraycopy(bArr, bArr3.length, bArr4, 0, length);
                        c1787310wVC.LIZIZ = bArr4;
                    }
                } else {
                    z = false;
                }
                Long lPoll = c1787300wVB.LJIILLIIL.poll();
                if (lPoll == null) {
                    C1784050wPw.LIZIZ("BXMediaCodecEncoder");
                    return;
                }
                if ((bufferInfo.flags & 4) != 0) {
                    z2 = true;
                    c1787310wVC.LIZLLL = lPoll.longValue();
                } else {
                    c1787310wVC.LIZLLL = bufferInfo.presentationTimeUs;
                }
                c1787310wVC.LJ = lPoll.longValue();
                c1787310wVC.LJI = z2;
                c1787310wVC.LJFF = z;
                InterfaceC1787360wVH interfaceC1787360wVH = c1787300wVB.LJ;
                if (interfaceC1787360wVH == null) {
                    return;
                }
                C1787330wVE c1787330wVE = (C1787330wVE) interfaceC1787360wVH;
                c1787330wVE.LIZJ.c.mOutputFrames.offer(c1787310wVC);
                HWEncodeManager hWEncodeManager = c1787330wVE.LIZJ.c;
                HWEncoderStrategyWrapper hWEncoderStrategyWrapper = hWEncodeManager.mStrategy;
                if (hWEncoderStrategyWrapper == null) {
                    return;
                }
                if (c1787310wVC.LJI) {
                    hWEncoderStrategyWrapper.update(c1787310wVC, null, hWEncodeManager.mFrameRate);
                    return;
                }
                C1787310wVC c1787310wVCRemove = hWEncodeManager.mInputFrames.remove(Long.valueOf(c1787310wVC.LIZLLL));
                if (c1787310wVCRemove == null) {
                    return;
                }
                HWEncodeManager hWEncodeManager2 = c1787330wVE.LIZJ.c;
                hWEncodeManager2.mStrategy.update(c1787310wVC, c1787310wVCRemove, hWEncodeManager2.mFrameRate);
            }
        };
        if (Build.VERSION.SDK_INT > 23) {
            this.LIZIZ.setCallback(callback, this.LJI);
        } else {
            this.LIZIZ.setCallback(callback);
        }
    }

    @Override // com.benchmark.mediacodec.TEMediaCodecEncoder
    public final int LIZJ(C1787310wVC c1787310wVC) throws MediaCodec.CryptoException {
        byte[] bArr;
        Image inputImage;
        if (this.LJIJI.isEmpty()) {
            return -605;
        }
        int iIntValue = this.LJIJI.poll().intValue();
        if (this.LJIIZILJ != TEMediaCodecEncoder.EncoderStatus.STARTED) {
            return -607;
        }
        if (c1787310wVC.LIZ()) {
            if (this.LIZ.getInputColorFormat() == 2135033992 && (inputImage = this.LIZIZ.getInputImage(iIntValue)) != null && inputImage.getPlanes()[1].getPixelStride() == 2) {
                bArr = new byte[c1787310wVC.LIZIZ.length];
                int i = 0;
                for (int i2 = 0; i2 < this.LIZ.getHeight(); i2++) {
                    for (int i3 = 0; i3 < this.LIZ.getWidth(); i3++) {
                        bArr[i] = c1787310wVC.LIZIZ[(this.LIZ.getWidth() * i2) + i3];
                        i++;
                    }
                }
                for (int i4 = 0; i4 < this.LIZ.getHeight() / 4; i4++) {
                    for (int i5 = 0; i5 < this.LIZ.getWidth(); i5++) {
                        int width = (this.LIZ.getWidth() * this.LIZ.getHeight()) + (this.LIZ.getWidth() * i4) + i5;
                        byte[] bArr2 = c1787310wVC.LIZIZ;
                        bArr[i] = bArr2[width];
                        bArr[i + 1] = bArr2[width + ((this.LIZ.getWidth() * this.LIZ.getHeight()) / 4)];
                        i += 2;
                    }
                }
            } else {
                bArr = c1787310wVC.LIZIZ;
            }
            ByteBuffer inputBuffer = this.LIZIZ.getInputBuffer(iIntValue);
            inputBuffer.clear();
            inputBuffer.put(bArr);
            inputBuffer.position(0);
            inputBuffer.limit(bArr.length);
            this.LIZIZ.queueInputBuffer(iIntValue, 0, c1787310wVC.LIZIZ.length, c1787310wVC.LIZLLL, 0);
            return 0;
        }
        if (c1787310wVC.LJI) {
            C1784050wPw.LIZJ("BXMediaCodecEncoder");
            this.LIZIZ.queueInputBuffer(iIntValue, 0, 0, c1787310wVC.LIZLLL, 4);
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid input frame: ");
        sb.append(c1787310wVC);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZIZ("BXMediaCodecEncoder");
        return -100;
    }
}
