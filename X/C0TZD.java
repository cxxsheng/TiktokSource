package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptTestManager;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.errors.InfiniVideoLowVersionCompileError;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.InfiniPublishImageQualityExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZD extends AbstractC753760Tal {
    public final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZIZ;
    public volatile C752890TYm LIZJ;
    public final C751810TUi LIZLLL;

    public final InfiniPackData LIZLLL() {
        return this.LIZIZ.LIZIZ;
    }

    public final void LIZJ() {
        if (this.LIZJ != null) {
            ExecutorService executorService = C531930Kmq.LIZ;
            C531930Kmq.LIZ.execute(new Runnable() { // from class: X.0TZM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C752890TYm c752890TYm = this.a.LIZJ;
                    if (c752890TYm != null) {
                        c752890TYm.destroy();
                    }
                }
            });
        }
    }

    public final void LJFF(C0TZP c0tzp) {
        C751810TUi c751810TUi = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success(");
        sb.append(C0TGL.LIZIZ(LIZLLL()).getOutputPath());
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        c0tzp.LIZIZ(new C753040TZb(0.5f));
        C0TZI c0tziLIZ = C0TZG.LIZ(C0TGL.LIZIZ(LIZLLL()).getOutputPath());
        if (c0tziLIZ != null) {
            C0TGL.LIZIZ(LIZLLL()).setWidth(c0tziLIZ.LIZ);
            C0TGL.LIZIZ(LIZLLL()).setHeight(c0tziLIZ.LIZIZ);
            C0TGL.LIZIZ(LIZLLL()).setSize(new File(C0TGL.LIZIZ(LIZLLL()).getOutputPath()).length());
            C0TGL.LIZIZ(LIZLLL()).setMimeType(c0tziLIZ.LIZLLL);
            C0TGL.LIZIZ(LIZLLL()).setColorSpace(c0tziLIZ.LJ);
        }
        LIZJ();
        c0tzp.onSuccess();
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [X.0TYm] */
    @Override // X.AbstractC753760Tal
    public final void LIZIZ(final C753740Taj callback) throws Throwable {
        String strRelease;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL.LIZIZ("run");
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C744950T3y) {
                if (next != null) {
                    final CreationData creationData = ((C744950T3y) next).LIZ;
                    final String creationId = creationData.getEditContextModel().getCreationId();
                    Intrinsics.checkNotNull(creationId);
                    if (InfiniPackDataReviewerExtKt.LIZIZ(LIZLLL())) {
                        C751810TUi c751810TUi = this.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("skip. pack:");
                        sb.append(LIZLLL().getUuid());
                        sb.append('.');
                        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
                        LJFF(callback);
                        return;
                    }
                    String strLJIIL = C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId);
                    if (InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("synthesis_");
                        sb2.append(C500380Jd3.LIZ());
                        sb2.append("_low");
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("synthesis_");
                        sb3.append(this.LIZIZ.LIZIZ.getUuid());
                        sb3.append("_low");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    UploadData.Image imageLIZIZ = C0TGL.LIZIZ(this.LIZIZ.LIZIZ);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLJIIL);
                    sb4.append(strRelease);
                    sb4.append("_0.jpeg");
                    imageLIZIZ.setOutputPath(StringBuilderCache.release(sb4));
                    int iSaveVideoFrames = VEUtils.saveVideoFrames(C0TGL.LIZJ(LIZLLL()).getOutputPath(), new int[]{0}, -1, -1, false, strLJIIL, strRelease, 1, InfiniPublishImageQualityExperiment.LIZ());
                    if (((Boolean) InfiniPublishExpOptTestManager.TestInfiniPublishExpOptLowVersionCompileOptSwitch.LIZ.getValue()).booleanValue()) {
                        iSaveVideoFrames = -1;
                    }
                    File fileLIZ = C1898770zOy.LIZ(C0TGL.LIZIZ(this.LIZIZ.LIZIZ).getOutputPath(), false);
                    if (!fileLIZ.exists() || fileLIZ.length() <= 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strLJIIL);
                        sb5.append(strRelease);
                        sb5.append("0.jpeg");
                        String strRelease2 = StringBuilderCache.release(sb5);
                        File fileLIZ2 = C1898770zOy.LIZ(strRelease2, false);
                        if (fileLIZ2.exists() && fileLIZ2.length() > 0) {
                            C0TGL.LIZIZ(this.LIZIZ.LIZIZ).setOutputPath(strRelease2);
                        }
                    }
                    if (iSaveVideoFrames == 0) {
                        LJFF(callback);
                        return;
                    }
                    if (PublishFailOpt.LIZ().getLowVersionImageCompileOpt()) {
                        this.LIZLLL.LIZIZ("run backup 1");
                        final C0T85<InfiniPackData, InfiniPackSyntheticData> c0t85 = this.LIZIZ;
                        this.LIZJ = new InfiniPackCompiler(creationId, c0t85, creationData) { // from class: X.0TYm
                            @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler, com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
                            public final NLEVideoEncodeSettings LJIIIZ(String outPutPath) {
                                Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
                                InfiniPackData pack = this.LJIILIIL.LIZIZ;
                                Intrinsics.checkNotNullParameter(pack, "pack");
                                return LJIIIIZZ(pack, true);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(creationId, c0t85, creationData);
                                Intrinsics.checkNotNullParameter(creationId, "creationId");
                                Intrinsics.checkNotNullParameter(c0t85, "materialData");
                                Intrinsics.checkNotNullParameter(creationData, "creationData");
                            }
                        };
                        C752890TYm c752890TYm = this.LIZJ;
                        if (c752890TYm != null) {
                            c752890TYm.LJIIL(0);
                        }
                        C752890TYm c752890TYm2 = this.LIZJ;
                        if (c752890TYm2 == null) {
                            return;
                        }
                        c752890TYm2.LIZ(C0TGL.LIZIZ(LIZLLL()).getOutputPath(), new INLEListenerCompile() { // from class: X.0TZL
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                            public final void onCompileProgress(float f) {
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                            public final void onCompileDone() {
                                this.LIZ.LJFF(callback);
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                            public final void onCompileError(int i, int i2, float f, String str) {
                                this.LIZ.LJ(callback, i2, 1);
                            }
                        });
                        return;
                    }
                    LJ(callback, iSaveVideoFrames, 0);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TZD(C0T42 args, C0T85<InfiniPackData, InfiniPackSyntheticData> materialData) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialData, "materialData");
        this.LIZIZ = materialData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---VideoLowVersionCompileSubTask(");
        sb.append(materialData.LIZIZ.getUuid());
        sb.append(')');
        this.LIZLLL = new C751810TUi(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ();
        File file = new File(C0TGL.LIZIZ(LIZLLL()).getOutputPath());
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        callback.LIZ(null);
    }

    public final void LJ(C0TZP c0tzp, int i, int i2) {
        C751810TUi c751810TUi = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed result=");
        sb.append(i);
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("low version default compile failed(result=");
        sb2.append(i);
        sb2.append(",backupLevel=");
        sb2.append(i2);
        sb2.append(')');
        InfiniVideoLowVersionCompileError infiniVideoLowVersionCompileError = new InfiniVideoLowVersionCompileError(StringBuilderCache.release(sb2));
        LIZJ();
        File file = new File(C0TGL.LIZIZ(LIZLLL()).getOutputPath());
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        c0tzp.LIZ(i, infiniVideoLowVersionCompileError);
    }
}
