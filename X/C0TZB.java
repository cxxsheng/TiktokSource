package X;

import X.C0GHI;
import X.C0T5T;
import X.C0TGL;
import X.C0TZB;
import X.C0TZP;
import X.C1G59;
import X.C753040TZb;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.INLEListenerEncoder;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptTestManager;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener;
import com.ss.android.ugc.aweme.wavepublish.infini.errors.InfiniVideoCompileError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VERuntimeConfig;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZB extends AbstractC753760Tal {
    public final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZIZ;
    public final boolean LIZJ;
    public volatile InfiniPackCompiler LIZLLL;
    public volatile InterfaceC753490TaK LJ;
    public final C751810TUi LJFF;
    public NLEVideoEncodeSettings LJI;
    public SynthetiseResult LJII;

    public final void LIZLLL() {
        File fileLIZ = C1898770zOy.LIZ(C0TGL.LIZJ(this.LIZIZ.LIZIZ).getOutputPath(), false);
        if (fileLIZ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
        }
    }

    public final void LJ() {
        if (this.LIZLLL != null) {
            ExecutorService executorService = C531930Kmq.LIZ;
            C531930Kmq.LIZ.execute(new Runnable() { // from class: X.0TZK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniPackCompiler infiniPackCompiler = this.a.LIZLLL;
                    if (infiniPackCompiler == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler = null;
                    }
                    infiniPackCompiler.destroy();
                }
            });
        }
    }

    @Override // X.AbstractC753760Tal
    public final void LIZIZ(final C753740Taj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C751810TUi c751810TUi = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run(enableUploadingWhileCompile=");
        sb.append(this.LIZJ);
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            InfiniPackCompiler infiniPackCompiler = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C744950T3y) {
                if (next != null) {
                    final CreationData creationData = ((C744950T3y) next).LIZ;
                    String creationId = creationData.getEditContextModel().getCreationId();
                    Intrinsics.checkNotNull(creationId);
                    if (((Boolean) InfiniPublishExpOptTestManager.TestMixedMaterialsHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue()) {
                        VERuntimeConfig.LJ = 3;
                    }
                    this.LIZLLL = new InfiniPackCompiler(creationId, this.LIZIZ, creationData);
                    if (C746210T8u.LIZ()) {
                        InfiniPackData infiniPackData = this.LIZIZ.LIZIZ;
                        try {
                            InfiniPackCompiler infiniPackCompiler2 = this.LIZLLL;
                            if (infiniPackCompiler2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("compiler");
                                infiniPackCompiler2 = null;
                            }
                            C749420TLd.LIZ(creationData, infiniPackData, infiniPackCompiler2.LJIILL);
                            InfiniPackCompiler infiniPackCompiler3 = this.LIZLLL;
                            if (infiniPackCompiler3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("compiler");
                                infiniPackCompiler3 = null;
                            }
                            infiniPackCompiler3.getClass();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideoCompileSubTask", "initWatermarkParam", "java/lang/Exception", ProfileManager.VERSION);
                            C751810TUi c751810TUi2 = this.LJFF;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("generateWatermarkParam failed: ");
                            sb2.append(e.getMessage());
                            c751810TUi2.LIZ(StringBuilderCache.release(sb2));
                        }
                    }
                    InfiniPackCompiler infiniPackCompiler4 = this.LIZLLL;
                    if (infiniPackCompiler4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler4 = null;
                    }
                    infiniPackCompiler4.LJIIL(0);
                    if (this.LIZJ) {
                        Iterator<T> it2 = this.LIZ.LIZ.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (next2 instanceof C0TZV) {
                                if (next2 != null) {
                                    this.LJ = ((C0TZV) next2).LIZ(this.LIZIZ.LIZIZ);
                                    InfiniPackCompiler infiniPackCompiler5 = this.LIZLLL;
                                    if (infiniPackCompiler5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                                        infiniPackCompiler5 = null;
                                    }
                                    INLEListenerEncoder iNLEListenerEncoder = new INLEListenerEncoder() { // from class: X.0TZE
                                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEncoder
                                        public final int onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                                            int i2;
                                            if (z) {
                                                try {
                                                    C751810TUi c751810TUi3 = this.LIZ.LJFF;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("upload while compile finish，path=");
                                                    sb3.append(this.LIZ.LIZIZ.LIZJ.getParallelUploadOutputFile());
                                                    c751810TUi3.LIZIZ(StringBuilderCache.release(sb3));
                                                } catch (Exception e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wa.inf.subtask.VideoCompileSubTask$run$1", "onEncoderDataAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                                    this.LIZ.getClass();
                                                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                                                    long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), 2147483647L);
                                                    CreativeMonitorExperiment.LJII("parallel_upload_write_data_error_left_space", new ALambdaS41S0100100_13(jMin, e2, 8));
                                                    if ((e2.getCause() instanceof IOException) && (TextUtils.equals(e2.getMessage(), "write failed: ENOSPC (No space left on device)") || jMin < 100)) {
                                                        i2 = 100101;
                                                    } else {
                                                        i2 = 1001;
                                                    }
                                                    this.LIZ.LIZJ(callback, new InfiniVideoCompileError("uploading while compile error", e2), -1, i2);
                                                }
                                            }
                                            InterfaceC753490TaK interfaceC753490TaK = this.LIZ.LJ;
                                            if (interfaceC753490TaK != null) {
                                                interfaceC753490TaK.LJII(bArr, j, i, z);
                                                return 0;
                                            }
                                            return 0;
                                        }
                                    };
                                    infiniPackCompiler5.getClass();
                                    ((C1114520f03) infiniPackCompiler5.LJFF.LJI()).LLFZ(iNLEListenerEncoder);
                                }
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.ConcurrentUploadStrategyPool");
                    }
                    InfiniPackCompiler infiniPackCompiler6 = this.LIZLLL;
                    if (infiniPackCompiler6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler6 = null;
                    }
                    infiniPackCompiler6.LJ(new InterfaceC756350Tew() { // from class: X.0TZO
                        @Override // X.InterfaceC756350Tew
                        public final String LIZ() {
                            return "InfiniVideoComposeTask";
                        }

                        @Override // X.InterfaceC756350Tew
                        public final void LIZIZ(NLEVideoEncodeSettings settings) {
                            Intrinsics.checkNotNullParameter(settings, "settings");
                            settings.LJJLIIIJILLIZJL(this.LIZ.LIZJ);
                        }
                    });
                    InfiniPackCompiler infiniPackCompiler7 = this.LIZLLL;
                    if (infiniPackCompiler7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler7 = null;
                    }
                    ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 934);
                    infiniPackCompiler7.getClass();
                    infiniPackCompiler7.LJIIIZ = aLambdaS902S0100000_18;
                    if (InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ()) {
                        C0TZA.LIZJ(this.LIZIZ.LIZIZ, creationId);
                        this.LJFF.LIZIZ("user random compile path " + this.LIZIZ.LIZIZ.getUuid() + ' ' + this.LIZIZ.LIZJ.getVideoUploadData().getOutputPath());
                    } else {
                        C0TZA.LIZIZ(this.LIZIZ.LIZIZ, creationId);
                        this.LJFF.LIZIZ("user normal compile path " + this.LIZIZ.LIZIZ.getUuid() + ' ' + this.LIZIZ.LIZJ.getVideoUploadData().getOutputPath());
                    }
                    if (this.LIZJ && ABToolsCompileSingleVideoFile.LIZ()) {
                        InfiniPackCompiler infiniPackCompiler8 = this.LIZLLL;
                        if (infiniPackCompiler8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("compiler");
                            infiniPackCompiler8 = null;
                        }
                        infiniPackCompiler8.LJIIJ = true;
                    }
                    C0T5T.LJ(new ALambdaS849S0100000_18(this, 917));
                    if (VideoQualityScoreVideoEnable.LIZ()) {
                        InfiniPackCompiler infiniPackCompiler9 = this.LIZLLL;
                        if (infiniPackCompiler9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("compiler");
                            infiniPackCompiler9 = null;
                        }
                        infiniPackCompiler9.LJ(new C756590TfK(C0TGL.LIZJ(this.LIZIZ.LIZIZ).getOutputPath()));
                        InfiniPackCompiler infiniPackCompiler10 = this.LIZLLL;
                        if (infiniPackCompiler10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("compiler");
                            infiniPackCompiler10 = null;
                        }
                        infiniPackCompiler10.LIZLLL(new VideoVqscoreNLEListener());
                    }
                    InfiniPackCompiler infiniPackCompiler11 = this.LIZLLL;
                    if (infiniPackCompiler11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                    } else {
                        infiniPackCompiler = infiniPackCompiler11;
                    }
                    infiniPackCompiler.LIZ(C0TGL.LIZJ(this.LIZIZ.LIZIZ).getOutputPath(), new INLEListenerCompile() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.subtask.VideoCompileSubTask$run$5
                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileDone() {
                            this.LIZ.LJFF.LIZIZ("success");
                            callback.LIZIZ(new C753040TZb(0.5f));
                            InfiniPackData infiniPackData2 = this.LIZ.LIZIZ.LIZIZ;
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(C0TGL.LIZJ(infiniPackData2).getOutputPath());
                            if (videoFileInfo != null) {
                                C0TGL.LIZJ(infiniPackData2).setWidth(videoFileInfo.width);
                                C0TGL.LIZJ(infiniPackData2).setHeight(videoFileInfo.height);
                                C0TGL.LIZJ(infiniPackData2).setDuration(Integer.valueOf(videoFileInfo.duration));
                                C0TGL.LIZJ(infiniPackData2).setRotation(videoFileInfo.rotation);
                                C0TGL.LIZJ(infiniPackData2).setBitrate(videoFileInfo.bitrate);
                                C0TGL.LIZJ(infiniPackData2).setHDR(videoFileInfo.bHDR);
                                C0TGL.LIZJ(infiniPackData2).setColorSpace(videoFileInfo.Color_Space);
                                C0TGL.LIZJ(infiniPackData2).setBitDepth(videoFileInfo.bitDepth);
                                C0TGL.LIZJ(infiniPackData2).setFps(videoFileInfo.fps);
                                C0TGL.LIZJ(infiniPackData2).setCodecType(videoFileInfo.codec);
                            }
                            C0GHI c0ghi = C0GHI.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("stage:[ve.onCompileDone] width:");
                            sb3.append(C0TGL.LIZJ(infiniPackData2).getWidth());
                            sb3.append(" height:");
                            sb3.append(C0TGL.LIZJ(infiniPackData2).getHeight());
                            sb3.append(" rotation:");
                            sb3.append(C0TGL.LIZJ(infiniPackData2).getRotation());
                            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb3));
                            try {
                                C0TGL.LIZJ(infiniPackData2).setSize(new File(C0TGL.LIZJ(infiniPackData2).getOutputPath()).length());
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.subtask.VideoCompileSubTask$run$5", "onCompileDone", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            C0T5T.LJ(new ALambdaS292S0300000_18(creationData, infiniPackData2, this.LIZ, 75));
                            C0TZB c0tzb = this.LIZ;
                            C0TZP c0tzp = callback;
                            c0tzb.LJ();
                            c0tzp.onSuccess();
                        }

                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileProgress(float f) {
                            callback.LIZIZ(new C753040TZb(f * 0.5f));
                        }

                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileError(int i, int i2, float f, String str) {
                            C0TZB c0tzb = this.LIZ;
                            C0TZP c0tzp = callback;
                            if (str == null) {
                                str = "default compile failed";
                            }
                            c0tzb.LIZJ(c0tzp, new InfiniVideoCompileError(str), i2, i2);
                        }
                    });
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC753490TaK interfaceC753490TaK = this.LJ;
        if (interfaceC753490TaK != null) {
            interfaceC753490TaK.cancelUpload();
        }
        LJ();
        LIZLLL();
        callback.LIZ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TZB(C0T42 args, C0T85<InfiniPackData, InfiniPackSyntheticData> materialData, boolean z) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialData, "materialData");
        this.LIZIZ = materialData;
        this.LIZJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---VideoCompileSubTask(");
        sb.append(materialData.LIZIZ.getUuid());
        sb.append(')');
        this.LJFF = new C751810TUi(StringBuilderCache.release(sb));
    }

    public final void LIZJ(C0TZP c0tzp, InfiniVideoCompileError infiniVideoCompileError, int i, int i2) {
        InterfaceC753490TaK interfaceC753490TaK = this.LJ;
        if (interfaceC753490TaK != null) {
            interfaceC753490TaK.LJ(false);
        }
        LJ();
        LIZLLL();
        if (((Boolean) InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue()) {
            if (i == -214 || i == -211) {
                this.LJFF.LIZIZ("硬编码失败，尝试回退软编码 新");
                C704590Rde.LIZ = true;
            }
        } else if (i == -214) {
            this.LJFF.LIZIZ("硬编码失败，尝试回退软编码 老");
            C704590Rde.LIZ = true;
        }
        c0tzp.LIZ(i2, infiniVideoCompileError);
    }
}
