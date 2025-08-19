package X;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715450RvA {
    public static final void LIZ(PackEditorRuntime editor) {
        AudioParams audioParamsLLIL;
        Intrinsics.checkNotNullParameter(editor, "editor");
        for (InterfaceC732090Sgu interfaceC732090Sgu : editor.LJIIJ().LLJ()) {
            if (interfaceC732090Sgu.LJ().length() > 0 && (audioParamsLLIL = editor.LJIIJJI().LLIL(interfaceC732090Sgu.LJ())) != null) {
                ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
                audioParamsLLIL.LJFF = clipTrimDecorationLJJIJ.getResourceStartTime();
                audioParamsLLIL.LJI = clipTrimDecorationLJJIJ.getResourceEndTime();
                audioParamsLLIL.LJII = clipTrimDecorationLJJIJ.getStartTimeInTrack();
                audioParamsLLIL.LJIIIIZZ = clipTrimDecorationLJJIJ.getEndTimeInTrack();
                editor.LJIIJJI().LJLLLL(audioParamsLLIL);
            }
        }
    }
}
