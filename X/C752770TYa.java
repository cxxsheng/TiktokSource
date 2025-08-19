package X;

import Y.ACallableS405S0100000_18;
import Y.AObjectS25S1000000_18;
import Y.AObjectS308S0100000_17;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.property.EnableUploadMetadata;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECommonCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C752770TYa implements VECommonCallback {
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final /* synthetic */ SynthetiseResult LIZIZ;
    public final /* synthetic */ C0S1E LIZJ;
    public final /* synthetic */ C0TYD LIZLLL;

    @Override // com.ss.android.vesdk.VECommonCallback
    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
    }

    public C752770TYa(C0TYD c0tyd, SynthetiseResult synthetiseResult, C0S1E c0s1e) {
        this.LIZLLL = c0tyd;
        this.LIZIZ = synthetiseResult;
        this.LIZJ = c0s1e;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.1GFn] */
    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(final int i, final int i2, final float f, String str) {
        int i3;
        if (this.LIZLLL.k == null) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        if (i == 4103) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TE_INFO_COMPILE_DONE ext:");
            sb.append(i2);
            sb.append(" videoExt:");
            sb.append(i3);
            sb.append(" isDone():");
            sb.append(this.LIZLLL.isDone());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        } else if (i == 4118) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TE_INFO_HW_FAILED_TRY_SW_COMPILE ext:");
            sb2.append(i2);
            sb2.append(" videoExt:");
            sb2.append(i3);
            String strRelease = StringBuilderCache.release(sb2);
            C1G59.LJI(C0GHI.LIZIZ, strRelease);
            CreativeMonitorExperiment.LJIIJ("aweme_synthesis_compile_log_vesdk", new AObjectS25S1000000_18(strRelease, 2));
        }
        if (!this.LIZLLL.isDone()) {
            if (i == 4103) {
                if (i2 == 0) {
                    this.LIZIZ.videoLength = f;
                }
                if (this.LIZLLL.k != null && this.LIZ.incrementAndGet() != 2) {
                    return;
                }
                this.LIZIZ.outputVideoFileInfo = C0T4B.LIZ(this.LIZLLL.j.mOutputFile);
                try {
                    new C732760Shz().LIZ(this.LIZLLL.j);
                    if (this.LIZLLL.j.isSaveLocalWithoutWaterMark()) {
                        if (!TextUtils.isEmpty(this.LIZLLL.j.getLocalTempPath())) {
                            File file = new File(this.LIZLLL.j.getLocalTempPath());
                            File file2 = file.getParentFile();
                            Intrinsics.checkNotNullParameter(file2, "file");
                            FileUtils.LJIIZILJ(file2);
                            file.getParentFile().mkdir();
                        }
                        if (!TextUtils.isEmpty(this.LIZLLL.l)) {
                            C0TYD c0tyd = this.LIZLLL;
                            FileUtils.LJFF(c0tyd.l, c0tyd.j.getLocalTempPath());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.LIZLLL.l));
                        } else {
                            FileUtils.LJFF(this.LIZIZ.outputFile, this.LIZLLL.j.getLocalTempPath());
                        }
                    }
                } catch (Throwable unused) {
                }
                if (this.LIZLLL.j.getSaveLocalModel().getStartDownloadTime() != null) {
                    this.LIZLLL.j.getSaveLocalModel().setCompileDuration(String.valueOf(System.currentTimeMillis() - this.LIZLLL.j.getSaveLocalModel().getStartDownloadTime().longValue()));
                }
                if (this.LIZLLL.LJIIJJI(this.LIZIZ)) {
                    Task.callInBackground(new ACallableS405S0100000_18(this.LIZJ, 22));
                    return;
                }
                return;
            }
            if (i == 4105) {
                if (i2 == i3) {
                    C0TYD c0tyd2 = this.LIZLLL;
                    c0tyd2.h.getAndSet((int) (f * 100.0f));
                    ?? r3 = new Object() { // from class: X.1GFn
                        public static final Logger LIZJ = Logger.getLogger(C2333441GFn.class.getName());
                        public C2333451GFo LIZ;
                        public boolean LIZIZ;

                        public final void LIZIZ() {
                            synchronized (this) {
                                if (this.LIZIZ) {
                                    return;
                                }
                                this.LIZIZ = true;
                                C2333451GFo c2333451GFo = this.LIZ;
                                C2333451GFo c2333451GFo2 = null;
                                this.LIZ = null;
                                while (c2333451GFo != null) {
                                    C2333451GFo c2333451GFo3 = c2333451GFo.LIZJ;
                                    c2333451GFo.LIZJ = c2333451GFo2;
                                    c2333451GFo2 = c2333451GFo;
                                    c2333451GFo = c2333451GFo3;
                                }
                                while (c2333451GFo2 != null) {
                                    LIZJ(c2333451GFo2.LIZIZ, c2333451GFo2.LIZ);
                                    c2333451GFo2 = c2333451GFo2.LIZJ;
                                }
                            }
                        }

                        public static void LIZJ(Executor executor, Runnable runnable) {
                            try {
                                executor.execute(runnable);
                            } catch (RuntimeException e) {
                                Logger logger = LIZJ;
                                Level level = Level.SEVERE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("RuntimeException while executing runnable ");
                                sb3.append(runnable);
                                sb3.append(" with executor ");
                                sb3.append(executor);
                                logger.log(level, StringBuilderCache.release(sb3), (Throwable) e);
                            }
                        }

                        public final void LIZ(Executor executor, Runnable runnable) {
                            Preconditions.checkNotNull(runnable, "Runnable was null.");
                            Preconditions.checkNotNull(executor, "Executor was null.");
                            synchronized (this) {
                                if (!this.LIZIZ) {
                                    this.LIZ = new C2333451GFo(runnable, executor, this.LIZ);
                                } else {
                                    LIZJ(executor, runnable);
                                }
                            }
                        }
                    };
                    synchronized (c0tyd2) {
                        for (Map.Entry<Runnable, Executor> entry : c0tyd2.i.entrySet()) {
                            r3.LIZ(entry.getValue(), entry.getKey());
                        }
                    }
                    r3.LIZIZ();
                    return;
                }
                return;
            }
            if (i == 4112) {
                this.LIZIZ.synthetiseCPUEncode = i2 ^ 1;
                return;
            }
            if (i == 4113) {
                this.LIZIZ.audioLength = f;
                return;
            }
            if (i == 4114) {
                Task.call(new Callable() { // from class: X.0TYn
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C752770TYa c752770TYa = this.a;
                        int i4 = i;
                        int i5 = i2;
                        float f2 = f;
                        List<String> list = c752770TYa.LIZLLL.o.b;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("type:");
                        sb3.append(i4);
                        sb3.append(" ext:");
                        sb3.append(i5);
                        sb3.append(" f:");
                        sb3.append(f2);
                        ((ArrayList) list).add(StringBuilderCache.release(sb3));
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            if (i == 4116) {
                if (EnableUploadMetadata.LIZ()) {
                    VideoPublishEditModel videoPublishEditModel = this.LIZLLL.j;
                    Map<String, Object> map = videoPublishEditModel.metadataMap;
                    if (map == null) {
                        videoPublishEditModel.metadataMap = C1763920vtT.LIZJ();
                    } else {
                        map.putAll(C1763920vtT.LIZJ());
                    }
                }
                C1G59.LJIILIIL(C0GHI.LIZIZ, "receive prepare done event in vecomplier");
                C715310Ruw.LIZLLL("VECompiler#SubtitleCallBack", this.LIZJ.LJIJJ, new AObjectS308S0100000_17(this.LIZLLL.j, 52));
            }
        }
    }
}
