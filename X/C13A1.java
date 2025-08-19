package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ml.MLMonitor;
import com.ss.android.ml.MLMonitorFactory;
import com.ss.android.ml.Utils;
import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.13A1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13A1 {
    public int LIZ;
    public volatile boolean LIZIZ;
    public AnonymousClass1392 LIZJ;
    public final C13A0 LIZLLL;
    public MLConfigModel LJ;
    public C13A2 LJFF;
    public C20010713Be LJI;
    public final String LJII;
    public final MLMonitor LJIIIIZZ;
    public String LJIIIZ = "ml#evaluator";
    public boolean LJIIJ;

    public final boolean LIZJ() {
        return this.LIZLLL.enable();
    }

    public final boolean LIZLLL() {
        return LJ(-1L, false);
    }

    public final AnonymousClass1392 LIZ() {
        final String modelType = this.LIZLLL.getModelType();
        if (Utils.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-----buildEngine modelType:");
            sb.append(modelType);
            StringBuilderCache.release(sb);
        }
        if (TextUtils.isEmpty(modelType)) {
            return new AbstractC20007813Ab(modelType) { // from class: X.13AQ
                public String LJIIJ;
                public C13AT LJIIJJI;

                @Override // X.AbstractC20007813Ab
                public final void LIZLLL() {
                    C13AT c13at = this.LJIIJJI;
                    if (c13at != null) {
                        c13at.closeEngine();
                    }
                }

                {
                    if (modelType != null) {
                        this.LJIIJ = modelType.toLowerCase();
                    }
                }

                @Override // X.AbstractC20007813Ab
                public final boolean LJ(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel) {
                    String str;
                    if (TextUtils.isEmpty(this.LJIIJ) && (str = mLConfigModel.model_type) != null) {
                        this.LJIIJ = str.toLowerCase();
                    }
                    if (this.LJIIJJI == null) {
                        if (Utils.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" checkInit modelType: ");
                            sb2.append(this.LJIIJ);
                            StringBuilderCache.release(sb2);
                        }
                        C13AT c13at = null;
                        if (!TextUtils.isEmpty(this.LJIIJ) && this.LJIIJ.startsWith("byte")) {
                            if (C13AU.LIZ != null) {
                                Object objCreateByteNNEngineHolder = AnonymousClass1393.LIZ.createByteNNEngineHolder();
                                if (objCreateByteNNEngineHolder instanceof C13AT) {
                                    c13at = (C13AT) objCreateByteNNEngineHolder;
                                }
                            }
                            this.LJIIJJI = c13at;
                            if (c13at == null && Utils.LIZ) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("bytenn disabled, please config bytenn. model type: ");
                                sb3.append(this.LJIIJ);
                                throw new RuntimeException(StringBuilderCache.release(sb3));
                            }
                        } else if (!TextUtils.isEmpty(this.LJIIJ) && this.LJIIJ.startsWith("tf")) {
                            this.LJIIJJI = null;
                            if (Utils.LIZ) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("tensorflow lite disabled, please config tensorflow lite. model type: ");
                                sb4.append(this.LJIIJ);
                                throw new RuntimeException(StringBuilderCache.release(sb4));
                            }
                        } else if (Utils.LIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("invalid model type: ");
                            sb5.append(this.LJIIJ);
                            throw new RuntimeException(StringBuilderCache.release(sb5));
                        }
                    }
                    C13AT c13at2 = this.LJIIJJI;
                    if (c13at2 != null) {
                        return c13at2.createEngine(mappedByteBuffer, mLConfigModel);
                    }
                    return false;
                }

                @Override // X.AbstractC20007813Ab
                public final void LJII(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
                    C13AT c13at = this.LJIIJJI;
                    if (c13at != null) {
                        c13at.inference(byteBuffer, fArr, mLConfigModel);
                    }
                }
            };
        }
        if ("bytenn".equals(modelType)) {
            return new AbstractC20007813Ab() { // from class: X.13AP
                public C13AT LJIIJ;

                @Override // X.AbstractC20007813Ab
                public final void LIZLLL() {
                    C13AT c13at = this.LJIIJ;
                    if (c13at != null) {
                        c13at.closeEngine();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
                @Override // X.AbstractC20007813Ab
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJ(java.nio.MappedByteBuffer r3, com.ss.android.ml.process.bl.MLConfigModel r4) {
                    /*
                        r2 = this;
                        X.13AX r0 = X.C13AU.LIZ
                        if (r0 == 0) goto L33
                        com.ss.android.ugc.aweme.ml.api.SmartByteNNService r0 = X.AnonymousClass1393.LIZ
                        java.lang.Object r1 = r0.createByteNNEngineHolder()
                        boolean r0 = r1 instanceof X.C13AT
                        if (r0 == 0) goto L33
                        X.13AT r1 = (X.C13AT) r1
                    L10:
                        r2.LJIIJ = r1
                        if (r1 == 0) goto L35
                        boolean r0 = r1 instanceof X.C13AV
                        if (r0 == 0) goto L2c
                        X.13AV r1 = (X.C13AV) r1
                        java.lang.String r0 = r2.LJIIIIZZ
                        r1.setLogTag(r0)
                        com.ss.android.ml.MLMonitor r0 = r2.LJII
                        if (r0 == 0) goto L2c
                        X.13AT r1 = r2.LJIIJ
                        X.13AV r1 = (X.C13AV) r1
                        java.lang.String r0 = r0.LIZIZ
                        r1.setScene(r0)
                    L2c:
                        X.13AT r0 = r2.LJIIJ
                        boolean r0 = r0.createEngine(r3, r4)
                        return r0
                    L33:
                        r1 = 0
                        goto L10
                    L35:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C13AP.LJ(java.nio.MappedByteBuffer, com.ss.android.ml.process.bl.MLConfigModel):boolean");
                }

                @Override // X.AbstractC20007813Ab
                public final void LJII(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
                    C13AT c13at = this.LJIIJ;
                    if (c13at != null) {
                        c13at.inference(byteBuffer, fArr, mLConfigModel);
                    }
                }
            };
        }
        return new AbstractC20007813Ab() { // from class: X.13AK
            @Override // X.AbstractC20007813Ab
            public final void LIZLLL() {
            }

            @Override // X.AbstractC20007813Ab
            public final boolean LJ(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel) {
                return false;
            }

            @Override // X.AbstractC20007813Ab
            public final void LJII(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
            }
        };
    }

    public final String LJFF() {
        C13A0 c13a0 = this.LIZLLL;
        if (c13a0 != null && this.LJI != null) {
            String strLIZLLL = Utils.LIZLLL(c13a0.modelUrl());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJI.LIZ);
            String str = File.separator;
            sb.append(str);
            sb.append(this.LIZLLL.getModelDirName());
            sb.append(str);
            sb.append(strLIZLLL);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static void LIZIZ(String... strArr) {
        for (String str : strArr) {
            File fileLJ = Utils.LJ(str);
            if (fileLJ.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLJ);
            }
        }
    }

    public C13A1(C13A0 c13a0) {
        this.LJII = "default";
        if (c13a0 != null) {
            this.LIZLLL = c13a0;
            if (c13a0.enable()) {
                this.LJII = c13a0.getModelDirName();
            }
            String str = this.LJII;
            HashMap<String, MLMonitor> map = MLMonitorFactory.LIZ;
            MLMonitor mLMonitor = map.get(str);
            if (mLMonitor == null) {
                mLMonitor = new MLMonitor(str);
                map.put(str, mLMonitor);
            }
            this.LJIIIIZZ = mLMonitor;
            mLMonitor.LJFF.LIZ();
            mLMonitor.LJI.LIZ();
            mLMonitor.LJII.LIZ();
            mLMonitor.LJIIIIZZ = false;
            mLMonitor.LJIIIZ = false;
            mLMonitor.LJIIJ = false;
            mLMonitor.LIZ();
            return;
        }
        throw new RuntimeException("MLModelConfig can not be null!");
    }

    public final boolean LJI(File file) {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                ((AbstractC20007813Ab) this.LIZJ).LJIIIIZZ(fileInputStream2, this.LJ);
                LJIIIIZZ(7, null);
                this.LJIIIIZZ.LIZJ(((AbstractC20007813Ab) this.LIZJ).LJI);
                Utils.LIZIZ(fileInputStream2);
                return true;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.ml.MLModelComponent", "loadModel", "java/lang/Throwable", ProfileManager.VERSION);
                    C200073139w.LIZ(this.LJIIIZ, "loadModel error: ", th);
                    LJIIIIZZ(8, th);
                    this.LJIIIIZZ.LIZJ(((AbstractC20007813Ab) this.LIZJ).LJI);
                    Utils.LIZIZ(fileInputStream);
                    return false;
                } catch (Throwable th2) {
                    this.LJIIIIZZ.LIZJ(((AbstractC20007813Ab) this.LIZJ).LJI);
                    Utils.LIZIZ(fileInputStream);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void LJIIIIZZ(int i, Throwable th) {
        String strRelease;
        C13A2 c13a2 = this.LJFF;
        if (c13a2 != null) {
            String strModelUrl = this.LIZLLL.modelUrl();
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(th.getMessage());
                sb.append(" ");
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                sb.append(stringWriter.toString());
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            c13a2.LIZ(i, strModelUrl, strRelease);
        }
    }

    public final boolean LJII(File file, File file2) {
        String str;
        try {
            MLMonitor mLMonitor = this.LJIIIIZZ;
            if (mLMonitor.LIZ && !mLMonitor.LJ) {
                mLMonitor.LJII.LIZ = System.currentTimeMillis();
            }
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ml.MLModelComponent", "loadModelConfig", "java/lang/Exception", ProfileManager.VERSION);
                C200073139w.LIZ(this.LJIIIZ, "decrypt config failed try no-encrypt config file", e);
                Utils.ensureNotReachHere(new RuntimeException("decrypt config failed try no-encrypt config file"));
            }
            if (file2.exists()) {
                this.LJI.getClass();
                throw null;
            }
            if (TextUtils.isEmpty(null)) {
                byte[] bArr = new byte[(int) file.length()];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        if (fileInputStream.read(bArr) != -1) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.ml.Utils", "rea", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            str = new String(bArr);
                        } else {
                            throw new IOException("EOF reached while trying to read the whole file");
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.ml.Utils", "rea", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                str = null;
            }
            MLConfigModel mLConfigModel = (MLConfigModel) this.LJI.LIZJ.fromJSON(str, MLConfigModel.class);
            this.LJ = mLConfigModel;
            if (mLConfigModel == null) {
                LJIIIIZZ(6, null);
                return false;
            }
            LJIIIIZZ(5, null);
            return true;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.ml.MLModelComponent", "loadModelConfig", "java/lang/Throwable", ProfileManager.VERSION);
            C200073139w.LIZ(this.LJIIIZ, "loadModelConfig error: ", th3);
            LJIIIIZZ(6, th3);
            return false;
        }
        CatcherTrace.reportThrowable(th3, "c.s.a.ml.MLModelComponent", "loadModelConfig", "java/lang/Throwable", ProfileManager.VERSION);
        C200073139w.LIZ(this.LJIIIZ, "loadModelConfig error: ", th3);
        LJIIIIZZ(6, th3);
        return false;
    }

    public final boolean LJ(long j, boolean z) {
        final long jCurrentTimeMillis;
        if (C13A3.LIZ().LIZ == null) {
            C200073139w.LIZ(this.LJIIIZ, "should call Inference.init first before ensureMLEngineReady", null);
            return false;
        }
        synchronized (this) {
            if (this.LJI == null) {
                this.LJI = C13A3.LIZ().LIZ;
            }
            if (this.LJFF == null) {
                this.LJFF = this.LJI.LIZLLL;
            }
            if (this.LIZJ == null) {
                AnonymousClass1392 anonymousClass1392LIZ = LIZ();
                this.LIZJ = anonymousClass1392LIZ;
                ((AbstractC20007813Ab) anonymousClass1392LIZ).LJII = this.LJIIIIZZ;
                ((AbstractC20007813Ab) anonymousClass1392LIZ).LJIIIIZZ = this.LJIIIZ;
            }
        }
        if (Utils.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureMLEngineReady before enable: ");
            sb.append(LIZJ());
            sb.append(" waitInit:");
            sb.append(z);
            sb.append(" waitMs:");
            sb.append(j);
            sb.append(" hasInit: ");
            sb.append(((AbstractC20007813Ab) this.LIZJ).LJI);
            sb.append(" modelLoading:");
            sb.append(this.LIZIZ);
            sb.append(" tryLoadModelCount: ");
            sb.append(this.LIZ);
            sb.append(" modelScene: ");
            sb.append(this.LIZLLL.getModelDirName());
            sb.append(" model:");
            sb.append(Utils.LIZJ(this.LIZLLL.modelUrl()));
            sb.append(" modelType: ");
            sb.append(this.LIZLLL.getModelType());
            StringBuilderCache.release(sb);
        }
        if (LIZJ() && !((AbstractC20007813Ab) this.LIZJ).LJI && !this.LIZIZ && this.LIZ <= 5) {
            this.LIZIZ = true;
            this.LIZ++;
            if (Utils.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            Runnable runnable = new Runnable() { // from class: X.139y
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:155:0x0350 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x046a A[Catch: all -> 0x05bc, TRY_LEAVE, TryCatch #12 {all -> 0x05bc, blocks: (B:72:0x045e, B:74:0x046a, B:79:0x050f, B:81:0x0517), top: B:168:0x045e }] */
                /* JADX WARN: Removed duplicated region for block: B:79:0x050f A[Catch: all -> 0x05bc, TRY_ENTER, TryCatch #12 {all -> 0x05bc, blocks: (B:72:0x045e, B:74:0x046a, B:79:0x050f, B:81:0x0517), top: B:168:0x045e }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 2331
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC200075139y.run():void");
                }
            };
            if (z && j > 0) {
                ExecutorService executorServiceLIZ = this.LJI.LIZ();
                if (executorServiceLIZ != null) {
                    try {
                        executorServiceLIZ.submit(runnable).get(j, TimeUnit.MILLISECONDS);
                    } catch (TimeoutException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ml.MLModelComponent", "runSyncWithTimeout", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ml.MLModelComponent", "runSyncWithTimeout", "java/lang/Throwable", ProfileManager.VERSION);
                        C200073139w.LIZ(this.LJIIIZ, "runSyncWithTimeout in error", th);
                    }
                }
            } else {
                this.LJI.LIZ().submit(runnable);
            }
        }
        if (Utils.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ensureMLEngineReady after enable: ");
            sb2.append(LIZJ());
            sb2.append(" waitInit:");
            sb2.append(z);
            sb2.append(" waitMs:");
            sb2.append(j);
            sb2.append(" hasInit: ");
            sb2.append(((AbstractC20007813Ab) this.LIZJ).LJI);
            sb2.append(" modelLoading:");
            sb2.append(this.LIZIZ);
            sb2.append(" tryLoadModelCount: ");
            sb2.append(this.LIZ);
            sb2.append(" modelScene: ");
            sb2.append(this.LIZLLL.getModelDirName());
            sb2.append(" modelType: ");
            sb2.append(this.LIZLLL.getModelType());
            StringBuilderCache.release(sb2);
        }
        return ((AbstractC20007813Ab) this.LIZJ).LJI;
    }
}
