package X;

import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096450eWu extends C1096370eWm implements INLEExporter {
    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJJZZIII() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJLLJ() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("NLEExporter pause: ve null");
            return -301;
        }
        return vEEditorLJLJL.pause(1);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJLJLJ(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -1;
        }
        return vEEditorLJLJL.getRemuxErrorCode(C1IBB.LJIIIZ(nLEVideoEncodeSettings, null));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final boolean LJJLIIIJLJLI(String str, NLEVideoEncodeSettings nLEVideoEncodeSettings, INLEListenerCompile iNLEListenerCompile) {
        return LJZ(str, null, nLEVideoEncodeSettings, iNLEListenerCompile);
    }

    public final boolean LJZ(String str, String str2, NLEVideoEncodeSettings nLEVideoEncodeSettings, final INLEListenerCompile iNLEListenerCompile) throws Exception {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("NLEExporter compile: ve null");
            return false;
        }
        if (str != null) {
            if (nLEVideoEncodeSettings != null) {
                if (iNLEListenerCompile != null) {
                    if (str2 == null || str2.length() == 0) {
                        str2 = null;
                    }
                    return vEEditorLJLJL.compile(str, str2, C1IBB.LJIIIZ(nLEVideoEncodeSettings, LJLJJLL().LJI), new VEListener.VEEditorCompileListener() { // from class: X.0TcO
                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileDone() {
                            iNLEListenerCompile.onCompileDone();
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileProgress(float f) {
                            iNLEListenerCompile.onCompileProgress(f);
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileError(int i, int i2, float f, String str3) {
                            iNLEListenerCompile.onCompileError(i, i2, f, str3);
                        }
                    });
                }
                throw new Exception("INLEListenerCompile null");
            }
            throw new Exception("NLEVideoEncodeSettings null");
        }
        throw new Exception("outVideoPath null");
    }
}
