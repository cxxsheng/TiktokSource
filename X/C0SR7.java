package X;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SR7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SR7 {
    public final List<C0SR8> LIZ = new ArrayList();

    public final synchronized void LIZ(C0SR8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZ).add(listener);
    }

    public final synchronized void LIZLLL(C0SR8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZ).remove(listener);
    }

    public final synchronized void LIZIZ(PackEditor editor, INLEEditor subEditor, BaseOperation operation) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(subEditor, "subEditor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C0SR8) it.next()).LIZ(editor, subEditor, operation);
        }
    }

    public final synchronized void LIZJ(PackEditor editor, INLEEditor subEditor, BaseOperation operation) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(subEditor, "subEditor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C0SR8) it.next()).LIZIZ(editor, subEditor, operation);
        }
    }
}
