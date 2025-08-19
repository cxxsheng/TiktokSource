package X;

import com.ss.avframework.engine.FFMpegAudioResampler;
import com.ss.avframework.livestreamv2.capture.AudioCapturerExternal;
import com.ss.ttm.player.AudioProcessor;
import java.nio.ByteBuffer;
import org.json.JSONException;

/* renamed from: X.0oXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481240oXX extends AudioProcessor {
    public FFMpegAudioResampler LIZ;
    public InterfaceC1481320oXf LIZIZ;
    public final ByteBuffer[] LIZJ;
    public final FFMpegAudioResampler.AudioFormat LIZLLL;
    public final ByteBuffer LJ;
    public long LJFF;
    public int LJI;
    public final int LJII;

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioClose() {
    }

    public C1481240oXX() {
        int i;
        FFMpegAudioResampler.AudioFormat audioFormat = new FFMpegAudioResampler.AudioFormat();
        this.LIZLLL = audioFormat;
        audioFormat.format = 1;
        audioFormat.sample = 44100;
        audioFormat.channel = 2;
        if (FFMpegAudioResampler.isPlaneFormat(1)) {
            i = audioFormat.channel;
        } else {
            i = 1;
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[i];
        this.LIZJ = byteBufferArr;
        if (i > 0) {
            byteBufferArr[0] = ByteBuffer.allocateDirect(4096);
        }
        int iBytesPerSample = ((audioFormat.channel * audioFormat.sample) * FFMpegAudioResampler.bytesPerSample(1)) / 100;
        this.LJII = iBytesPerSample;
        this.LJ = ByteBuffer.allocateDirect(iBytesPerSample);
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioRelease(int i) {
        FFMpegAudioResampler fFMpegAudioResampler = this.LIZ;
        if (fFMpegAudioResampler != null) {
            fFMpegAudioResampler.release();
        }
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioProcess(ByteBuffer[] byteBufferArr, int i, long j) throws JSONException {
        System.currentTimeMillis();
        int iConvert = this.LIZ.convert(byteBufferArr, i, this.LIZJ) * this.LIZLLL.channel * 2;
        int iPosition = this.LJ.position();
        int i2 = iConvert + iPosition;
        System.currentTimeMillis();
        while (true) {
            if (i2 > 0) {
                int i3 = this.LJII;
                if (i2 > i3) {
                    byte[] bArr = new byte[i3 - iPosition];
                    this.LIZJ[0].get(bArr, 0, i3 - iPosition);
                    this.LJ.put(bArr);
                    InterfaceC1481320oXf interfaceC1481320oXf = this.LIZIZ;
                    ByteBuffer byteBuffer = this.LJ;
                    FFMpegAudioResampler.AudioFormat audioFormat = this.LIZLLL;
                    int i4 = audioFormat.sample;
                    int i5 = audioFormat.channel;
                    int iBytesPerSample = this.LJII / FFMpegAudioResampler.bytesPerSample(1);
                    long j2 = this.LJFF;
                    int i6 = this.LJI;
                    C1481300oXd c1481300oXd = (C1481300oXd) interfaceC1481320oXf;
                    c1481300oXd.getClass();
                    int i7 = (int) (((float) ((j2 * 1.0d) / i6)) * 100.0f);
                    System.currentTimeMillis();
                    InterfaceC1481330oXg interfaceC1481330oXg = c1481300oXd.LIZ.LJIIIIZZ;
                    if (interfaceC1481330oXg != null) {
                        C1481230oXW c1481230oXW = (C1481230oXW) interfaceC1481330oXg;
                        int i8 = i7 / 2;
                        if (i8 >= 1) {
                            C1481120oXL c1481120oXL = c1481230oXW.LJ;
                            if (i8 != c1481120oXL.M) {
                                c1481120oXL.LJJIII(i8);
                                c1481230oXW.LJ.M = i8;
                            }
                        }
                    }
                    System.currentTimeMillis();
                    c1481300oXd.LIZ.getClass();
                    AudioCapturerExternal audioCapturerExternal = c1481300oXd.LIZ.LJIIJJI;
                    if (audioCapturerExternal != null) {
                        audioCapturerExternal.pushAudioFrame(byteBuffer, i4, i5, 16, iBytesPerSample, j2 * 1000);
                    }
                    System.currentTimeMillis();
                    while (System.currentTimeMillis() - System.currentTimeMillis() < 2) {
                    }
                    i2 -= this.LJII;
                    this.LJ.clear();
                    iPosition = this.LJ.position();
                    this.LJFF += 10;
                } else {
                    byte[] bArr2 = new byte[i2];
                    this.LIZJ[0].get(bArr2, 0, i2);
                    this.LJ.put(bArr2);
                    break;
                }
            } else {
                break;
            }
        }
        this.LIZJ[0].clear();
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioOpen(int i, int i2, int i3, int i4) {
        FFMpegAudioResampler.AudioFormat audioFormat = new FFMpegAudioResampler.AudioFormat();
        audioFormat.format = i4;
        audioFormat.sample = i;
        audioFormat.channel = i2;
        FFMpegAudioResampler fFMpegAudioResampler = this.LIZ;
        if (fFMpegAudioResampler != null) {
            fFMpegAudioResampler.release();
        }
        audioFormat.format = 8;
        this.LIZ = new FFMpegAudioResampler(audioFormat, this.LIZLLL);
        this.LJI = i3;
        this.LJFF = 0L;
    }
}
