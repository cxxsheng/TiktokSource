package com.benchmark.presenter;

import X.C1784050wPw;
import X.C1784080wPz;
import X.C1787300wVB;
import X.C1787310wVC;
import X.C1787320wVD;
import X.C1787350wVG;
import X.C2267761Dil;
import X.RunnableC1787280wV9;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.ConditionVariable;
import android.os.Message;
import com.GlobalProxyLancet;
import com.benchmark.mediacodec.TEMediaCodecEncodeSettings;
import com.benchmark.mediacodec.TEMediaCodecEncoder;
import com.benchmark.mediacodec.TEMediaMuxer;
import com.benchmark.presenter.HWEncodeManager;
import com.benchmark.settings.HWEncoderStrategyWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes30.dex */
public class HWEncodeManager {
    public TEMediaCodecEncoder mEncode;
    public int mFrameRate;
    public TEMediaMuxer mMuxer;
    public TEMediaCodecEncodeSettings mSettings;
    public HWEncoderStrategyWrapper mStrategy;
    public String mVideoOutputPath;
    public String mYUVPath;
    public FutureTask<Integer> muxerTask;
    public C1784080wPz yuvTextureDrawer;
    public LinkedBlockingQueue<C1787310wVC> mOutputFrames = new LinkedBlockingQueue<>();
    public boolean mStart = false;
    public volatile int encodeRet = 0;
    public int mNewFrameRate = 0;
    public int mChangeFPSIndex = 15;
    public HashMap<Long, C1787310wVC> mInputFrames = new HashMap<>();
    public Runnable feedTask = new RunnableC1787280wV9(this);
    public Callable<Integer> muxerinnerTask = new Callable<Integer>() { // from class: X.0wVA
        @Override // java.util.concurrent.Callable
        public final Integer call() {
            HWEncodeManager hWEncodeManager;
            int width = this.a.mSettings.getWidth();
            int height = this.a.mSettings.getHeight();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((width * height) * 3) / 2);
            int iAddTrack = -1;
            do {
                HWEncodeManager hWEncodeManager2 = this.a;
                MediaFormat mediaFormat = hWEncodeManager2.mEncode.LIZJ;
                if (mediaFormat != null) {
                    TEMediaMuxer tEMediaMuxer = hWEncodeManager2.mMuxer;
                    if (tEMediaMuxer.LJ != TEMediaMuxer.MuxerStatus.UNSET) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mediamuxer init failed,current status is ");
                        sb.append(tEMediaMuxer.LJ);
                        StringBuilderCache.release(sb);
                        C1784050wPw.LIZIZ("BXHwMuxer");
                        iAddTrack = -607;
                    } else {
                        try {
                            MediaMuxer mediaMuxer = new MediaMuxer(tEMediaMuxer.LIZIZ, 0);
                            tEMediaMuxer.LIZ = mediaMuxer;
                            iAddTrack = mediaMuxer.addTrack(mediaFormat);
                            tEMediaMuxer.LIZJ = iAddTrack;
                            tEMediaMuxer.LJ = TEMediaMuxer.MuxerStatus.INITED;
                        } catch (IOException unused) {
                            C1784050wPw.LIZIZ("BXHwMuxer");
                            iAddTrack = -1;
                        }
                    }
                }
                if (iAddTrack != -1) {
                    break;
                }
            } while (this.a.mStart);
            TEMediaMuxer tEMediaMuxer2 = this.a.mMuxer;
            if (tEMediaMuxer2.LJ != TEMediaMuxer.MuxerStatus.INITED) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mediamuxer start failed,current status is ");
                sb2.append(tEMediaMuxer2.LJ);
                StringBuilderCache.release(sb2);
                C1784050wPw.LIZIZ("BXHwMuxer");
            } else {
                MediaMuxer mediaMuxer2 = tEMediaMuxer2.LIZ;
                if (mediaMuxer2 != null) {
                    mediaMuxer2.start();
                }
                tEMediaMuxer2.LIZLLL = false;
                tEMediaMuxer2.LJ = TEMediaMuxer.MuxerStatus.STARTED;
            }
            int i = 0;
            int iLIZJ = 0;
            while (true) {
                try {
                    try {
                        hWEncodeManager = this.a;
                    } catch (InterruptedException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (this.a.encodeRet != -608) {
                        }
                    }
                    if (!hWEncodeManager.mStart) {
                        break;
                    }
                    C1787310wVC c1787310wVCPeek = hWEncodeManager.mOutputFrames.peek();
                    if (c1787310wVCPeek == null) {
                        TEMediaCodecEncoder tEMediaCodecEncoder = this.a.mEncode;
                        if (tEMediaCodecEncoder.LJIIIZ) {
                            if (i != 30) {
                                i++;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("hwecoder try get eos: ");
                                sb3.append(i);
                                StringBuilderCache.release(sb3);
                                C1784050wPw.LJ("HWEncodeManager");
                            } else if (tEMediaCodecEncoder.LJIIIIZZ >= tEMediaCodecEncoder.LJII) {
                                iLIZJ = 301;
                                C1784050wPw.LIZIZ("HWEncodeManager");
                            } else {
                                iLIZJ = 300;
                                C1784050wPw.LIZIZ("HWEncodeManager");
                            }
                        }
                        Thread.sleep(50L);
                    } else {
                        bufferInfo.presentationTimeUs = c1787310wVCPeek.LIZLLL;
                        bufferInfo.offset = 0;
                        if (c1787310wVCPeek.LJFF) {
                            bufferInfo.flags |= 1;
                        }
                        if (c1787310wVCPeek.LJI) {
                            bufferInfo.flags |= 4;
                            bufferInfo.size = 0;
                            byteBufferAllocate.clear();
                        } else {
                            byteBufferAllocate.clear();
                            byteBufferAllocate.put(c1787310wVCPeek.LIZIZ);
                            byteBufferAllocate.position(0);
                            byteBufferAllocate.limit(c1787310wVCPeek.LIZIZ.length);
                            bufferInfo.size = c1787310wVCPeek.LIZIZ.length;
                        }
                        iLIZJ = this.a.mMuxer.LIZJ(byteBufferAllocate, bufferInfo);
                        if (iLIZJ < 0) {
                            Thread.sleep(50L);
                        } else {
                            this.a.mOutputFrames.poll();
                            if (c1787310wVCPeek.LJI) {
                                iLIZJ = 0;
                                break;
                            }
                        }
                        i = 0;
                    }
                    this.a.mMuxer.LIZIZ();
                    this.a.mMuxer.LIZ();
                    this.a.mStart = false;
                    return Integer.valueOf(iLIZJ);
                } catch (Throwable th) {
                    if (this.a.encodeRet != -608) {
                        this.a.mEncode.LJIIIIZZ();
                        TEMediaCodecEncoder tEMediaCodecEncoder2 = this.a.mEncode;
                        tEMediaCodecEncoder2.LJFF();
                        tEMediaCodecEncoder2.LJFF.quitSafely();
                        tEMediaCodecEncoder2.LJI = null;
                        tEMediaCodecEncoder2.LJFF = null;
                        tEMediaCodecEncoder2.LJII = 0;
                        tEMediaCodecEncoder2.LJIIIIZZ = 0;
                        tEMediaCodecEncoder2.LJIJ = null;
                        tEMediaCodecEncoder2.LIZJ = null;
                        tEMediaCodecEncoder2.LJIIZILJ = TEMediaCodecEncoder.EncoderStatus.UNSET;
                    }
                    this.a.mMuxer.LIZIZ();
                    this.a.mMuxer.LIZ();
                    this.a.mStart = false;
                    throw th;
                }
            }
            if (this.a.encodeRet != -608) {
                this.a.mEncode.LJIIIIZZ();
                TEMediaCodecEncoder tEMediaCodecEncoder3 = this.a.mEncode;
                tEMediaCodecEncoder3.LJFF();
                tEMediaCodecEncoder3.LJFF.quitSafely();
                tEMediaCodecEncoder3.LJI = null;
                tEMediaCodecEncoder3.LJFF = null;
                tEMediaCodecEncoder3.LJII = 0;
                tEMediaCodecEncoder3.LJIIIIZZ = 0;
                tEMediaCodecEncoder3.LJIJ = null;
                tEMediaCodecEncoder3.LIZJ = null;
                tEMediaCodecEncoder3.LJIIZILJ = TEMediaCodecEncoder.EncoderStatus.UNSET;
            }
            this.a.mMuxer.LIZIZ();
            this.a.mMuxer.LIZ();
            this.a.mStart = false;
            return Integer.valueOf(iLIZJ);
        }
    };

    public byte[] getCSData() {
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder == null) {
            return new byte[1];
        }
        return tEMediaCodecEncoder.LJIJ;
    }

    public long getFirstFrameCost() {
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder == null) {
            return 0L;
        }
        return tEMediaCodecEncoder.LJIIL;
    }

    public int getHoardFrames() {
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder == null) {
            return 0;
        }
        return tEMediaCodecEncoder.LJIIIIZZ - tEMediaCodecEncoder.LJII;
    }

    public long getMediaCodecInitCost() {
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder == null) {
            return 0L;
        }
        return tEMediaCodecEncoder.LJIIJJI;
    }

    public int getProfile() {
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder == null) {
            return 0;
        }
        return tEMediaCodecEncoder.LJIIJ;
    }

    public int start() {
        try {
            int iLJI = this.mEncode.LJI();
            if (iLJI == 0) {
                this.mStart = true;
                ThreadMethodProxy.start(new TransmitThread(this.feedTask));
                this.muxerTask = new FutureTask<>(this.muxerinnerTask);
                ThreadMethodProxy.start(new TransmitThread(this.muxerTask));
            }
            return iLJI;
        } catch (Exception e) {
            C2267761Dil.LIZ(e);
            C1784050wPw.LIZIZ("HWEncodeManager");
            return -218;
        }
    }

    public int getResult() {
        try {
            int iIntValue = this.muxerTask.get().intValue();
            if (iIntValue != 0 && this.encodeRet != -608) {
                this.encodeRet = iIntValue;
            }
            return this.encodeRet;
        } catch (InterruptedException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread wait is error: ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("HWEncodeManager");
            return -1;
        } catch (ExecutionException e2) {
            C2267761Dil.LIZ(e2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get muxer thread ret is error: ");
            sb2.append(e2.getMessage());
            StringBuilderCache.release(sb2);
            C1784050wPw.LIZIZ("HWEncodeManager");
            return -1;
        }
    }

    public int init() {
        int i;
        C1787300wVB c1787300wVB = new C1787300wVB();
        this.mEncode = c1787300wVB;
        TEMediaCodecEncodeSettings tEMediaCodecEncodeSettings = this.mSettings;
        if (tEMediaCodecEncodeSettings.getBitRateMode() >= 0 && tEMediaCodecEncodeSettings.getBitRateMode() <= 2) {
            if (tEMediaCodecEncodeSettings.getWidth() > 0 && tEMediaCodecEncodeSettings.getHeight() > 0) {
                Message message = new Message();
                message.what = 1;
                ConditionVariable conditionVariable = new ConditionVariable();
                conditionVariable.close();
                message.obj = new C1787320wVD(tEMediaCodecEncodeSettings, conditionVariable);
                c1787300wVB.LJI.sendMessage(message);
                boolean zBlock = conditionVariable.block(500000L);
                i = -600;
                if (!zBlock) {
                    C1784050wPw.LIZIZ("BXMediaCodecEncoder");
                } else if (c1787300wVB.LJIIZILJ == TEMediaCodecEncoder.EncoderStatus.INITED) {
                    i = 0;
                }
            } else {
                i = -604;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Do not support bitrate mode ");
            sb.append(tEMediaCodecEncodeSettings.getBitRateMode());
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            i = -100;
        }
        this.mChangeFPSIndex = this.mSettings.getChangeFPSIndex();
        if (i < 0) {
            return i;
        }
        this.mMuxer = new TEMediaMuxer(this.mVideoOutputPath);
        return 0;
    }

    private void changeFrameRate(int i) {
        this.mNewFrameRate = i;
    }

    public int initStrategyWrapper(long j) {
        HWEncoderStrategyWrapper hWEncoderStrategyWrapper = new HWEncoderStrategyWrapper(j);
        this.mStrategy = hWEncoderStrategyWrapper;
        this.mSettings = hWEncoderStrategyWrapper.getSettings();
        this.mYUVPath = this.mStrategy.getYUVPath();
        String videoOutputPath = this.mStrategy.getVideoOutputPath();
        this.mVideoOutputPath = videoOutputPath;
        if (this.mYUVPath != null && videoOutputPath != null) {
            return 0;
        }
        return -205;
    }

    public void setParams(int i, int i2) {
        if (i == 303 && i2 > 0) {
            changeFrameRate(i2);
            return;
        }
        TEMediaCodecEncoder tEMediaCodecEncoder = this.mEncode;
        if (tEMediaCodecEncoder.LIZIZ == null) {
            return;
        }
        try {
            if (i != 301) {
                if (i != 302) {
                    return;
                }
                tEMediaCodecEncoder.LJIILJJIL = i2;
                return;
            }
            tEMediaCodecEncoder.LJIILL = i2;
        } catch (Exception unused) {
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
        }
    }

    public int init(String str, String str2, C1787350wVG c1787350wVG) {
        new Object() { // from class: X.0wVF
            {
                new TEMediaCodecEncodeSettings();
            }
        };
        throw null;
    }
}
