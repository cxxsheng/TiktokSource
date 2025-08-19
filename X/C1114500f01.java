package X;

import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMVInfo;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEEventTrace;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublicWrapper;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114500f01 implements INLEMediaSession {
    public final NLEMediaSessionPublicWrapper LIZ;
    public NLEEditorListener LIZIZ;
    public NLEModel LIZJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final NLEModel getDataSource() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEPlayer LJIIIIZZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMVInfo LIZ() {
        return (C1114580f09) this.LIZ.LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEStickerRuntime LIZJ() {
        return (C1114560f07) this.LIZ.LJIIIZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEEffectRuntime LIZLLL() {
        return (C1114620f0D) this.LIZ.LJIIJJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEFilterRuntime LJ() {
        return (C1114570f08) this.LIZ.LJFF.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaSettings LJFF() {
        return (C1114540f05) this.LIZ.LJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEMediaRuntime LJI() {
        return (C1114520f03) this.LIZ.LIZLLL.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEExporter LJIIJ() {
        return (C1114420ezt) this.LIZ.LJII.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLERhythmPointRuntime LJIIJJI() {
        return (NLERhythmPointRuntimeImplPublic) this.LIZ.LJIIIIZZ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final INLEBrushRuntime LJIIL() {
        return (C1114530f04) this.LIZ.LJIIJ.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJIIIZ(NLEModel nLEModel) {
        this.LIZJ = nLEModel;
        this.LIZ.LIZJ(nLEModel);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final HashMap<String, NLEEventTrace> LIZIZ(String str) {
        return this.LIZ.LIZIZ().LIZIZ("edit_first_frame");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSession
    public final void LJII(NLEEditor nLEEditor) {
        NLEMediaSessionPublicWrapper nLEMediaSessionPublicWrapper = this.LIZ;
        nLEMediaSessionPublicWrapper.LIZ().LJFF = nLEEditor;
        ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublicWrapper.LJIIIIZZ.getValue()).LJ = nLEEditor;
    }

    public C1114500f01(NLEMediaSessionPublicWrapper mediaPublicWrapper, NLEEditorListener nLEEditorListener) {
        Intrinsics.checkNotNullParameter(mediaPublicWrapper, "mediaPublicWrapper");
        this.LIZ = mediaPublicWrapper;
        this.LIZIZ = nLEEditorListener;
    }
}
