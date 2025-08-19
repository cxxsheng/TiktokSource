package X;

import X.C0GHI;
import X.C0T5T;
import X.C0TGL;
import X.C0TTX;
import X.C0TZC;
import X.C0TZG;
import X.C0TZI;
import X.C0TZP;
import X.C1G59;
import X.C751810TUi;
import X.C753040TZb;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.property.NoteMultiSlotImageResize;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.ImageSizeTransformOperation;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.errors.InfiniImageCompileError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZC extends AbstractC753760Tal {
    public final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZIZ;
    public InfiniPackCompiler LIZJ;
    public final C751810TUi LIZLLL;
    public NLEVideoEncodeSettings LJ;

    public final void LIZJ() {
        File fileLIZ = C1898770zOy.LIZ(C0TGL.LIZ(this.LIZIZ.LIZIZ).getOutputPath(), false);
        if (fileLIZ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
        }
    }

    public final void LIZLLL() {
        if (this.LIZJ != null) {
            ExecutorService executorService = C531930Kmq.LIZ;
            C531930Kmq.LIZ.execute(new Runnable() { // from class: X.0TZJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniPackCompiler infiniPackCompiler = this.a.LIZJ;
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
        this.LIZLLL.LIZIZ("run");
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
                    if (InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ()) {
                        InfiniPackData pack = this.LIZIZ.LIZIZ;
                        Intrinsics.checkNotNullParameter(pack, "pack");
                        Intrinsics.checkNotNullParameter(creationId, "creationId");
                        if (C0TGL.LIZ(pack).getOutputPath().length() == 0) {
                            UploadData.Image imageLIZ = C0TGL.LIZ(pack);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
                            sb.append("synthesis_");
                            sb.append(C500380Jd3.LIZ());
                            sb.append("_image");
                            imageLIZ.setOutputPath(StringBuilderCache.release(sb));
                        }
                        C751810TUi c751810TUi = this.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("user random compile path ");
                        sb2.append(this.LIZIZ.LIZIZ.getUuid());
                        sb2.append(' ');
                        sb2.append(this.LIZIZ.LIZIZ.getSyntheticData().getVideoUploadData().getOutputPath());
                        c751810TUi.LIZIZ(StringBuilderCache.release(sb2));
                    } else {
                        InfiniPackData pack2 = this.LIZIZ.LIZIZ;
                        Intrinsics.checkNotNullParameter(pack2, "pack");
                        Intrinsics.checkNotNullParameter(creationId, "creationId");
                        if (C0TGL.LIZ(pack2).getOutputPath().length() == 0) {
                            UploadData.Image imageLIZ2 = C0TGL.LIZ(pack2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
                            sb3.append("synthesis_");
                            sb3.append(pack2.getUuid());
                            sb3.append("_image");
                            imageLIZ2.setOutputPath(StringBuilderCache.release(sb3));
                        }
                        C751810TUi c751810TUi2 = this.LIZLLL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("user normal compile path ");
                        sb4.append(this.LIZIZ.LIZIZ.getUuid());
                        sb4.append(' ');
                        sb4.append(this.LIZIZ.LIZIZ.getSyntheticData().getVideoUploadData().getOutputPath());
                        c751810TUi2.LIZIZ(StringBuilderCache.release(sb4));
                    }
                    InfiniPackCompiler infiniPackCompiler2 = new InfiniPackCompiler(creationId, this.LIZIZ, creationData);
                    this.LIZJ = infiniPackCompiler2;
                    infiniPackCompiler2.LJIIL(0);
                    InfiniPackCompiler infiniPackCompiler3 = this.LIZJ;
                    if (infiniPackCompiler3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler3 = null;
                    }
                    infiniPackCompiler3.LIZIZ(new C752870TYk(this.LIZIZ.LIZIZ, null));
                    InfiniPackCompiler infiniPackCompiler4 = this.LIZJ;
                    if (infiniPackCompiler4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler4 = null;
                    }
                    final InfiniPackData infiniPackData = this.LIZIZ.LIZIZ;
                    infiniPackCompiler4.LIZIZ(new InterfaceC756320Tet(infiniPackData) { // from class: X.0TZH
                        public final InfiniPackData LIZ;

                        @Override // X.InterfaceC756320Tet
                        public final String LIZ() {
                            return "MultiPixelTemplateImageResize";
                        }

                        @Override // X.InterfaceC756320Tet
                        public final boolean LIZIZ() {
                            if (NoteMultiSlotImageResize.LIZ() > 0 && InfiniPackDataReviewerExtKt.LJJIJL(this.LIZ)) {
                                return true;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(infiniPackData, "packData");
                            this.LIZ = infiniPackData;
                        }

                        @Override // X.InterfaceC756320Tet
                        public final void LIZJ(C756310Tes nleEditor) {
                            Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                            ImageSizeTransformOperation imageSizeTransformOperation = new ImageSizeTransformOperation();
                            NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                            imageSizeTransformOperation.LIZJ(nLEModelLJIIIZ);
                            nleEditor.LIZJ();
                        }
                    });
                    InfiniPackCompiler infiniPackCompiler5 = this.LIZJ;
                    if (infiniPackCompiler5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                        infiniPackCompiler5 = null;
                    }
                    ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 933);
                    infiniPackCompiler5.getClass();
                    infiniPackCompiler5.LJIIIZ = aLambdaS902S0100000_18;
                    InfiniPackCompiler infiniPackCompiler6 = this.LIZJ;
                    if (infiniPackCompiler6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compiler");
                    } else {
                        infiniPackCompiler = infiniPackCompiler6;
                    }
                    infiniPackCompiler.LIZ(C0TGL.LIZ(this.LIZIZ.LIZIZ).getOutputPath(), new INLEListenerCompile() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.subtask.ImageCompileSubTask$run$2
                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileDone() {
                            this.LIZ.LIZLLL.LIZIZ("success");
                            C751810TUi c751810TUi3 = this.LIZ.LIZLLL;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("compileDone path:");
                            sb5.append(C0TGL.LIZ(this.LIZ.LIZIZ.LIZIZ).getOutputPath());
                            sb5.append(" size:");
                            sb5.append(new File(C0TGL.LIZ(this.LIZ.LIZIZ.LIZIZ).getOutputPath()).length());
                            String msg = StringBuilderCache.release(sb5);
                            c751810TUi3.getClass();
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            C0TTX.LIZ.LIZIZ(c751810TUi3.LIZ, msg);
                            callback.LIZIZ(new C753040TZb(1.0f));
                            InfiniPackData infiniPackData2 = this.LIZ.LIZIZ.LIZIZ;
                            C0TZI c0tziLIZ = C0TZG.LIZ(C0TGL.LIZ(infiniPackData2).getOutputPath());
                            if (c0tziLIZ != null) {
                                C0TGL.LIZ(infiniPackData2).setWidth(c0tziLIZ.LIZ);
                                C0TGL.LIZ(infiniPackData2).setHeight(c0tziLIZ.LIZIZ);
                                C0TGL.LIZ(infiniPackData2).setRotation(c0tziLIZ.LIZJ);
                                C0TGL.LIZ(infiniPackData2).setSize(new File(C0TGL.LIZ(infiniPackData2).getOutputPath()).length());
                                C0TGL.LIZ(infiniPackData2).setMimeType(c0tziLIZ.LIZLLL);
                                C0TGL.LIZ(infiniPackData2).setColorSpace(c0tziLIZ.LJ);
                                C0GHI c0ghi = C0GHI.LIZIZ;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("updateUploadData width:");
                                sb6.append(c0tziLIZ.LIZ);
                                sb6.append(" height:");
                                sb6.append(c0tziLIZ.LIZIZ);
                                sb6.append(" rotation:");
                                sb6.append(c0tziLIZ.LIZJ);
                                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb6));
                            }
                            C0T5T.LJ(new ALambdaS543S0200000_18(creationData, this.LIZ, 109));
                            C0TZC c0tzc = this.LIZ;
                            C0TZP c0tzp = callback;
                            c0tzc.LIZLLL();
                            c0tzp.onSuccess();
                        }

                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileProgress(float f) {
                            callback.LIZIZ(new C753040TZb(f));
                        }

                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                        public final void onCompileError(int i, int i2, float f, String str) {
                            C751810TUi c751810TUi3 = this.LIZ.LIZLLL;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onCompileError, error: ");
                            sb5.append(i);
                            sb5.append(", ext: ");
                            sb5.append(i2);
                            sb5.append(", f: ");
                            sb5.append(f);
                            sb5.append(", msg: ");
                            sb5.append(str);
                            c751810TUi3.LIZ(StringBuilderCache.release(sb5));
                            C0TZC c0tzc = this.LIZ;
                            C0TZP c0tzp = callback;
                            if (str == null) {
                                str = "default compile failed";
                            }
                            InfiniImageCompileError infiniImageCompileError = new InfiniImageCompileError(str);
                            c0tzc.LIZLLL();
                            c0tzc.LIZJ();
                            c0tzp.LIZ(i2, infiniImageCompileError);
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
        LIZLLL();
        LIZJ();
        callback.LIZ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TZC(C0T42 args, C0T85<InfiniPackData, InfiniPackSyntheticData> materialData) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialData, "materialData");
        this.LIZIZ = materialData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---ImageCompileSubTask(");
        sb.append(materialData.LIZIZ.getUuid());
        sb.append(')');
        this.LIZLLL = new C751810TUi(StringBuilderCache.release(sb));
    }
}
