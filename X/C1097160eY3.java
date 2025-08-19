package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEAutoFillAlgType;
import com.bytedance.ies.nle.editor_jni.NLEAutoFillFrame;
import com.bytedance.ies.nle.editor_jni.NLECurveActionBeam;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAutoFillFrame;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLE_COMPILE_TYPE;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097160eY3 implements InterfaceC1098770eae {
    public final Context LIZ;
    public final String LIZIZ;
    public final C1097180eY5 LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC1098770eae
    public final void cancel() {
    }

    @Override // X.InterfaceC1098770eae
    public final void destroy() {
    }

    @Override // X.InterfaceC1098770eae
    public final String getAlgorithmName() {
        return this.LIZLLL;
    }

    public C1097160eY3(Context context, String savePath, C1097180eY5 algorithmParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(algorithmParam, "algorithmParam");
        this.LIZ = context;
        this.LIZIZ = savePath;
        this.LIZJ = algorithmParam;
        this.LIZLLL = "optical_flow";
    }

    @Override // X.InterfaceC1098770eae
    public final void LIZ(final Function0 onSuccess, final Function1 function1, final Function2 function2) {
        ArrayList<NLETrackSlot> arrayListLJLIIIL;
        NLETrackSlot next;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (C1098990eb0.LIZ.LIZJ(this.LIZIZ)) {
            onSuccess.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, exist cache video ,path = ");
            sb.append(this.LIZIZ);
            C1113830eyw.LIZLLL("OpticalFlowHandler", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start handle OpticalFlowHandler，savePath = ");
        sb2.append(this.LIZIZ);
        sb2.append(", algorithmParam = ");
        sb2.append(this.LIZJ);
        C1113830eyw.LIZLLL("OpticalFlowHandler", StringBuilderCache.release(sb2));
        NLETemplateModel nLETemplateModel = this.LIZJ.LIZIZ;
        if (nLETemplateModel != null && (arrayListLJLIIIL = nLETemplateModel.LJLIIIL()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJLIIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String extra = next.LJJLIIIJILLIZJL().getExtra("material_id");
                    if (Intrinsics.areEqual(this.LIZJ.LIZJ.h, this.LIZLLL) && Intrinsics.areEqual(extra, this.LIZJ.LIZJ.a)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrackSlot nLETrackSlot = next;
            if (nLETrackSlot != null) {
                NLETrackSlot nLETrackSlotLJJJJL = NLETrackSlot.LJJJJL(nLETrackSlot.deepClone());
                NLEModel nLEModel = new NLEModel();
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJLIL(true);
                nLETrack.LJJIIJ(0);
                nLETrack.LJJJJ(nLETrackSlotLJJJJL);
                nLEModel.LJJJI(nLETrack);
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJJJL.LJJLIIIJILLIZJL());
                NLECurveActionBeam nLECurveActionBeam = new NLECurveActionBeam();
                nLECurveActionBeam.LIZIZ();
                nLESegmentVideoDynamicCast.setCurveActionBeam(nLECurveActionBeam);
                nLESegmentVideoDynamicCast.getAVFile().LJIILJJIL(this.LIZJ.LIZ.LIZ);
                NLESegmentAutoFillFrame nLESegmentAutoFillFrame = new NLESegmentAutoFillFrame();
                nLESegmentAutoFillFrame.LIZIZ();
                nLESegmentAutoFillFrame.LIZJ(NLEAutoFillAlgType.UM);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(TemplateFilesManager.LIZIZ(this.LIZ, TemplateFilesManager.Directory.OUTPUT));
                nLEResourceNode.LJIJ(NLEResType.AUTO_FILL_FRAME);
                nLESegmentAutoFillFrame.LIZLLL(nLEResourceNode);
                NLEAutoFillFrame nLEAutoFillFrame = new NLEAutoFillFrame();
                nLEAutoFillFrame.LJJJJ(nLESegmentAutoFillFrame);
                nLETrackSlotLJJJJL.LJJZZI(nLEAutoFillFrame);
                final NLEEditor nLEEditor = new NLEEditor();
                NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
                nLEMediaConfig.LJIIZILJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ), "VEEditor").getAbsolutePath());
                final NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, null, null);
                nLEEditor.addConsumer(new NLEEditorListener() { // from class: X.0eY6
                    @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
                    public final void onChanged() {
                        if (nLEEditor.LJIIIZ() == null) {
                            return;
                        }
                        nLEMediaSessionPublicLIZ.LJIIIZ(nLEEditor.LJIIIZ());
                    }
                });
                nLEEditor.LJIILLIIL(nLEModel);
                nLEEditor.LIZJ();
                NLEVideoEncodeSettings nLEVideoEncodeSettings = new NLEVideoEncodeSettings();
                nLEVideoEncodeSettings.LJJJJJL(NLE_COMPILE_TYPE.COMPILE_TYPE_MP4);
                nLEVideoEncodeSettings.LJJLIIIJLLLLLLLZ(this.LIZJ.LIZ.LJIIIIZZ);
                nLEVideoEncodeSettings.LJLJLJ(new Pair<>(Integer.valueOf(this.LIZJ.LIZ.LIZIZ), Integer.valueOf(this.LIZJ.LIZ.LIZJ)));
                ((C1114420ezt) nLEMediaSessionPublicLIZ.LJIIJ()).LJJLIIIJLJLI(this.LIZIZ, nLEVideoEncodeSettings, new INLEListenerCompile() { // from class: X.0eY4
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileDone() {
                        C1098990eb0.LIZ.LIZ(this.LIZIZ);
                        onSuccess.invoke();
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileProgress(float f) {
                        Function1<Float, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Float.valueOf(f));
                        }
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileError(int i, int i2, float f, String str) {
                        Function2<Integer, String, Unit> function22 = function2;
                        if (function22 != null) {
                            Integer numValueOf = Integer.valueOf(i);
                            if (str == null) {
                                str = "";
                            }
                            function22.invoke(numValueOf, str);
                        }
                    }
                });
                return;
            }
        }
        onSuccess.invoke();
        C1113830eyw.LJ("OpticalFlowHandler", "onSuccess, but bad case, processSlot == null");
    }
}
