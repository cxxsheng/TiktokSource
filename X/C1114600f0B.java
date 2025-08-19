package X;

import android.view.Surface;
import com.ss.android.vesdk.VEEditor;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114600f0B {
    public final VEEditor LIZ;
    public final CopyOnWriteArrayList<Function1<Surface, Unit>> LIZIZ;
    public final C1114630f0E LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f0E] */
    public C1114600f0B(VEEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = editor;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new InterfaceC1755700vgD() { // from class: X.0f0E
            @Override // X.InterfaceC1755700vgD
            public final void LIZ(Surface surface) {
                Iterator<Function1<Surface, Unit>> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().invoke(surface);
                }
            }
        };
    }
}
