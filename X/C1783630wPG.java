package X;

import android.media.AudioRecord;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.0wPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783630wPG {
    public String LIZ;
    public volatile boolean LIZIZ;
    public AudioRecord LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public byte[] LJI;
    public InterfaceC1783610wPE LJII;
    public C1783680wPL LJIIIIZZ;
    public final C1783640wPH LJIIIZ;
    public final BdpAppContext LJIIJ;
    public C486620Ivx LJIIJJI;
    public final MiniAppSecrecyService LJIIL;
    public final C1783680wPL LJIILIIL;

    public final C486620Ivx LIZJ() {
        C486620Ivx c486620Ivx = this.LJIIJJI;
        if (c486620Ivx != null) {
            return c486620Ivx;
        }
        C486620Ivx foreBackgroundManager = ((MiniAppStatusService) this.LJIIJ.getService(MiniAppStatusService.class)).getForeBackgroundManager();
        foreBackgroundManager.LIZIZ(new C1783740wPR() { // from class: X.0wPQ
            @Override // X.C1783740wPR, X.InterfaceC486690Iw4
            public final void onBackground() {
                synchronized (this.LIZ) {
                    if (this.LIZ.LIZIZ) {
                        this.LIZ.LJFF();
                    }
                }
            }
        });
        this.LJIIJJI = foreBackgroundManager;
        return foreBackgroundManager;
    }

    public final synchronized void LJFF() {
        if (!this.LIZIZ) {
            if (!LIZJ().LIZIZ) {
                BdpLogger.d("tmg_AudioRecorderManager", "PauseRecordWhenBackground");
                return;
            } else {
                LJ("not recording");
                return;
            }
        }
        this.LIZIZ = false;
        InterfaceC1783610wPE interfaceC1783610wPE = this.LJII;
        if (interfaceC1783610wPE != null) {
            interfaceC1783610wPE.onRecorderStateChange("pause", null);
        }
        final C1783640wPH c1783640wPH = this.LJIIIZ;
        c1783640wPH.LIZLLL.post(new Runnable() { // from class: X.0wPM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CountDownTimerC1783650wPI countDownTimerC1783650wPI = c1783640wPH.LIZIZ;
                if (countDownTimerC1783650wPI != null) {
                    countDownTimerC1783650wPI.cancel();
                }
            }
        });
        this.LJIIL.notifyStateStop(MiniGamePermissions.RECORD_AUDIO.getPermissionId());
    }

    public final synchronized void LJI() {
        try {
            if (this.LIZJ != null) {
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getAudioDelegate().release(this.LIZJ, PrivacyTokenUtil.INSTANCE.getAudioToken("au.game"));
                this.LIZJ = null;
            }
            C1783640wPH c1783640wPH = this.LJIIIZ;
            if (c1783640wPH != null) {
                c1783640wPH.LIZLLL.post(new RunnableC1783700wPN(c1783640wPH));
            }
            if (!TextUtils.isEmpty(this.LIZ)) {
                File file = new File(this.LIZ);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.au.aud46", "res6", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tmg_AudioRecorderManager", "reset to start error", e);
        }
    }

    public final synchronized void LJII() {
        if (this.LIZIZ) {
            LJ("resume error record is running");
            return;
        }
        if (!LIZJ().LIZIZ) {
            LJ("app in background");
            return;
        }
        this.LIZIZ = true;
        AsyncTaskHook.execute(new AsyncTaskC1783620wPF(this), new Void[0]);
        InterfaceC1783610wPE interfaceC1783610wPE = this.LJII;
        if (interfaceC1783610wPE != null) {
            interfaceC1783610wPE.onRecorderStateChange("resume", null);
        }
        final C1783640wPH c1783640wPH = this.LJIIIZ;
        c1783640wPH.LIZLLL.post(new Runnable() { // from class: X.0wPJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1783640wPH c1783640wPH2 = c1783640wPH;
                c1783640wPH2.LIZIZ = new CountDownTimerC1783650wPI(c1783640wPH2, c1783640wPH2.LIZ);
                CountDownTimerC1783650wPI countDownTimerC1783650wPI = c1783640wPH.LIZIZ;
                if (countDownTimerC1783650wPI != null) {
                    CallbackContextCarrier.captureAndSet(countDownTimerC1783650wPI);
                    countDownTimerC1783650wPI.start();
                }
            }
        });
        this.LJIIL.notifyStateStart(MiniGamePermissions.RECORD_AUDIO.getPermissionId());
    }

    public final synchronized void LJIIIIZZ() {
        if (!this.LIZIZ) {
            LJ("stop error record are not running");
            return;
        }
        this.LIZIZ = false;
        AudioRecord audioRecord = this.LIZJ;
        if (audioRecord != null) {
            IPrivacyAudio audioDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getAudioDelegate();
            try {
                PrivacyTokenUtil privacyTokenUtil = PrivacyTokenUtil.INSTANCE;
                audioDelegate.stop(audioRecord, privacyTokenUtil.getAudioToken("au.game"));
                audioDelegate.release(audioRecord, privacyTokenUtil.getAudioToken("au.game"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.au.aud46", "sto", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tmg_AudioRecorderManager", "stop audio record", e);
            }
            this.LIZJ = null;
        }
        C1783640wPH c1783640wPH = this.LJIIIZ;
        c1783640wPH.LIZLLL.post(new RunnableC1783700wPN(c1783640wPH));
        if (this.LJIIIIZZ != null) {
            if (this.LJIIL.isSecrecyDenied(this.LJIIJ, MiniGamePermissions.RECORD_AUDIO.getPermissionId())) {
                LJ("auth deny");
            } else {
                final C1783680wPL c1783680wPL = this.LJIIIIZZ;
                final InterfaceC1783610wPE interfaceC1783610wPE = this.LJII;
                final String str = this.LIZ;
                AsyncTaskHook.execute(new PthreadAsyncTask<Void, Void, Void>(c1783680wPL, interfaceC1783610wPE, str) { // from class: X.0wPC
                    public final String h;
                    public final C1783680wPL i;
                    public final InterfaceC1783610wPE j;

                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] objArr) throws IOException {
                        String strLIZ = this.k.LIZ("wav");
                        String str2 = this.h;
                        C1783680wPL c1783680wPL2 = this.i;
                        try {
                            File file = new File(str2);
                            if (file.exists()) {
                                int length = (int) file.length();
                                C1783600wPD c1783600wPD = new C1783600wPD();
                                c1783600wPD.LIZ = length + 36;
                                c1783600wPD.LIZIZ = 16;
                                c1783600wPD.LJIIIIZZ = (short) 16;
                                short s = c1783680wPL2.LIZLLL;
                                c1783600wPD.LJFF = s;
                                c1783600wPD.LIZLLL = (short) 1;
                                int i = c1783680wPL2.LIZIZ;
                                c1783600wPD.LIZJ = i;
                                short s2 = (short) ((s * 16) / 8);
                                c1783600wPD.LJ = s2;
                                c1783600wPD.LJII = s2 * i;
                                c1783600wPD.LJI = length;
                                try {
                                    byte[] bArrLIZLLL = c1783600wPD.LIZLLL();
                                    if (bArrLIZLLL.length == 44) {
                                        File file2 = new File(strLIZ);
                                        if (file2.exists()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                        }
                                        try {
                                            byte[] bArr = new byte[4096];
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strLIZ));
                                            bufferedOutputStream.write(bArrLIZLLL, 0, bArrLIZLLL.length);
                                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                                            for (int i2 = bufferedInputStream.read(bArr); i2 != -1; i2 = bufferedInputStream.read(bArr)) {
                                                bufferedOutputStream.write(bArr);
                                            }
                                            bufferedInputStream.close();
                                            bufferedOutputStream.close();
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            AppBrandLogger.i("tmg_PcmToWav", "makePCMFileToWAVFile  success!", new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
                                        } catch (FileNotFoundException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.au.enc1.pc", "makpcmfitwavfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                            AppBrandLogger.e("tmg_PcmToWav", e2.getMessage());
                                        } catch (IOException e3) {
                                            CatcherTrace.reportThrowable(e3, "c.mi.me.m.au.enc1.pc", "makpcmfitwavfi", "java/io/IOException", ProfileManager.VERSION);
                                            AppBrandLogger.e("tmg_PcmToWav", e3.getMessage());
                                        }
                                    }
                                } catch (IOException e4) {
                                    CatcherTrace.reportThrowable(e4, "c.mi.me.m.au.enc1.pc", "makpcmfitwavfi", "java/io/IOException", ProfileManager.VERSION);
                                    AppBrandLogger.e("tmg_PcmToWav", e4.getMessage());
                                }
                            }
                        } catch (NullPointerException e5) {
                            CatcherTrace.reportThrowable(e5, "c.mi.me.m.au.enc1.pc", "makpcmfitwavfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                            AppBrandLogger.e("tmg_PcmToWav", "Maybe called recorder stop before start. Can't find pcm file. Path: ", str2);
                        }
                        BdpLogger.d("tmg_AudioRecorderManager", "doInBackground ", strLIZ, " ", this.j);
                        InterfaceC1783610wPE interfaceC1783610wPE2 = this.j;
                        if (interfaceC1783610wPE2 != null) {
                            interfaceC1783610wPE2.onRecorderStateChange("stop", strLIZ);
                            return null;
                        }
                        return null;
                    }

                    {
                        this.h = str;
                        this.i = c1783680wPL;
                        this.j = interfaceC1783610wPE;
                    }
                }, new Void[0]);
            }
        }
        this.LJIIIIZZ = null;
        this.LJII = null;
        this.LJIIL.notifyStateStop(MiniGamePermissions.RECORD_AUDIO.getPermissionId());
    }

    public final void LJ(String str) {
        BdpLogger.e("tmg_AudioRecorderManager", "onError:", str);
        InterfaceC1783610wPE interfaceC1783610wPE = this.LJII;
        if (interfaceC1783610wPE != null) {
            interfaceC1783610wPE.onRecorderStateChange("error", str);
        }
    }

    public C1783630wPG(BdpAppContext bdpAppContext) {
        C1783640wPH c1783640wPH = new C1783640wPH();
        this.LJIIIZ = c1783640wPH;
        this.LJIILIIL = new C1783680wPL(60L, 8000, 48000, (short) 2, "aac", 0);
        this.LJIIJ = bdpAppContext;
        c1783640wPH.LIZJ = new C1783720wPP(this);
        this.LJIIL = (MiniAppSecrecyService) bdpAppContext.getService(MiniAppSecrecyService.class);
    }

    public final String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()));
        sb.append(".");
        sb.append(str);
        File file = new File(((PathService) this.LJIIJ.getService(PathService.class)).getCurrentContextTempDir(), StringBuilderCache.release(sb));
        BdpLogger.d("tmg_AudioRecorderManager", "destFile.getAbsolutePath() ", file.getAbsolutePath());
        return file.getAbsolutePath();
    }

    public final C1783680wPL LIZIZ(C1783680wPL c1783680wPL) {
        String str;
        long j = c1783680wPL.LIZ;
        if (j <= 0) {
            j = this.LJIILIIL.LIZ;
        }
        c1783680wPL.LIZ = j;
        int i = c1783680wPL.LIZIZ;
        if (i <= 0) {
            i = this.LJIILIIL.LIZIZ;
        }
        c1783680wPL.LIZIZ = i;
        int i2 = c1783680wPL.LIZJ;
        if (i2 <= 0) {
            i2 = this.LJIILIIL.LIZJ;
        }
        c1783680wPL.LIZJ = i2;
        short s = c1783680wPL.LIZLLL;
        if (s <= 0) {
            s = this.LJIILIIL.LIZLLL;
        }
        c1783680wPL.LIZLLL = s;
        if (!TextUtils.isEmpty(c1783680wPL.LJ)) {
            str = c1783680wPL.LJ;
        } else {
            str = this.LJIILIIL.LJ;
        }
        c1783680wPL.LJ = str;
        int i3 = c1783680wPL.LJFF;
        if (i3 <= 0) {
            i3 = this.LJIILIIL.LJFF;
        }
        c1783680wPL.LJFF = i3;
        return c1783680wPL;
    }

    public final void LIZLLL(C1783680wPL c1783680wPL) {
        int i;
        int i2;
        int i3 = c1783680wPL.LIZIZ;
        if (c1783680wPL.LIZLLL == 1) {
            i = 16;
        } else {
            i = 12;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(i3, i, 2);
        int i4 = c1783680wPL.LJFF;
        if (i4 != 0) {
            int i5 = i4 * 1024;
            if (i5 < minBufferSize) {
                throw new IllegalArgumentException("frame size is small than min buffer size.");
            }
            while (i5 % minBufferSize != 0) {
                minBufferSize++;
            }
            this.LIZLLL = minBufferSize;
            this.LJFF = i5 / minBufferSize;
            this.LJI = new byte[i5];
            BdpLogger.d("tmg_AudioRecorderManager", "frameSize_byte = ", Integer.valueOf(i5));
            BdpLogger.d("tmg_AudioRecorderManager", "mBufferSize = ", Integer.valueOf(this.LIZLLL));
        } else {
            this.LIZLLL = minBufferSize;
        }
        int i6 = c1783680wPL.LIZIZ;
        if (c1783680wPL.LIZLLL == 1) {
            i2 = 16;
        } else {
            i2 = 12;
        }
        this.LIZJ = new AudioRecord(1, i6, i2, 2, this.LIZLLL);
        this.LIZ = LIZ("pcm");
    }
}
