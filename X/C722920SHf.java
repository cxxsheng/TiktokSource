package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722920SHf {
    public static final boolean LIZJ(NLEEditorContext nLEEditorContext) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        return nLEEditorContext.getUndoRedoManager().LJ();
    }

    public static final boolean LIZLLL(NLEEditorContext nLEEditorContext) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        return nLEEditorContext.getUndoRedoManager().LIZIZ();
    }

    public static final void LJFF(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        c0shz.getEditor().LJIILL("");
    }

    public static final long LJIIIIZZ(NLEEditorContext nLEEditorContext) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        return nLEEditorContext.getPlayer().LJ();
    }

    public static final NLEEditor LJIIIZ(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        return c0shz.getEditor().LJJIIZI();
    }

    public static final long LJIIJJI(NLEEditorContext nLEEditorContext) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        return nLEEditorContext.getPlayer().LJIILL();
    }

    public static final void LJ(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        c0shz.getEditor().LJJIIZI().LIZJ();
    }

    public static final NLEModel LJIIJ(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        NLEModel nLEModelLJJIIJZLJL = c0shz.getEditor().LJJIIJZLJL();
        if (!Intrinsics.areEqual("true", nLEModelLJJIIJZLJL.getExtra("DisableGlobalEffect"))) {
            nLEModelLJJIIJZLJL.setExtra("DisableGlobalEffect", "true");
        }
        return nLEModelLJJIIJZLJL;
    }

    public static final NLETrackType LJIILJJIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackTypeLJJJZ = nLETrack.LJJJZ();
        NLETrackType nLETrackType = NLETrackType.NONE;
        if (nLETrackTypeLJJLJ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJLJ);
            return nLETrackTypeLJJLJ;
        }
        if (nLETrackTypeLJJJZ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJJZ);
            return nLETrackTypeLJJJZ;
        }
        return nLETrackType;
    }

    public static final NLETrack LJIIZILJ(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        return (NLETrack) c0shz.getEnvVariables().get("selected_video_cover_track", null);
    }

    public static final NLETrackSlot LJIJ(C0SHZ c0shz) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        return (NLETrackSlot) c0shz.getEnvVariables().get("selected_video_cover_track_slot", null);
    }

    public static final NLETrack LJII(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Iterator<NLETrack> it = nLEModel.LJJLIIIJL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJZ()) {
                return next;
            }
        }
        return null;
    }

    public static final void LJIILL(NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(nLEEditor, "<this>");
        ArrayDeque<NLECommit> arrayDequeLIZJ = nLEEditor.LJII().LIZJ();
        int size = arrayDequeLIZJ.size();
        if (size < 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            NLECommit nLECommitPop = arrayDequeLIZJ.pop();
            if (nLECommitPop != null) {
                arrayList.add(nLECommitPop.getUUID());
            }
            i++;
        } while (i < size);
    }

    public static final void LIZ(NLEEditorContext nLEEditorContext, C0SM5 listener) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        nLEEditorContext.getUndoRedoManager().LIZLLL(listener);
    }

    public static final <T> MutableLiveData<T> LIZIZ(C0SHZ c0shz, String key) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return c0shz.getEnvVariables().LIZ(key);
    }

    public static final void LJI(C0SHZ c0shz, String str) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        InterfaceC723080SHv editor = c0shz.getEditor();
        if (str == null) {
            str = "";
        }
        editor.LJIILL(str);
    }

    public static final <T> T LJIILIIL(C0SHZ c0shz, String key) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) c0shz.getEnvVariables().get(key, null);
    }

    public static final void LJIILLIIL(NLEEditorContext nLEEditorContext, C0SM5 listener) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        nLEEditorContext.getUndoRedoManager().LIZJ(listener);
    }

    public static final Object LJIIL(NLEEditorContext nLEEditorContext, String key, Object defaultVal) {
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultVal, "defaultVal");
        Object obj = nLEEditorContext.getEnvVariables().get(key, defaultVal);
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    public static final <T> void LJIJI(C0SHZ c0shz, String key, T t2) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        c0shz.getEnvVariables().LIZIZ(t2, key, false);
    }

    public static final void LJIJJ(C0SHZ c0shz, String key, Object obj) {
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        c0shz.getEnvVariables().LIZIZ(obj, key, true);
    }
}
