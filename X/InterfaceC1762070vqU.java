package X;

import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import java.util.List;

/* renamed from: X.0vqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1762070vqU {
    int LJIIJ(String[] strArr);

    int LJIJ(String[] strArr);

    void LJJII(C1762470vr8 c1762470vr8);

    int[][] LJJJLIIL(String[] strArr, String[] strArr2);

    void LJJL();

    void batchAddNodes(List<ComposerInfo> list, int i);

    void batchRemoveNodes(List<ComposerInfo> list, int i);

    InterfaceC1773750w9K beginComposerTransition();

    int[] checkComposerNodeExclusion(String str, String str2);

    void enableComposerMode(boolean z);

    void forceResetNodes(List<ComposerInfo> list, int i);

    List<ComposerInfo> getNodesByType(int i);

    void removeNodes(List<ComposerInfo> list);

    void replaceNodes(List<ComposerInfo> list, List<ComposerInfo> list2, int i);

    void replaceNodesByType(List<ComposerInfo> list, int i);

    void setNodesByType(List<ComposerInfo> list, int i);

    int updateComposerNode(String str, String str2, float f);

    int updateMultiComposerNodes(int i, String[] strArr, String[] strArr2, float[] fArr);
}
