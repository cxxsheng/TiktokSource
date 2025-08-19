package X;

import com.bytedance.ies.nle.editor_jni.NLEMVExternalAlgorithmResult;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718320Rzn {
    public final PackComposer LIZ;
    public NLEModel LIZIZ;

    public C718320Rzn(PackComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        this.LIZ = composer;
    }

    public static void LIZ(NLETrackMV nLETrackMV, String str, String str2, String str3, int i) {
        NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult = new NLEMVExternalAlgorithmResult();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(str);
        nLEMVExternalAlgorithmResult.LIZLLL(nLEResourceNode);
        nLEMVExternalAlgorithmResult.LIZIZ(str2);
        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
        nLEResourceNode2.LJIILJJIL(str3);
        nLEMVExternalAlgorithmResult.LIZJ(nLEResourceNode2);
        nLEMVExternalAlgorithmResult.LJ(i);
        nLETrackMV.LJLJJL(nLEMVExternalAlgorithmResult);
    }
}
