package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ABToolsParallelUploadReduceProduce;
import com.ss.android.ugc.aweme.property.ABToolsParallelUploadReduceProduceThreshold;
import com.ss.android.ugc.aweme.property.MLVDirectUploadMp4HeaderSize;
import com.ss.android.ugc.aweme.property.SpecifiedVEWaitDataTimeOut;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$ConsumeStatus;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$GetHeaderSizeStatus;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$UploadStatus;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishResultState;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21448618q1 implements InterfaceC753490TaK {
    public final Lock LIZ;
    public final Condition LIZIZ;
    public final Lock LIZJ;
    public final Condition LIZLLL;
    public final C14U1 LJ;
    public RandomAccessFile LJFF;
    public volatile int LJI;
    public volatile boolean LJII;
    public volatile ConcurrentUploadConstants$UploadStatus LJIIIIZZ;
    public InterfaceC753590TaU LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final LinkedList<C21449118q6> LJIIL;
    public final File LJIILIIL;
    public final C212761187w<Long> LJIILJJIL;
    public int LJIILL;
    public final String LJIILLIIL;
    public boolean LJIIZILJ;
    public final boolean LJIJ;
    public final List<byte[]> LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public volatile C0INE LJIL;
    public final Object LJJ;
    public volatile int LJJI;
    public int LJJIFFI;
    public int LJJII;

    public C21448618q1() {
        throw null;
    }

    @Override // X.InterfaceC753490TaK
    public final int LIZ() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC753490TaK
    public final int LIZLLL() {
        return this.LJJII;
    }

    @Override // X.InterfaceC753490TaK
    public final boolean LJFF() {
        return this.LJII;
    }

    @Override // X.InterfaceC753490TaK
    public final int LJIIIZ() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC753490TaK
    public final C0INE LJIIIIZZ() {
        C0INE c0ine;
        synchronized (this.LJJ) {
            c0ine = this.LJIL;
        }
        return c0ine;
    }

    @Override // X.InterfaceC753490TaK
    public final synchronized void cancelUpload() {
        LJIILJJIL(false);
    }

    public final void LJIILIIL() {
        synchronized (this.LJJ) {
            if (this.LJIL == null) {
                this.LJIL = new C0INE();
            }
        }
    }

    public final int LJIILL() {
        if (ConcurrentUploadConstants$UploadStatus.UPLOAD_FINISH.equals(this.LJIIIIZZ)) {
            return -1;
        }
        if (ConcurrentUploadConstants$UploadStatus.UPLOAD_CANCEL.equals(this.LJIIIIZZ)) {
            return -2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIJ() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.LJIIZILJ     // Catch: java.lang.Throwable -> Ld5
            if (r0 == 0) goto L7
            monitor-exit(r7)
            return
        L7:
            boolean r0 = com.ss.android.ugc.aweme.property.EnablePublishCompileResultReuse.LIZ()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r4 = 1
            if (r0 == 0) goto L24
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            boolean r0 = r0.exists()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r0 == 0) goto L24
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            long r5 = r0.length()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L24
            r2 = 1
            goto L25
        L24:
            r2 = 0
        L25:
            boolean r0 = r7.LJIJ     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r0 != 0) goto L6d
            boolean r0 = com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile.LIZ()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r0 == 0) goto L44
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getParent()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            LJIIZILJ(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r2 != 0) goto L7e
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getPath()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            com.ss.android.ugc.tools.utils.FileUtils.LJIJI(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            goto L79
        L44:
            boolean r0 = X.C0TKR.LIZ()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r0 == 0) goto L56
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getParent()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            LJIILLIIL(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            if (r2 != 0) goto L7e
            goto L70
        L56:
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getParent()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            com.ss.android.ugc.tools.utils.FileUtils.LJIJ(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getParent()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r1.<init>(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r1.mkdirs()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
        L6d:
            if (r2 != 0) goto L7e
            goto L79
        L70:
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getPath()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            com.ss.android.ugc.tools.utils.FileUtils.LJIJI(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
        L79:
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r0.createNewFile()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
        L7e:
            X.0LLb r3 = X.C545560LLb.LIZJ     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r2 = "ConcurrentUploadByFile"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = "init parallel upload file: "
            r1.append(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.io.File r0 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.getPath()     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r1.append(r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r3.LJIIJJI(r2, r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.io.File r1 = r7.LJIILIIL     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            java.lang.String r0 = "rw"
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r7.LJFF = r2     // Catch: java.io.IOException -> Laa java.io.FileNotFoundException -> Lc3 java.lang.Throwable -> Ld5
            r7.LJIIZILJ = r4     // Catch: java.lang.Throwable -> Ld5
            monitor-exit(r7)
            return
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.con11"
            java.lang.String r2 = "inoutfi"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld5
            com.ss.android.ugc.aweme.services.IStorageManagerService r0 = com.ss.android.ugc.aweme.initializer.StorageManagerService.LIZ()     // Catch: java.lang.Throwable -> Ld5
            r0.showStorageFullDialog()     // Catch: java.lang.Throwable -> Ld5
            com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException r0 = new com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException     // Catch: java.lang.Throwable -> Ld5
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld5
            throw r0     // Catch: java.lang.Throwable -> Ld5
        Lc3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.con11"
            java.lang.String r2 = "inoutfi"
            java.lang.String r1 = "java/io/FileNotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld5
            com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException r0 = new com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException     // Catch: java.lang.Throwable -> Ld5
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld5
            throw r0     // Catch: java.lang.Throwable -> Ld5
        Ld5:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21448618q1.LJIJ():void");
    }

    @Override // X.InterfaceC753490TaK
    public final int getHeaderSize() {
        boolean zAwait;
        LJIJJLI("StartGetHeaderSize", new Object[0]);
        int iLJIILL = LJIILL();
        if (iLJIILL >= 0) {
            if (this.LJI > 0) {
                iLJIILL = this.LJI;
            } else {
                C21448518q0 c21448518q0 = new C21448518q0(this);
                ((ReentrantLock) this.LIZJ).lock();
                while (true) {
                    try {
                        try {
                            this.LJ.LIZ(c21448518q0);
                            do {
                                zAwait = this.LIZLLL.await(this.LJJI, TimeUnit.SECONDS);
                            } while (c21448518q0.LIZ == null);
                            if (zAwait) {
                                iLJIILL = LJIILL();
                                if (iLJIILL < 0) {
                                    break;
                                }
                                if (c21448518q0.LIZ != ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_WAIT) {
                                    ((ReentrantLock) this.LIZJ).unlock();
                                    if (this.LJI <= 0) {
                                        iLJIILL = -1;
                                    } else {
                                        iLJIILL = this.LJI;
                                    }
                                }
                            } else {
                                this.LJIILL = -1;
                                throw new ConcurrentUploadException("upload timeout");
                            }
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "rea1gheasi", "java/lang/InterruptedException", ProfileManager.VERSION);
                            throw new ConcurrentUploadException(e);
                        }
                    } finally {
                        ((ReentrantLock) this.LIZJ).unlock();
                    }
                }
            }
        }
        LJIJJLI("EndGetHeaderSize result:%d", Integer.valueOf(iLJIILL));
        return iLJIILL;
    }

    @Override // X.InterfaceC753490TaK
    public final void LJI(InterfaceC753590TaU interfaceC753590TaU) {
        this.LJIIIZ = interfaceC753590TaU;
    }

    public static void LJIILLIIL(String str) {
        File file = new File(str);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (new Date().getTime() - file2.lastModified() > SettingsManager.getInstance().getIntValue("synthesis_file_clean_time_threshold_config", 30) * 60 * 1000) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete result: ");
                    sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    sb.append("filepath: ");
                    sb.append(file2.getPath());
                    C1G59.LJIILJJIL(c0ghi, "ConcurrentUploadByFile", StringBuilderCache.release(sb));
                }
            }
            return;
        }
        file.mkdirs();
    }

    public static void LJIIZILJ(String str) {
        File file = new File(str);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                long jLastModified = file2.lastModified();
                long time = new Date().getTime();
                if (!LocalVideoPlayerManager.LIZLLL().isFileInCache(file2.getPath()) && time - jLastModified > SettingsManager.getInstance().getIntValue("synthesis_file_clean_time_threshold_config", 30) * 60 * 1000) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete result: ");
                    sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    sb.append("filepath: ");
                    sb.append(file2.getPath());
                    C1G59.LJIILJJIL(c0ghi, "ConcurrentUploadByFile", StringBuilderCache.release(sb));
                }
            }
            return;
        }
        file.mkdirs();
    }

    @Override // X.InterfaceC753490TaK
    public final void LJ(boolean z) {
        PublishResultState publishResultState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop stopUpload, currentStatus:");
        sb.append(this.LJIIIIZZ);
        LJIIJJI(StringBuilderCache.release(sb), new Object[0]);
        if (this.LJIIIIZZ != ConcurrentUploadConstants$UploadStatus.UPLOADING) {
            return;
        }
        this.LJIIIIZZ = ConcurrentUploadConstants$UploadStatus.UPLOAD_FINISH;
        try {
            C14U1 c14u1 = this.LJ;
            if (z) {
                publishResultState = PublishResultState.SUCCESS;
            } else {
                publishResultState = PublishResultState.FAILED;
            }
            c14u1.LIZ(new C21448818q3(this, publishResultState));
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "stoup", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final synchronized void LJIILJJIL(boolean z) {
        if (!this.LJIIZILJ) {
            LJIIJJI("cancelUpload on not init OutputFile finish", new Object[0]);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop cancelUpload, currentStatus:");
        sb.append(this.LJIIIIZZ);
        LJIIJJI(StringBuilderCache.release(sb), new Object[0]);
        if (this.LJIIIIZZ != ConcurrentUploadConstants$UploadStatus.UPLOADING) {
            return;
        }
        this.LJIIIIZZ = ConcurrentUploadConstants$UploadStatus.UPLOAD_CANCEL;
        try {
            this.LJ.LIZ(new C21448818q3(this, PublishResultState.CANCEL, z));
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "can1up", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIJJ(final boolean z) {
        ((ReentrantLock) this.LIZ).lock();
        try {
            try {
                C14U2 c14u2 = new C14U2(z) { // from class: X.18pz
                    public final boolean LIZ;

                    @Override // X.C14U2
                    public final void execute() throws IOException {
                        try {
                            if (this.LIZ) {
                                if (this.LIZIZ.LJI <= 0) {
                                    int iIntValue = ((Number) MLVDirectUploadMp4HeaderSize.LIZ.getValue()).intValue();
                                    C21448618q1 c21448618q1 = this.LIZIZ;
                                    int i = iIntValue % 16;
                                    if (i != 0) {
                                        iIntValue += 16 - i;
                                    }
                                    c21448618q1.LJI = iIntValue;
                                }
                                this.LIZIZ.LJII = true;
                            } else if (this.LIZIZ.LJIILIIL.exists()) {
                                RandomAccessFile randomAccessFile = this.LIZIZ.LJFF;
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZIZ.LJIILIIL);
                                this.LIZIZ.LJIILIIL.createNewFile();
                                C21448618q1 c21448618q12 = this.LIZIZ;
                                c21448618q12.LJFF = C1898770zOy.LJIIIIZZ(c21448618q12.LJIILIIL, "rw");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ConcurrentUploadByFile$DirectlyFinishProduceCommand", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        ((ReentrantLock) this.LIZIZ.LIZ).lock();
                        this.LIZIZ.LIZIZ.signalAll();
                        ((ReentrantLock) this.LIZIZ.LIZ).unlock();
                    }

                    {
                        this.LIZ = z;
                    }
                };
                ((ReentrantLock) this.LIZ).lock();
                this.LJ.LIZ(c14u2);
                this.LIZIZ.await();
                ((ReentrantLock) this.LIZ).unlock();
                ((ReentrantLock) this.LIZJ).lock();
                this.LIZLLL.signalAll();
                ((ReentrantLock) this.LIZJ).unlock();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "tryFinishProduceDirectly", "java/lang/Exception", ProfileManager.VERSION);
                throw new ConcurrentUploadException(e);
            }
        } finally {
            ((ReentrantLock) this.LIZ).unlock();
        }
    }

    public final void LJIIJJI(String str, Object... objArr) {
        LJIJI(false, true, str, objArr);
    }

    public final void LJIJJLI(String str, Object... objArr) {
        LJIJI(true, false, str, objArr);
    }

    @Override // X.InterfaceC753490TaK
    public final long LIZJ(long j, long j2) throws Throwable {
        long value;
        RandomAccessFile randomAccessFile;
        int iLJIILL = LJIILL();
        if (iLJIILL < 0) {
            value = iLJIILL;
        } else if (this.LJIILIIL.length() >= j + j2) {
            CRC32 crc32 = new CRC32();
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    randomAccessFile = new RandomAccessFile(this.LJIILIIL, "r");
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                }
                throw th;
            }
            try {
                randomAccessFile.seek(j);
                byte[] bArr = new byte[2048];
                long j3 = 0;
                while (j3 < j2) {
                    randomAccessFile.read(bArr);
                    j3 += 2048;
                    crc32.update(bArr, 0, 2048 - ((int) Math.max(0L, j3 - j2)));
                }
                value = crc32.getValue();
                try {
                    randomAccessFile.close();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.con11", "rea1gcrcboff1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            } catch (IOException e3) {
                e = e3;
                randomAccessFile2 = randomAccessFile;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "rea1gcrcboff1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.con11", "rea1gcrcboff1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                }
                value = -1;
                LJIJJLI("GetCrc32 offset:%d length:%d result:%d", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(value));
                return value;
            } catch (Throwable th2) {
                th = th2;
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.con11", "rea1gcrcboff1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
        } else {
            value = -1;
        }
        LJIJJLI("GetCrc32 offset:%d length:%d result:%d", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(value));
        return value;
    }

    public C21448618q1(String str, String str2, boolean z) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZ = reentrantLock;
        this.LIZIZ = reentrantLock.newCondition();
        ReentrantLock reentrantLock2 = new ReentrantLock();
        this.LIZJ = reentrantLock2;
        this.LIZLLL = reentrantLock2.newCondition();
        this.LJI = 0;
        this.LJIIJJI = SettingsManager.getInstance().getIntValue("concurrent_upload_min_dynamic_slice_size_kb", 0) * 1024;
        this.LJIIL = new LinkedList<>();
        this.LJIILJJIL = new C212761187w<>(-1L);
        this.LJIILL = 0;
        this.LJIIZILJ = false;
        this.LJIJI = new ArrayList();
        this.LJIJJ = 0L;
        this.LJIJJLI = 0L;
        this.LJJ = new Object();
        this.LJJI = 30;
        this.LJJIFFI = 0;
        this.LJJII = 0;
        this.LJ = new C14U1();
        this.LJIILIIL = new File(str);
        this.LJIILLIIL = str2;
        this.LJIIIIZZ = ConcurrentUploadConstants$UploadStatus.UPLOADING;
        this.LJIIJ = SettingsManager.getInstance().getBooleanValue("backup_enable_publish_detail_alog", false);
        this.LJIJ = false;
        if (z) {
            LJIJ();
        }
        if (((Boolean) ABToolsParallelUploadReduceProduce.LIZ.getValue()).booleanValue()) {
            this.LJJI = 60;
            return;
        }
        int iIntValue = ((Number) SpecifiedVEWaitDataTimeOut.LIZ.getValue()).intValue();
        if (iIntValue <= 0) {
            return;
        }
        this.LJJI = iIntValue;
    }

    @Override // X.InterfaceC753490TaK
    public final int LIZIZ(int i, int i2, byte[] bArr) {
        boolean zAwait;
        LJIJI(true, true, "StartSliceConsume sliceId:%d size:%d", Integer.valueOf(i), Integer.valueOf(i2));
        LinkedList<C21449118q6> linkedList = this.LJIIL;
        if (linkedList != null && !linkedList.isEmpty()) {
            C212761187w<Long> c212761187w = this.LJIILJJIL;
            Long v = Long.valueOf(this.LJIIL.getLast().LIZIZ + r0.LIZJ);
            c212761187w.getClass();
            Intrinsics.checkNotNullParameter(v, "v");
            if (v.compareTo((Long) c212761187w.LIZ) > 0) {
                c212761187w.LIZ = v;
            }
        } else {
            C212761187w<Long> c212761187w2 = this.LJIILJJIL;
            Long v2 = 0L;
            c212761187w2.getClass();
            Intrinsics.checkNotNullParameter(v2, "v");
            if (v2.compareTo((Long) c212761187w2.LIZ) > 0) {
                c212761187w2.LIZ = v2;
            }
        }
        int iLJIILL = LJIILL();
        if (iLJIILL >= 0) {
            C21448718q2 c21448718q2 = new C21448718q2(this, i, bArr, i2);
            ((ReentrantLock) this.LIZJ).lock();
            while (true) {
                try {
                    try {
                        c21448718q2.LJFF = null;
                        this.LJ.LIZ(c21448718q2);
                        do {
                            zAwait = this.LIZLLL.await(this.LJJI, TimeUnit.SECONDS);
                        } while (c21448718q2.LJFF == null);
                        if (zAwait) {
                            iLJIILL = LJIILL();
                            if (iLJIILL < 0) {
                                break;
                            }
                            if (c21448718q2.LJFF != ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA) {
                                ((ReentrantLock) this.LIZJ).unlock();
                                int i3 = C21448218px.LIZ[c21448718q2.LJFF.ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        iLJIILL = c21448718q2.LIZJ;
                                    } else {
                                        iLJIILL = 0;
                                    }
                                } else {
                                    throw new ConcurrentUploadException(c21448718q2.LIZLLL);
                                }
                            }
                        } else {
                            this.LJIILL = -1;
                            throw new ConcurrentUploadException("upload timeout");
                        }
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "rea1sli2con15", "java/lang/InterruptedException", ProfileManager.VERSION);
                        throw new ConcurrentUploadException(e);
                    }
                } finally {
                    ((ReentrantLock) this.LIZJ).unlock();
                }
            }
        }
        LJIJI(true, true, "EndSliceConsume sliceId:%d size:%d result:%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(iLJIILL));
        return iLJIILL;
    }

    public final void LJIJI(boolean z, boolean z2, String str, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.format(Locale.US, str, objArr));
        sb.append(" hash:");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        if (z2) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ConcurrentUploadByFile:");
            sb2.append(strRelease);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        }
        if (z) {
            C470910IRy c470910IRy = C470910IRy.LIZIZ;
            if (c470910IRy.LIZ.size() >= 30) {
                c470910IRy.LIZ.poll();
            }
            ConcurrentLinkedQueue<String> concurrentLinkedQueue = c470910IRy.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(System.currentTimeMillis());
            sb3.append(Constants.COLON_SEPARATOR);
            sb3.append(strRelease);
            concurrentLinkedQueue.offer(StringBuilderCache.release(sb3));
        }
    }

    @Override // X.InterfaceC753490TaK
    public final int LJIIJ(int i, long j, byte[] bArr, int i2) {
        boolean zAwait;
        int i3 = this.LJIIJJI;
        if (i3 <= 0) {
            i3 = i2;
        }
        LJIJI(true, this.LJIIJ, "StartStreamConsume offset:%d maxSize:%d minSize:%d", Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i3));
        C212761187w<Long> c212761187w = this.LJIILJJIL;
        Long v = Long.valueOf(j);
        c212761187w.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.compareTo((Long) c212761187w.LIZ) > 0) {
            c212761187w.LIZ = v;
        }
        int iLJIILL = LJIILL();
        if (iLJIILL >= 0) {
            this.LJJIFFI = i3;
            this.LJJII = i;
            C21448318py c21448318py = new C21448318py(this, j, bArr, i, i3);
            ((ReentrantLock) this.LIZJ).lock();
            while (true) {
                try {
                    try {
                        c21448318py.LJI = null;
                        this.LJ.LIZ(c21448318py);
                        do {
                            zAwait = this.LIZLLL.await(this.LJJI, TimeUnit.SECONDS);
                        } while (c21448318py.LJI == null);
                        if (zAwait) {
                            iLJIILL = LJIILL();
                            if (iLJIILL < 0) {
                                break;
                            }
                            if (c21448318py.LJI != ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA) {
                                ((ReentrantLock) this.LIZJ).unlock();
                                int i4 = C21448218px.LIZ[c21448318py.LJI.ordinal()];
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        iLJIILL = c21448318py.LJ;
                                    } else {
                                        iLJIILL = 0;
                                    }
                                } else {
                                    throw new ConcurrentUploadException(c21448318py.LJFF);
                                }
                            }
                        } else {
                            this.LJIILL = -1;
                            throw new ConcurrentUploadException("upload timeout");
                        }
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "rea1str1con15", "java/lang/InterruptedException", ProfileManager.VERSION);
                        throw new ConcurrentUploadException(e);
                    }
                } finally {
                    ((ReentrantLock) this.LIZJ).unlock();
                }
            }
        }
        LJIJI(true, this.LJIIJ, "EndStreamConsume offset:%d maxSize:%d minSize:%d result:%d", Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(iLJIILL));
        return iLJIILL;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r11, java.util.List r12, long r13, boolean r15) {
        /*
            r10 = this;
            r5 = r10
            int r0 = r5.LJIILL()
            if (r0 >= 0) goto L8
            return
        L8:
            r4 = 0
            if (r12 == 0) goto L2a
            r3 = r12
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r0 = r3.size()
            if (r0 == 0) goto L2a
            java.util.Iterator r2 = r3.iterator()
            r1 = 0
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.next()
            byte[] r0 = (byte[]) r0
            if (r0 == 0) goto L19
            int r0 = r0.length
            int r1 = r1 + r0
            goto L19
        L2a:
            byte[] r6 = new byte[r4]
            goto L31
        L2d:
            if (r1 != 0) goto L45
            byte[] r6 = new byte[r4]
        L31:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            r12.clear()
            X.18q4 r4 = new X.18q4
            r7 = r13
            r9 = r11
            r4.<init>(r5, r6, r7, r9)
            java.util.concurrent.locks.Lock r0 = r5.LIZ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.lock()
            goto L64
        L45:
            byte[] r6 = new byte[r1]
            java.util.Iterator r3 = r3.iterator()
            r2 = 0
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r1 = r3.next()
            byte[] r1 = (byte[]) r1
            if (r1 == 0) goto L4c
            int r0 = r1.length
            if (r0 == 0) goto L4c
            int r0 = r1.length
            java.lang.System.arraycopy(r1, r4, r6, r2, r0)
            int r0 = r1.length
            int r2 = r2 + r0
            goto L4c
        L64:
            X.14U1 r0 = r5.LJ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            r0.LIZ(r4)     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            java.util.concurrent.locks.Condition r0 = r5.LIZIZ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            r0.await()     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            java.lang.Exception r0 = r4.LIZLLL     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            if (r0 != 0) goto L8f
            java.util.concurrent.locks.Lock r0 = r5.LIZ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            r5.LJII = r15
            java.util.concurrent.locks.Lock r0 = r5.LIZJ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.lock()
            java.util.concurrent.locks.Condition r0 = r5.LIZLLL
            r0.signalAll()
            java.util.concurrent.locks.Lock r0 = r5.LIZJ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            return
        L8f:
            com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException r1 = new com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            java.lang.Exception r0 = r4.LIZLLL     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            r1.<init>(r0)     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
            throw r1     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> La9
        L97:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.con11"
            java.lang.String r2 = "abnepro17flubuf"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La9
            com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException r0 = new com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadException     // Catch: java.lang.Throwable -> La9
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> La9
        La9:
            r1 = move-exception
            java.util.concurrent.locks.Lock r0 = r5.LIZ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21448618q1.LJIIL(int, java.util.List, long, boolean):void");
    }

    @Override // X.InterfaceC753490TaK
    public final void LJII(byte[] bArr, long j, int i, boolean z) {
        C21448618q1 c21448618q1 = this;
        c21448618q1.LJIJJLI("produce offset:%d size:%d isFinish:%b", Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z));
        synchronized (c21448618q1.LJJ) {
            if (c21448618q1.LJIL != null) {
                c21448618q1.LJIL.LIZ(true);
            }
        }
        if (((Boolean) ABToolsParallelUploadReduceProduce.LIZ.getValue()).booleanValue()) {
            try {
                try {
                    ((ReentrantLock) c21448618q1.LIZ).lock();
                    if (((ArrayList) c21448618q1.LJIJI).isEmpty()) {
                        c21448618q1.LJIJJLI = j;
                    }
                    long j2 = c21448618q1.LJIJJLI;
                    long j3 = c21448618q1.LJIJJ;
                    if (j == j2 + j3) {
                        ((ArrayList) c21448618q1.LJIJI).add(bArr);
                        c21448618q1.LJIJJ += i;
                    } else {
                        c21448618q1.LJIIL((int) j3, c21448618q1.LJIJI, j2, false);
                        ((ArrayList) c21448618q1.LJIJI).add(bArr);
                        c21448618q1.LJIJJLI = j;
                        c21448618q1.LJIJJ = i;
                    }
                    if (z || c21448618q1.LJIJJ > ((Number) ABToolsParallelUploadReduceProduceThreshold.LIZ.getValue()).intValue() * 1024) {
                        List<byte[]> list = c21448618q1.LJIJI;
                        long j4 = c21448618q1.LJIJJLI;
                        int i2 = (int) c21448618q1.LJIJJ;
                        c21448618q1 = c21448618q1;
                        c21448618q1.LJIIL(i2, list, j4, z);
                        c21448618q1.LJIJJ = 0L;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con11", "abnepro17", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            } finally {
            }
        }
        if (c21448618q1.LJIILL() >= 0) {
            C21448918q4 c21448918q4 = new C21448918q4(c21448618q1, bArr, j, i);
            ((ReentrantLock) c21448618q1.LIZ).lock();
            try {
                try {
                    c21448618q1.LJ.LIZ(c21448918q4);
                    c21448618q1.LIZIZ.await();
                    if (c21448918q4.LIZLLL != null) {
                        throw new ConcurrentUploadException(c21448918q4.LIZLLL);
                    }
                    ((ReentrantLock) c21448618q1.LIZ).unlock();
                    c21448618q1.LJII = z;
                    ((ReentrantLock) c21448618q1.LIZJ).lock();
                    c21448618q1.LIZLLL.signalAll();
                    ((ReentrantLock) c21448618q1.LIZJ).unlock();
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.con11", "abolpro17", "java/lang/InterruptedException", ProfileManager.VERSION);
                    throw new ConcurrentUploadException(e2);
                }
            } finally {
            }
        }
    }
}
