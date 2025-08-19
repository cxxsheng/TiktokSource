package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SM3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM3 implements C0SME {
    public final /* synthetic */ InfiniAdvanceEditorComponentV2 LIZ;

    @Override // X.C0SME
    public final String LJLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAdvanceEditorComponentV2.LegacyAdvCallbackListener");
        sb.append('(');
        sb.append(hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SM3(InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2) {
        this.LIZ = infiniAdvanceEditorComponentV2;
    }

    @Override // X.C0SME
    public final void LIZIZ(Operation op) {
        InterfaceC722940SHh undoRedoManager;
        ArrayList<C0SM5> arrayListLIZ;
        Intrinsics.checkNotNullParameter(op, "op");
        NLEEditorContext nLEEditorContextE0 = this.LIZ.E0();
        if (nLEEditorContextE0 != null && (undoRedoManager = nLEEditorContextE0.getUndoRedoManager()) != null && (arrayListLIZ = undoRedoManager.LIZ()) != null) {
            Iterator<C0SM5> it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(op);
            }
        }
    }

    @Override // X.C0SME
    public final void LIZ(Operation op, boolean z) {
        InterfaceC722940SHh undoRedoManager;
        ArrayList<C0SM5> arrayListLIZ;
        Intrinsics.checkNotNullParameter(op, "op");
        NLEEditorContext nLEEditorContextE0 = this.LIZ.E0();
        if (nLEEditorContextE0 != null && (undoRedoManager = nLEEditorContextE0.getUndoRedoManager()) != null && (arrayListLIZ = undoRedoManager.LIZ()) != null) {
            Iterator<C0SM5> it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(op, z);
            }
        }
    }
}
