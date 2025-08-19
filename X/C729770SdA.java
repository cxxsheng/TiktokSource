package X;

import com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.editor_jni.NLEClipAlgorithmParam;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729770SdA extends C1096370eWm implements INLERhythmPointRuntime {
    public C729770SdA() {
        new HashMap();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LIZLLL() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.genRandomSolve();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LJIIJJI() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.updateAlgorithmFromNormal();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final ArrayList<NLEClipAlgorithmParam> LJI() {
        List<VEClipAlgorithmParam> allVideoRangeData;
        VEEditor vEEditorLJLJL = LJLJL();
        ArrayList<NLEClipAlgorithmParam> arrayList = null;
        if (vEEditorLJLJL != null && (allVideoRangeData = vEEditorLJLJL.getAllVideoRangeData()) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allVideoRangeData, 10));
            for (VEClipAlgorithmParam it : allVideoRangeData) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                NLEClipAlgorithmParam nLEClipAlgorithmParam = new NLEClipAlgorithmParam();
                nLEClipAlgorithmParam.LJII(it.index);
                nLEClipAlgorithmParam.LJI(it.bingoEffect);
                nLEClipAlgorithmParam.LJIIIIZZ(it.range);
                nLEClipAlgorithmParam.LJIIIZ(it.rotate);
                nLEClipAlgorithmParam.LJIIJ(it.trimIn);
                nLEClipAlgorithmParam.LJIIJJI(it.trimOut);
                arrayList2.add(nLEClipAlgorithmParam);
            }
            arrayList = new ArrayList<>(arrayList2);
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LJLIIL(String audioFilePath, int i, int i2, NLEAlgorithmPath algorithmPath) {
        int length;
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        Intrinsics.checkNotNullParameter(algorithmPath, "algorithmPath");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        VEAlgorithmPath vEAlgorithmPath = new VEAlgorithmPath();
        vEAlgorithmPath.setVeBeatsPath(algorithmPath.LIZ());
        vEAlgorithmPath.setDownBeatsPath(algorithmPath.LIZJ());
        vEAlgorithmPath.setNoStrengthBeatsPath(algorithmPath.LJFF());
        vEAlgorithmPath.setOnlineBeatsPath(algorithmPath.LJI());
        vEAlgorithmPath.setManMadePath(algorithmPath.LIZLLL());
        vEAlgorithmPath.setMode(algorithmPath.LJ());
        vEAlgorithmPath.setType(algorithmPath.LJII());
        String veBeatsPath = vEAlgorithmPath.getVeBeatsPath();
        if (veBeatsPath == null) {
            length = -1;
        } else {
            length = veBeatsPath.length();
        }
        if (length == 0) {
            vEAlgorithmPath.setVeBeatsPath(null);
        }
        String downBeatsPath = vEAlgorithmPath.getDownBeatsPath();
        if (downBeatsPath != null && downBeatsPath.length() == 0) {
            vEAlgorithmPath.setDownBeatsPath(null);
        }
        String noStrengthBeatsPath = vEAlgorithmPath.getNoStrengthBeatsPath();
        if (noStrengthBeatsPath != null && noStrengthBeatsPath.length() == 0) {
            vEAlgorithmPath.setNoStrengthBeatsPath(null);
        }
        String onlineBeatsPath = vEAlgorithmPath.getOnlineBeatsPath();
        if (onlineBeatsPath != null && onlineBeatsPath.length() == 0) {
            vEAlgorithmPath.setOnlineBeatsPath(null);
        }
        String manMadePath = vEAlgorithmPath.getManMadePath();
        if (manMadePath != null && manMadePath.length() == 0) {
            vEAlgorithmPath.setManMadePath(null);
        }
        return vEEditorLJLJL.setMusicAndResult(audioFilePath, i, i2, vEAlgorithmPath);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final void LJJLIIIJJI(String str, int i, int i2, NLEAlgorithmPath nLEAlgorithmPath, C0SAW c0saw) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }
}
