package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594600rUN {
    public final Context LIZ;
    public final InterfaceC1594190rTi LIZIZ;
    public final List<InterfaceC1594680rUV> LIZJ;

    public final void LIZ() {
        Iterator<InterfaceC1594680rUV> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    public final void LIZIZ() {
        Iterator<InterfaceC1594680rUV> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public C1594600rUN(Context context, C1594590rUM psHighlightContext) {
        Intrinsics.checkNotNullParameter(psHighlightContext, "psHighlightContext");
        this.LIZ = context;
        this.LIZIZ = psHighlightContext;
        this.LIZJ = new ArrayList();
    }
}
