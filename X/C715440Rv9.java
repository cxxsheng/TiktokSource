package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715440Rv9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        NLEEditor nLEEditor;
        NLEModel nLEModelLJIIIZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        PackEditorRuntime editor2;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        List<InterfaceC732090Sgu> listLLJ;
        if (infiniWindowsPreviewApi != null) {
            InterfaceC741680SwN interfaceC741680SwNR52 = infiniWindowsPreviewApi.r5();
            if (interfaceC741680SwNR52 != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor2.LJIIJ()) != null && (listLLJ = iNLEMainTrackEditorRuntimeLJIIJ.LLJ()) != null) {
                for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
                    if (interfaceC732090Sgu.getResourceInfo().getSecond().intValue() == 3 && VEUtils.checkAudioFile(interfaceC732090Sgu.getResourceInfo().getFirst()) == 0) {
                        return true;
                    }
                }
            }
            if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (nLEEditor = editor.LIZ) != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN")) {
                        if (next != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
